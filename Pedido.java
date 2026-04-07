import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private String numero;
    private String descripcion;
    private LocalDateTime fecha;
    private int cantidad;

    public Pedido(String numero, String descripcion, int cantidad) {
        this.numero = numero;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        fecha=LocalDateTime.now();
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFecha() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Pedido" +
                "numero: " + numero +
                ", descripcion: " + descripcion+
                ", fecha: " + getFecha() +
                ", cantidad: " + cantidad + "\n";

    }
}
