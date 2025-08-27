package model;

public class ExporterFactory {

    public IExporter getExporter(String formato) {
        if(formato=="json") {
            return new JSONExporter();
        }else if(formato=="csv"){
            return new CSVExporter();
        }else{
            return null;
        }
    }

}
