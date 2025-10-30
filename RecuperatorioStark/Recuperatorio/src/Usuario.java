public class Usuario implements IGestionPrestamos {
    private String nombre;
    private Publicacion[] prestamos;
    private int cantidadMaxPrestamos;
    private int cantidadActual; 

    public Usuario(String nombre, int cantidadMaxPrestamos) {
        this.nombre = nombre;
        this.cantidadMaxPrestamos = cantidadMaxPrestamos;
        this.prestamos = new Publicacion[cantidadMaxPrestamos];
        this.cantidadActual = 0;
    }

    @Override
    public void agregarPrestamo(Publicacion p) {
        if (cantidadActual < cantidadMaxPrestamos) {
            prestamos[cantidadActual] = p;
            cantidadActual++;
            System.out.println("Préstamo agregado: " + p.getTitulo());
        } else {
            System.out.println("No se pueden agregar más préstamos para " + nombre);
        }
    }

    @Override
    public void mostrarPrestamos() {
        System.out.println("Préstamos de " + nombre + ":");
        for (int i = 0; i < cantidadActual; i++) {
            Publicacion p = prestamos[i];
            String tipo = "";
            if (p instanceof Libro) {
                tipo = ((Libro) p).tipoPrestamo();
            } else if (p instanceof Revista) {
                tipo = ((Revista) p).tipoPrestamo();
            }
            System.out.println(p.mostrarDatos() + " → " + tipo);
        }
    }
}
