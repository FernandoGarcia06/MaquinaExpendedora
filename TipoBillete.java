public class TipoBillete {
    
    private int id;
    private String nombre;
    private double precio;
    private String tipoPapel;

    public TipoBillete(int id, String nombre, double precio, String tipoPapel) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.tipoPapel = tipoPapel;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getTipoPapel() { return tipoPapel; }

    @Override
    public String toString() {
        return "Billete{" + "id=" + id + ", nombre='" + nombre + '\'' +
                ", precio=" + precio + ", tipoPapel='" + tipoPapel + '\'' + '}';
    }
}

