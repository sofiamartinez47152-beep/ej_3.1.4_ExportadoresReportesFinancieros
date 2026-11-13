public class ExportadorPDF implements ExportadorReporte {
    @Override
    public void exportar(String datos){
        System.out.println("Generando documento PDF formal con diseño, tablas y datos: " +datos);
    }
}