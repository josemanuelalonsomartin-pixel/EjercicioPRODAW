void main() {
    Almacen almacen = new Almacen();
    Paquete p1 = new Paquete();
    p1.codigo = "001";
    p1.peso = 10;
    p1.destino = "Madrid";

    Paquete p2 = new Paquete();
    p2.codigo = "002";
    p2.peso = 25;
    p2.destino = "Barcelona";

    Paquete p3 = new Paquete();
    p3.codigo = "003";
    p3.peso = 15;
    p3.destino = "Valencia";

    Paquete p4 = new Paquete();
    p4.codigo = "001"; // duplicado
    p4.peso = 20;
    p4.destino = "Sevilla";

    almacen.recibirPaquete(p1, 0, 0);
    almacen.recibirPaquete(p2, 0, 1);
    almacen.recibirPaquete(p3, 1, 0);
    almacen.recibirPaquete(p4, 1, 1); // debe detectar duplicado

    // 2. Despacho de 2 paquetes
    almacen.enviarACamion(0, 0);
    almacen.enviarACamion(0, 1);

    // 3. Mantenimiento de seguridad (peso máximo 20)
    almacen.mantenimientoSeguridad(20);

    // 4. Informe final usando entrySet()
    System.out.println("\nInforme final:");
    for (Map.Entry<String, Integer> entry : almacen.getEstadisticas().entrySet()) {
        System.out.println("Destino: " + entry.getKey() +
                " | Cantidad de envíos: " + entry.getValue());
    }
}
