import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private String numero;
    private String plato;
    private int cantidad;
    private LocalDateTime fecha;

    public Pedido(String numero, String plato, int cantidad) {
        this.numero = numero;
        this.plato = plato;
        this.cantidad = cantidad;
        fecha=LocalDateTime.now();
    }

    public String getFecha() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    @Override
    public String toString() {
        return "Pedido:" +
                " numero:" + numero +
                " plato:" + plato +
                " cantidad:" + cantidad +
                " fecha:" + getFecha() + "\n";
    }
}