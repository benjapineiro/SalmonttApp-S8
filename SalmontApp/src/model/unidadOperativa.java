package model;

public class unidadOperativa implements registrable {
    private String nombre;
    private String comuna;

    public unidadOperativa(String nombre, String comuna) {
        this.nombre = nombre;
        this.comuna = comuna;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }


@Override
    public void mostrarResumen(){
    System.out.println("Unidad Operativa: " + nombre + " | Comuna: " + comuna);
}

}