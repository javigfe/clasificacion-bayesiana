package model;

import notion.api.v1.NotionClient;
import notion.api.v1.http.OkHttp5Client;
import notion.api.v1.logging.Slf4jLogger;
import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import notion.api.v1.model.pages.PageParent;
import notion.api.v1.model.pages.PageProperty;
import notion.api.v1.model.pages.PageProperty.RichText;
import notion.api.v1.model.pages.PageProperty.RichText.Text;
import notion.api.v1.request.databases.QueryDatabaseRequest;
import notion.api.v1.request.pages.CreatePageRequest;
import notion.api.v1.request.pages.UpdatePageRequest;


import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;


public class NotionRepository implements IRepository {

    private final NotionClient client;
    private final String databaseId; 


    public NotionRepository(String apiToken, String databaseId) {
        
        this.client = new NotionClient(apiToken);
        client.setHttpClient(new OkHttp5Client(60000,60000,60000));
        client.setLogger(new Slf4jLogger());
        System.setProperty("notion.api.v1.logging.StdoutLogger", "debug");

        this.databaseId = databaseId;
    }

    @Override
    public void anadirTarea(Task tarea) throws RepositoryException{
        System.out.println("Creando una nueva pagina...");
        Random random = new Random();
        int identificador = random.nextInt(1000);
        while(getTareas().containsKey(identificador)) {
            identificador = random.nextInt(1000);
        }
        Map<String, PageProperty> properties = Map.of(
                "Identificador", createTitleProperty(Integer.toString(identificador)),
                "Titulo", createRichTextProperty(tarea.getTitle()),
                "Fecha", createDateProperty(tarea.getDate().toString()),
                "Contenido", createRichTextProperty(tarea.getContent()),
                "Prioridad", createNumberProperty(tarea.getPriority()),
                "Duracion", createNumberProperty(tarea.getEstimatedDuration()),
                "Completado", createCheckboxProperty(tarea.isCompleted())
        );

        
        PageParent parent = PageParent.database(databaseId);
        CreatePageRequest request = new CreatePageRequest(parent, properties);
        Page response = client.createPage(request);

        System.out.println("Pagina creada con ID (interno Notion)" + response.getId());
    }

    @Override
    public void eliminarTarea(int identificador) throws RepositoryException{
        try {
            String pageId = findPageIdByIdentifier(Integer.toString(identificador),"Identificador");
            if (pageId == null) {
                System.out.println("No se encontro un registro con el identificador: " + identificador);
                return;
            }
            // Archivar la página
            UpdatePageRequest updateRequest = new UpdatePageRequest(pageId, Collections.emptyMap(), true);
            client.updatePage(updateRequest);
            System.out.println("Pagina archivada con ID (interno Notion) " + pageId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void modificarTarea(int identificador, Task tarea) throws RepositoryException{
        try {
            String pageId = findPageIdByIdentifier(Integer.toString(identificador), "Identificador");
            if (pageId == null) {
                System.out.println("No se encontro un registro con el identificador: " + identificador);
                return;
            }
            Map<String, PageProperty> updatedProperties = Map.of(
                "Titulo", createRichTextProperty(tarea.getTitle()),
                "Fecha", createDateProperty(tarea.getDate().toString()),
                "Contenido", createRichTextProperty(tarea.getContent()),
                "Prioridad", createNumberProperty(tarea.getPriority()),
                "Duracion", createNumberProperty(tarea.getEstimatedDuration()),
                "Completado", createCheckboxProperty(tarea.isCompleted()));

            UpdatePageRequest updateRequest = new UpdatePageRequest(pageId, updatedProperties);
            client.updatePage(updateRequest);

            System.out.println("Pagina actualizada con ID (interno Notion) " + identificador);
        } catch (Exception e) {
            e.printStackTrace();
        }      
    }

    @Override
    public void cambiarCompletado(int identificador, Task tarea) throws RepositoryException{
        try {
            String pageId = findPageIdByIdentifier(Integer.toString(identificador), "Identificador");
            if (pageId == null) {
                System.out.println("No se encontro un registro con el identificador: " + identificador);
                return;
            }
            Map<String, PageProperty> updatedProperties = Map.of(
                "Titulo", createRichTextProperty(tarea.getTitle()),
                "Fecha", createDateProperty(tarea.getDate().toString()),
                "Contenido", createRichTextProperty(tarea.getContent()),
                "Prioridad", createNumberProperty(tarea.getPriority()),
                "Duracion", createNumberProperty(tarea.getEstimatedDuration()),
                "Completado", createCheckboxProperty(!tarea.isCompleted()));

            UpdatePageRequest updateRequest = new UpdatePageRequest(pageId, updatedProperties);
            client.updatePage(updateRequest);

            System.out.println("Pagina actualizada con ID (interno Notion) " + identificador);
        } catch (Exception e) {
            e.printStackTrace();
        }      
    }

    @Override
    public HashMap<Integer, Task> getTareas() throws RepositoryException{
        HashMap<Integer,Task> tareas = new HashMap<>();
        try {
            QueryDatabaseRequest queryRequest = new QueryDatabaseRequest(databaseId);
            QueryResults queryResults = client.queryDatabase(queryRequest);

            for (Page page : queryResults.getResults()) {
                Map<String, PageProperty> properties = page.getProperties();
                Map.Entry<Integer, Task> tarea = mapPageToTarea(page.getId(), properties);
                if (tarea != null) {
                    tareas.put(tarea.getKey(),tarea.getValue());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tareas;
    }

    @Override
    public HashMap<Integer, Task> getTareasSinCompletar() throws RepositoryException{
        HashMap<Integer, Task> tareasSinCompletar = new HashMap<>(getTareas());
        for (Map.Entry<Integer, Task> entry : getTareas().entrySet()) {
            Task value = entry.getValue();
            if(value.isCompleted()){
                tareasSinCompletar.remove(entry.getKey());
            }
        }
        return tareasSinCompletar;
    }


    @Override
    public void cargarTareasImportadas(HashMap<Integer,Task> tareas) throws RepositoryException{
        for (Map.Entry<Integer, Task> entry : tareas.entrySet()) {
            Task value = entry.getValue();
                  
        Map<String, PageProperty> properties = Map.of(
                "Identificador", createTitleProperty(Integer.toString(entry.getKey())),
                "Titulo", createRichTextProperty(value.getTitle()),
                "Fecha", createDateProperty(value.getDate().toString()),
                "Contenido", createRichTextProperty(value.getContent()),
                "Prioridad", createNumberProperty(value.getPriority()),
                "Duracion", createNumberProperty(value.getEstimatedDuration()),
                "Completado", createCheckboxProperty(value.isCompleted())
        );

        
        PageParent parent = PageParent.database(databaseId);
        CreatePageRequest request = new CreatePageRequest(parent, properties);
        client.createPage(request);
        }
        
    }
        


    @Override
    public void guardarTareas(){}


    private String findPageIdByIdentifier(String identifier, String titleColumnName) throws RepositoryException{
        try {
            QueryDatabaseRequest queryRequest = new QueryDatabaseRequest(databaseId);
            QueryResults queryResults = client.queryDatabase(queryRequest);

            for (Page page : queryResults.getResults()) {
                Map<String, PageProperty> properties = page.getProperties();
                if (properties.containsKey(titleColumnName) &&
                        properties.get(titleColumnName).getTitle().get(0).getText().getContent().equals(identifier)) {
                    return page.getId();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    
    //Métodos auxiliares

    private PageProperty createTitleProperty(String title) {
        RichText idText = new RichText();
        idText.setText(new Text(title));
        PageProperty idProperty = new PageProperty();
        idProperty.setTitle(Collections.singletonList(idText));
        return idProperty;
    }

    private PageProperty createRichTextProperty(String text) {
        RichText richText = new RichText();
        richText.setText(new Text(text));
        PageProperty property = new PageProperty();
        property.setRichText(Collections.singletonList(richText));
        return property;
    }

    private PageProperty createNumberProperty(Integer number) {
        PageProperty property = new PageProperty();
        property.setNumber(number);
        return property;
    }

    private PageProperty createDateProperty(String date) {
        PageProperty property = new PageProperty();
        PageProperty.Date dateProperty = new PageProperty.Date();
        dateProperty.setStart(date);
        property.setDate(dateProperty);
        return property;
    }

    private PageProperty createCheckboxProperty(boolean checked) {
        PageProperty property = new PageProperty();
        property.setCheckbox(checked);
        return property;
    }

    private Map.Entry<Integer, Task> mapPageToTarea(String pageId, Map<String, PageProperty> properties) {
        try {
            Task tarea = new Task();
            int identificador;
            identificador = Integer.parseInt(properties.get("Identificador").getTitle().get(0).getText().getContent());
            tarea.setTitle(properties.get("Titulo").getRichText().get(0).getText().getContent());
            tarea.setDate(Task.getDateFromString(properties.get("Fecha").getDate().getStart()));
            tarea.setContent(properties.get("Contenido").getRichText().get(0).getText().getContent());
            tarea.setPriority(properties.get("Prioridad").getNumber().intValue());
            tarea.setEstimatedDuration(properties.get("Duracion").getNumber().intValue());
            tarea.setCompleted(properties.get("Completado").getCheckbox());
            Map.Entry<Integer, Task> tareaConId = Map.entry(identificador, tarea);
            return tareaConId;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}