public class CreadorPDF extends CreadorReporte {
    @Override
    public ExportadorReporte crearExportador(){
        return new ExportadorPDF(); //Fábrica especializada en exportador PDF
    }
}