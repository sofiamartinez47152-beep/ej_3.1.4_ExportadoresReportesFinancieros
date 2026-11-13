public abstract class CreadorReporte {
    public abstract ExportadorReporte crearExportador(); //Metodo fábrica: Las subclases deciden el exportador
    //Metodo que combina la validación interna con la creación del objeto
    public void generarReporte(String datosFinancieros){
        System.out.println("Validando integridad de los datos financieros...");
        if (datosFinancieros == null || datosFinancieros.isEmpty()){
            System.out.println("Error: Datos inválidos. Cancelando exportación.");
            return;
        }
        ExportadorReporte exportador = crearExportador(); //Pide el objeto a la fábrica correspondiente
        exportador.exportar(datosFinancieros); //Ejecuta la exportación específica
    }
}