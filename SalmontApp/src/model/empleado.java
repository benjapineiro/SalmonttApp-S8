package model;

public class empleado extends persona implements registrable{
    private String cargo;

    public empleado(String nombre, String cargo){
        super(nombre);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Nombre: " + getNombre() +
                " | Cargo: " + cargo);
    }
}
