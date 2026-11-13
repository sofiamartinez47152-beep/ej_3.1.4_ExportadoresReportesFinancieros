# Ejercicio 3.1.4 - Fábrica de Exportadores de Reportes Financieros
## Contexto del Problema
- Un sistema contable genera informes mensuales que los usuarios pueden exportar en formatos variados, principalmente PDF y Hojas de Cálculo CSV, aplicando reglas de formato específicas para cada estructura de archivo.
## Objetivo
- Diseñar un Factory Method que gestione la creación de componentes generadores de reportes aplicando reglas de negocio específicas por formato.
### Requisitos funcionales:
* Permitir la generación de reportes estructurados con encabezados y datos tabulares en formato PDF y CSV.
* Asegurar que cada exportador implemente una validación previa de los datos financieros antes de realizar la exportación efectiva.
### Restricciones técnicas:
* El sistema creador base debe definir un método plantilla o de fábrica que combine la validación interna con la creación del objeto exportador concreto.
* Las clases de exportación concreta deben encapsular por completo la librería o lógica de formato correspondiente.
# Salida por Consola
<img width="896" height="332" alt="image" src="https://github.com/user-attachments/assets/dcc22ef0-ca14-49b7-b7d8-f48e3904383d" />
