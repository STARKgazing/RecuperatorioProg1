public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", 10);

        Libro libro1 = new Libro("La Torre Oscura", 1982, "Stephen King");
        Libro libro2 = new Libro("Hatomic Habits", 2018, "James Clear");
        Revista revista1 = new Revista("National Geographic", 2023, 120);
        Revista revista2 = new Revista("Muy Interesante", 2024, 58);

        biblioteca.agregarPublicacion(libro1);
        biblioteca.agregarPublicacion(libro2);
        biblioteca.agregarPublicacion(revista1);
        biblioteca.agregarPublicacion(revista2);

        System.out.println("\n--- Catálogo original ---");
        biblioteca.mostrarCatalogo();

        biblioteca.ordenarPorAnioDesc();
        System.out.println("\n--- Catálogo ordenado (más recientes primero) ---");
        biblioteca.mostrarCatalogo();

        String tituloBuscado = "1984";
        System.out.println("\n--- Buscando publicación por título: " + tituloBuscado + " ---");
        Publicacion encontrada = biblioteca.buscarPorTitulo(tituloBuscado);
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.mostrarDatos());
        } else {
            System.out.println("No se encontró la publicación.");
        }

        IGestionPrestamos usuario = new Usuario("Laura", 3);

        usuario.agregarPrestamo(libro1);
        usuario.agregarPrestamo(revista2);
        usuario.agregarPrestamo(libro2);

        System.out.println("\n--- Préstamos del usuario ---");
        usuario.mostrarPrestamos();
    }
}
