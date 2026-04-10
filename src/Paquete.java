import java.util.Objects;

public class Paquete {
    String codigo;
    double peso;
    String destino;

    public String getCodigo() {
        return codigo;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Paquete paquete = (Paquete) o;
        return Objects.equals(codigo, paquete.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return "Paquete{" +
                "codigo='" + codigo + '\'' +
                ", peso=" + peso +
                ", destino='" + destino + '\'' +
                '}';
    }

    public String getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }
}
