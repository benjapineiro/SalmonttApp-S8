package model;

public class plantaProceso extends unidadOperativa implements registrable {
    private String capacidadProceso;

    public plantaProceso(String nombre, String comuna, String capacidadProceso){
        super(nombre, comuna);
        this.capacidadProceso = capacidadProceso;
    }

    public String getCapacidadProceso(){
        return capacidadProceso;
    }
    public void setCapacidadProceso(String capacidadProceso){
        this.capacidadProceso = capacidadProceso;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Planta de Proceso → " + getNombre() +
                " | Comuna: " + getComuna() +
                " | Capacidad: " + capacidadProceso);
    }
}


