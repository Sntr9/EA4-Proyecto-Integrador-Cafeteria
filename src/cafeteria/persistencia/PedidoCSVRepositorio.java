package cafeteria.persistencia;

import cafeteria.descuento.ResultadoDescuento;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Guarda el historial de pedidos en un archivo CSV que se puede abrir con
 * Excel o Google Sheets. Cada cálculo agrega una línea al final.
 */
public class PedidoCSVRepositorio implements RepositorioPedidos {

    private static final String ENCABEZADO = "fecha,monto_inicial,descuento,total_final,regla_aplicada";
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Path archivo;

    public PedidoCSVRepositorio(Path archivo) {
        this.archivo = archivo;
    }

    @Override
    public String getNombre() {
        return "CSV (" + archivo.getFileName() + ")";
    }

    /** Si el archivo no existe, lo crea con la fila de encabezado. */
    @Override
    public void preparar() throws PersistenciaException {
        if (Files.exists(archivo)) {
            return;
        }
        try (BufferedWriter writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)) {
            writer.write(ENCABEZADO);
            writer.newLine();
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo crear " + archivo, e);
        }
    }

    @Override
    public void guardar(ResultadoDescuento r) throws PersistenciaException {
        String linea = String.format(Locale.US, "%s,%.2f,%.2f,%.2f,\"%s\"",
                r.getFecha().format(FORMATO_FECHA),
                r.getMontoInicial(),
                r.getDescuento(),
                r.getTotalFinal(),
                r.getReglaAplicada().replace("\"", "\"\""));

        // try-with-resources también aplica a archivos: el writer se cierra solo
        try (BufferedWriter writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(linea);
            writer.newLine();
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo escribir en " + archivo, e);
        }
    }
}
