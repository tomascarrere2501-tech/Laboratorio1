import java.util.Objects;
public class PabellonCirugia {
    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia(int numero, String especialidad) {
        this.numero = numero;
        this.especialidad = especialidad;
        this.estado = Estado.DISPONIBLE;
    }
    public int getNumero() {
        return numero;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public Estado getEstado() {
        return estado;
    }
    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        String nuevoNum = Integer.toString(this.numero);
        String nuevoEspecialidad=especialidad;
        String estadoMinuscula= this.estado.name().toLowerCase();
        return nuevoNum+", "+especialidad+", "+estadoMinuscula;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (otro == null || getClass() != otro.getClass()) return false;
        //casteito timido
        PabellonCirugia that = (PabellonCirugia) otro;
        return Objects.equals(numero, PabellonCirugia.this.numero);
    }

}


