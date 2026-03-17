public class Cafe {
    private String nombre;
    private String tamano;
    private double precio;

    public Cafe(String nombre, String tamano, double precio){
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;

    }

    public void MostrarTicket(Cafe cafe){
        System.out.println("Nombre: " + cafe.nombre);
        System.out.println("Tamano: " + cafe.tamano);
        System.out.println("Precio: " + cafe.precio);

    }
}
