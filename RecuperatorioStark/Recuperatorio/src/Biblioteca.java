public class Biblioteca {
    private String nombre;
    private Publicacion[] catalogo;
    private int cantidad;

    public Biblioteca(String nombre, int tamanio) {
        this.nombre = nombre;
        catalogo = new Publicacion[tamanio];
        cantidad = 0;
    }

    public void agregarPublicacion(Publicacion p) {
        if (cantidad < catalogo.length) { //El primer bug en esta linea era " catalogo.lenght -1", este dejaba un espacio vacio.
        //Borrando "-1" se elimina el bug
            catalogo[cantidad] = p;
            cantidad++;
        } else {
            System.out.println("No hay espacio disponible");
        }
    }

    public void mostrarCatalogo() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println(catalogo[i].mostrarDatos());
        }
    }

    public void ordenarPorAnioDesc() {
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - i - 1; j++) {
                if (catalogo[j].getAnioPublicacion() < catalogo[j + 1].getAnioPublicacion()) { //El segundo bug en esta linea era ">". El codigo pide ordenar empezando por los mas recientes, pero ">" los ordenaba al reves.
                //Cambiando ">" por "<" se elimina el bug
                    Publicacion aux = catalogo[j];
                    catalogo[j] = catalogo[j + 1];
                    catalogo[j + 1] = aux;
                }
            }
        }
    }

    public Publicacion buscarPorTitulo(String titulo) {
        for (int i = 0; i < cantidad; i++) {
            if (catalogo[i].getTitulo().equalsIgnoreCase(titulo)) { //El tercer y ultimo bug estaba en "catalogo[i].getNombre()...", en Publicacion se define "Titulo", no "Nombre"
            //Corregir "getNombre" por "getTitulo" soluciona el ultimo bug
            }
        }
        return null;
    }
}

