public class Main {
    public static void main(String[] args) {
        System.out.println("\nProbando Exportación a PDF:");
        CreadorReporte generadorPDF = new CreadorPDF(); //Usa la fábrica de PDF
        generadorPDF.generarReporte("Balance General Q1");

        System.out.println("\nProbando Exportación a CSV:");
        CreadorReporte generadorCSV = new CreadorCSV(); //Usa la fábrica de CSV
        generadorCSV.generarReporte("Estado de Resultados Q1");
    }
}