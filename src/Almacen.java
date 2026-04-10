import java.util.*;
public class Almacen {
    private Paquete[][] muelle = new Paquete[3][3];
    private HashSet<String> registroSeguridad  = new HashSet<>();
    private ArrayList<Paquete> colaSalida = new ArrayList<>();
    private HashMap<String, Integer> estadisticas = new HashMap<>();

    public boolean recibirPaquete(Paquete p, int col, int fila) {
        if (registroSeguridad.contains(p.getCodigo())) {
            System.out.println("Paquete duplicado detectado: " + p.getCodigo());
            return false;
        }

        // Buscar primera posición libre en el muelle
        for (int i = 0; i < muelle.length; i++) {
            for (int j = 0; j < muelle[i].length; j++) {
                if (muelle[i][j] == null) {
                    muelle[i][j] = p;
                    registroSeguridad.add(p.getCodigo());
                    System.out.println("Paquete recibido: " + p);
                    return true;
                }
            }
        }

        System.out.println("Muelle lleno. No se pudo recibir el paquete: " + p.getCodigo());
        return false;
    }

    public void enviarACamion(int fila, int col){
        int contador = 0;
        if (muelle[fila][col] != null){
            Paquete p = muelle[fila][col];
            colaSalida.add(muelle[fila][col]);
            muelle[fila][col] = null;
            contador = estadisticas.getOrDefault(p.getDestino(), 0);
            estadisticas.put(p.getDestino(), contador +1);
        }
        }
    public void mantenimientoSeguridad(double pesoMaximo) {
        Iterator<Paquete> it = colaSalida.iterator();

        while (it.hasNext()) {
            Paquete p = it.next();

            if (p.getPeso() > pesoMaximo) {
                it.remove();
            }
        }
    }

    public HashMap<String, Integer> getEstadisticas() {
        return estadisticas;
    }
}
