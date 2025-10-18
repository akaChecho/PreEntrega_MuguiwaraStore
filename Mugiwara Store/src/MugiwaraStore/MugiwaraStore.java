package MugiwaraStore;

import java.util.ArrayList;
import java.util.Scanner;

public class MugiwaraStore {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        ArrayList<Manga> mangasDB = new ArrayList<>();
        cargaInicialMangas(mangasDB);

        int opcionUsuario;


        System.out.println(separadorMenu() +
                "\n\t\t\tBienvenido a Muguiwara Store 🧙‍️\n" +
                "El lugar donde encontrarás tus Mangas favoritos 📖🍜🍙\n" +
                separadorMenu());


        label:
        while (true) {
            System.out.println(separadorAcciones() + "\n" +
                    "\tMenú Principal \n\n" + """
                    1️⃣ Listar mangas
                    2️⃣ Cargar nuevo manga
                    3️⃣ Buscar manga por nombre
                    4️⃣ Editar manga por id
                    5️⃣ Borrar manga por id
                    0️⃣ Salir
                    """);
            opcionUsuario = entrada.nextInt();


            switch (opcionUsuario) {
                case 1 -> listarMangas(mangasDB);
                case 2 -> crearManga(mangasDB);
                case 3 -> buscarMangaPorNombre(mangasDB);
                case 4 -> editarManga(mangasDB);
                case 5 -> borrarManga(mangasDB);
                case 0 -> {
                    System.out.println(separadorAcciones() + "\n" + "Gracias por utilizar Muguiwara Store 🧙‍♂️");
                    break label;
                }
                default -> System.out.println("Opción incorrecta, intente de nuevo");
            }
        }

    }

    public static String separadorMenu() {
        return "◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►◄►";
    }

    public static String separadorAcciones() {
        return "◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻◅▻";
    }


    public static void pausa() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("\n🧙🧙 Pulse ENTER para continuar 🧙‍🧙");
        entrada.nextLine();
        //for (int i = 0; i <20; i++) System.out.println();

    }

    public static void cargaInicialMangas(ArrayList<Manga> mangas) {

        mangas.add(new Manga("Naruto", 500.0, 1, "Shueisha", "Masashi Kishimoto"));
        mangas.add(new Manga("One Piece", 600.0, 101, "Shueisha", "Eiichiro Oda"));
        mangas.add(new Manga("Dragon Ball", 450.0, 1, "Shueisha", "Akira Toriyama"));
        mangas.add(new Manga("Dragon Ball Z", 480.0, 20, "Shueisha", "Akira Toriyama"));
        mangas.add(new Manga("Bleach", 550.0, 1, "Shueisha", "Tite Kubo"));
        mangas.add(new Manga("Fullmetal Alchemist", 520.0, 1, "Square Enix", "Hiromu Arakawa"));
        mangas.add(new Manga("Attack on Titan", 580.0, 1, "Kodansha", "Hajime Isayama"));
        mangas.add(new Manga("Death Note", 500.0, 1, "Shueisha", "Tsugumi Ohba / Takeshi Obata"));
        mangas.add(new Manga("Demon Slayer", 590.0, 1, "Shueisha", "Koyoharu Gotouge"));
        mangas.add(new Manga("Jujutsu Kaisen", 600.0, 1, "Shueisha", "Gege Akutami"));
        mangas.add(new Manga("Dan Da Dan", 610.0, 1, "Shueisha", "Yukinobu Tatsu"));
    }

    public static void listarMangas(ArrayList<Manga> mangas) {
        if (mangas.isEmpty()) {
            System.out.println("No hay mangas cargados 🧙‍♂️");
        } else {
            System.out.println(separadorAcciones() + "\n1️⃣Lista de mangas\n");

            int contador = 0;
            for (Manga manga : mangas) {
                System.out.printf("💠 %d ▫️ \"%s\" by %s ▫️ Tomo %d de editorial %S\n",
                        manga.getIdProducto(), manga.getNombreProducto(), manga.getAutor(),manga.getNumeroTomo(), manga.getEditorial());

            }
            pausa();
        }
    }

    public static void crearManga(ArrayList<Manga> mangas) {
        Scanner entrada = new Scanner(System.in);
        System.out.println(separadorAcciones() + "\n2️⃣ Cargar nuevo manga\n");
        System.out.println("Ingrese el nombre del nuevo manga\n");
        String nombreManga = entrada.nextLine();
        //TOD INCORPORAR VALIDACIONES PARA TODOS LOS DATOS SOLICITADOS. P
        System.out.println("Ingrese el precio\n");
        Double precioManga = entrada.nextDouble();
        System.out.println("Ingrese el número de tomo\n");
        int numeroTomo = entrada.nextInt();
        entrada.nextLine();
        System.out.println("Ingrese la editorial\n");
        String editorial = entrada.nextLine();
        System.out.println("Ingrese el autor \n");
        String autor = entrada.nextLine();
        mangas.add(new Manga(nombreManga, precioManga, numeroTomo, editorial, autor));
        System.out.println("Carga exitosa: ✅");
        System.out.println();
        pausa();
    }

    public static String formatoBusqueda(String texto) {
        return texto.trim().toLowerCase();

    }

    public static boolean estaIncludo(String nombreCompleto, String nombreParcial) {
        String nombreCompletoFormateado = formatoBusqueda(nombreCompleto);
        return nombreCompletoFormateado.contains(formatoBusqueda(nombreParcial));
    }

    public static void buscarMangaPorNombre(ArrayList<Manga> mangas) {
        Scanner entrada = new Scanner(System.in);
        System.out.println(separadorAcciones() + "\n3️⃣ Búsqueda de manga por nombre\n");
        System.out.println("Ingrese el nombre del manga a buscar:\n");
        String busquedaPorNombre = entrada.nextLine();
        ArrayList<Manga> mangasEncontrados = new ArrayList<>();
        for (Manga manga : mangas) {
            if (estaIncludo(manga.getNombreProducto(), busquedaPorNombre)) {
                mangasEncontrados.add(manga);
            }
        }
        listarMangas(mangasEncontrados);
    }


    public static void editarManga(ArrayList<Manga> mangas) {
        System.out.println(separadorAcciones() + "\n4️⃣ Editar de manga por id\n");
        System.out.println("Ingrese el id del manga a editar :\n");
        Scanner entrada = new Scanner(System.in);
        int idManga = entrada.nextInt();
        boolean existeID = false;
        for (Manga manga : mangas) {
            if (manga.getIdProducto() == idManga) {
                existeID = true;
                String nombreOriginalManga = manga.getNombreProducto();
                label:
                while (true) {
                    System.out.println("¿Desea editar el nombre del  manga : \"" + nombreOriginalManga + "\"?\n" + """
                                    1️⃣ Editar
                                    2️⃣ Cancelar
                            """);
                    int opcionUsuario = entrada.nextInt();
                    entrada.nextLine();
                    switch (opcionUsuario) {
                        case 1 -> {
                            System.out.println("Ingrese nuevo nombre del manga");
                            String nuevoNombreMaga = entrada.nextLine();
                            //TODO incorporar validaciones
                            manga.setNombreProducto(nuevoNombreMaga);
                            System.out.printf("El nombre del manga fue modificado de \"%s\" a \"%s\"\n", nombreOriginalManga, nuevoNombreMaga);
                            System.out.println("Edición exitosa ✅");
                            pausa();
                            break label;
                        }
                        case 2 -> {
                            System.out.println("Edición cancelada ❌");
                            break label;
                        }
                        default -> System.out.println("️⚠️Opción incorrecta, intente de nuevo");

                    }

                }
            }
        }
        if (existeID == false) {
            System.out.println("No se encontraron coincidencias 🧙‍♂️");
        }
    }

    public static void borrarManga(ArrayList<Manga> mangas) {
        System.out.println(separadorAcciones() + "\n5️⃣ Borrar de manga por id\n");
        System.out.println("Ingrese el id del manga a borrar:\n");
        Scanner entrada = new Scanner(System.in);
        //TODO incorporar validaciones
        int idManga = entrada.nextInt();
        entrada.nextLine();
        boolean existeID = false;
        int indiceParaEliminar = -1;

        for (int i = 0; i < mangas.size(); i++) {
            if (mangas.get(i).getIdProducto() == idManga) {
                indiceParaEliminar = i;
                existeID = true;
                break;
            }
        }

        if (existeID == false) {
            System.out.println("No se encontraron coincidencias 🧙‍♂️");
            return;
        }else {

            String nombreOriginalManga =  mangas.get(indiceParaEliminar).getNombreProducto();

            while (true) {
                System.out.println("¿Desea eliminar el manga: \"" + nombreOriginalManga + "\"?\n" + """
                        1️⃣ Eliminar
                        2️⃣ Cancelar
                        """);
                int opcionUsuario = entrada.nextInt();
                entrada.nextLine();

                switch (opcionUsuario) {
                    case 1 -> {
                        mangas.remove(indiceParaEliminar);
                        System.out.printf("El manga \"%s\" se eliminó de forma exitosa ✅%n", nombreOriginalManga);
                        pausa();
                        return;
                    }
                    case 2 -> {
                        System.out.println("Eliminación cancelada ❌");
                        return;
                    }
                    default -> System.out.println("️⚠️ Opción incorrecta, intente de nuevo");
                }
            }
        }
    }

}


