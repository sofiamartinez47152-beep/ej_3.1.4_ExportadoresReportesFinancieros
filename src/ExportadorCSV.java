public class ExportadorCSV implements ExportadorReporte {
    @Override
    public void exportar(String datos){
        System.out.println("Generando archivo CSV separado por comas para hoja de cálculo con datos: " +datos);
    }
}