package MugiwaraStore;

public class Producto {
    private  int idProducto;
    private String nombreProducto;
    private Double precio;

    public Producto (int idProducto, String nombreProducto, Double precio){
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.precio = precio;

    }


    public int getIdProducto() {
        return idProducto;
    }

    //public void setIdProducto(int idProducto) {        this.idProducto = idProducto;    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}

