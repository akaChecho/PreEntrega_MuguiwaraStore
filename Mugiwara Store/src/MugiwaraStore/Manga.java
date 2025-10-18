package MugiwaraStore;

public class Manga extends Producto {

    private int numeroTomo;
    private String editorial;
    private String autor;

    private static int contadorId = 0;

    public Manga(String nombre, Double precio, int numeroTomo, String editorial, String autor) {
        super(++contadorId, nombre, precio);
        this.numeroTomo = numeroTomo;
        this.editorial = editorial;
        this.autor = autor;
    }

     public int getNumeroTomo() {
        return numeroTomo;
    }

    public void setNumeroTomo(int numeroTomo) {
        this.numeroTomo = numeroTomo;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
