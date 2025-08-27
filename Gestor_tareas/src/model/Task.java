package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Locale;


public class Task implements Serializable {

    private String title;
    private LocalDate date;
    private String content;
    private int priority;
    private int estimatedDuration;
    private boolean completed;


    //Constructores
    public Task(String title, LocalDate date, String content, int priority, int estimatedDuration,
            boolean completed) {
        this.title = title;
        this.date = date;
        this.content = content;
        this.priority = priority;
        this.estimatedDuration = estimatedDuration;
        this.completed = completed;
    }

    public Task(){
    }


    //Getters y setters
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public int getPriority() {
        return priority;
    }
    public void setPriority(int priority) {
        this.priority = priority;
    }
    public int getEstimatedDuration() {
        return estimatedDuration;
    }
    public void setEstimatedDuration(int estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }


    //Métodos auxiliares import/export
    public static Task getTareaFromDelimitedString(String[] chunks, String delimitador) {

        if (chunks.length != 7) {
            return null;
        }
        try {
            String titulo = chunks[1];
            LocalDate fecha = getDateFromString(chunks[2]);
            String contenido = chunks[3];
            int prioridad = Integer.parseInt(chunks[4]);
            int duracion = Integer.parseInt(chunks[5]);
            boolean completado = Boolean.parseBoolean(chunks[6]);

            Task tarea = new Task(titulo, fecha, contenido, prioridad, duracion, completado);
            return tarea;
        } catch (Exception e) {
            return null;
        }
    }

    public String getDelimitedStringFromTarea(String delimiter) {
        return String.format(Locale.ENGLISH, "%s" + delimiter + "%s" + delimiter + "%s" + delimiter + "%s" + delimiter + "%s" + delimiter + "%s", title, date, content, priority, estimatedDuration, completed);
    }

    public static LocalDate getDateFromString(String string) {
        return LocalDate.parse(string);
    }

    public String getAsRowString() {
        return String.format("| %20s | %10s | %40s | %1s | %4s min | %5s |", this.title, this.date, this.content, this.priority, this.estimatedDuration, this.completed);
    }
}

