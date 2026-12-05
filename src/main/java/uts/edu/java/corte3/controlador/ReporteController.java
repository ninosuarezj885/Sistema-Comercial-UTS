
package uts.edu.java.corte3.controlador;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import uts.edu.java.corte3.modelo.Cliente;
import uts.edu.java.corte3.modelo.Producto;
import uts.edu.java.corte3.modelo.Proveedor;
import uts.edu.java.corte3.modelo.Venta;

import uts.edu.java.corte3.repositorio.ClienteRepositorio;
import uts.edu.java.corte3.repositorio.ProductoRepositorio;
import uts.edu.java.corte3.repositorio.ProveedorRepositorio;
import uts.edu.java.corte3.repositorio.VentaRepositorio;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Autowired
    private ProductoRepositorio productoRepositorio;

    @Autowired
    private ProveedorRepositorio proveedorRepositorio;

    @Autowired
    private VentaRepositorio ventaRepositorio;

    @GetMapping
    public String mostrarReportes() {
        return "reporte/reportes";
    }

    @GetMapping("/clientes")
    public ResponseEntity<byte[]> reporteClientes() throws IOException {
        return generarPDF("Reporte de clientes",
                clienteRepositorio.findAll());
    }

    @GetMapping("/productos")
    public ResponseEntity<byte[]> reporteProductos() throws IOException {
        return generarPDF("Reporte de productos",
                productoRepositorio.findAll());
    }

    @GetMapping("/proveedores")
    public ResponseEntity<byte[]> reporteProveedores() throws IOException {
        return generarPDF("Reporte de proveedores",
                proveedorRepositorio.findAll());
    }

    @GetMapping("/ventas")
    public ResponseEntity<byte[]> reporteVentas() throws IOException {
        return generarPDF("Reporte de ventas",
                ventaRepositorio.findAll());
    }

    private ResponseEntity<byte[]> generarPDF(String titulo, List<?> registros)
            throws IOException {

        ByteArrayOutputStream salida = new ByteArrayOutputStream();

        try (PDDocument documento = new PDDocument()) {

            PDPage pagina = new PDPage();
            documento.addPage(pagina);

            PDPageContentStream contenido =
                    new PDPageContentStream(documento, pagina);

            contenido.beginText();
            contenido.setFont(
                    new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD),
                    16);
            contenido.newLineAtOffset(50, 750);
            contenido.showText(limpiarTexto(titulo));

            contenido.setFont(
                    new PDType1Font(Standard14Fonts.FontName.HELVETICA),
                    10);

            contenido.newLineAtOffset(0, -25);
            contenido.showText("Fecha de generacion: "
                    + LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

            contenido.newLineAtOffset(0, -25);
            contenido.showText("Cantidad de registros: "
                    + registros.size());

            contenido.newLineAtOffset(0, -30);

            int posicion = 0;

            for (Object registro : registros) {

                String linea = obtenerDatos(registro);

                if (posicion >= 35) {
                    contenido.endText();
                    contenido.close();

                    pagina = new PDPage();
                    documento.addPage(pagina);

                    contenido = new PDPageContentStream(documento, pagina);
                    contenido.beginText();
                    contenido.setFont(
                            new PDType1Font(
                                    Standard14Fonts.FontName.HELVETICA),
                            9);
                    contenido.newLineAtOffset(50, 750);
                    posicion = 0;
                }

                contenido.showText(limpiarTexto(linea));
                contenido.newLineAtOffset(0, -18);
                posicion++;
            }

            contenido.endText();
            contenido.close();

            documento.save(salida);
        }

        HttpHeaders encabezados = new HttpHeaders();
        encabezados.setContentType(MediaType.APPLICATION_PDF);
        encabezados.setContentDispositionFormData(
                "attachment", "reporte.pdf");

        return ResponseEntity.ok()
                .headers(encabezados)
                .body(salida.toByteArray());
    }

    private String obtenerDatos(Object objeto) {

        StringBuilder datos = new StringBuilder();

        Field[] campos = objeto.getClass().getDeclaredFields();

        for (Field campo : campos) {

            if (java.lang.reflect.Modifier.isStatic(campo.getModifiers())
                    || campo.isSynthetic()
                    || campo.getType().getPackageName()
                            .equals("uts.edu.java.corte3.modelo")) {
                continue;
            }

            try {
                campo.setAccessible(true);
                Object valor = campo.get(objeto);

                if (datos.length() > 0) {
                    datos.append(" | ");
                }

                datos.append(campo.getName())
                        .append(": ")
                        .append(valor == null ? "" : valor.toString());

            } catch (IllegalAccessException e) {
                // Se omite el campo si no puede consultarse.
            }
        }

        return datos.toString();
    }

    private String limpiarTexto(String texto) {

        String normalizado = Normalizer.normalize(
                texto, Normalizer.Form.NFD);

        normalizado = normalizado.replaceAll("\\p{M}", "");

        return normalizado.replaceAll("[^\\x20-\\x7E]", "?");
    }
}
