public class CreadorCSV extends CreadorReporte {
    @Override
    public ExportadorReporte crearExportador(){
        return new ExportadorCSV(); //Fábrica especializada en exportador CSV
    }
}