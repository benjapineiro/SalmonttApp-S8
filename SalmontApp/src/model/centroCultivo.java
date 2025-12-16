package model;

public class centroCultivo extends unidadOperativa implements registrable {
    private double toneladasProduccion;

    public centroCultivo(String nombre, String comuna, double toneladasProduccion) {
        super(nombre, comuna);
        this.toneladasProduccion = toneladasProduccion;
    }

    public double getToneladasProduccion() {
        return toneladasProduccion;
    }

    public void setToneladasProduccion(double toneladasProduccion) {
        this.toneladasProduccion = toneladasProduccion;
    }


    @Override
    public void mostrarResumen() {
        System.out.println("Centro de Cultivo → " + getNombre() +
                " | Comuna: " + getComuna() +
                " | Producción: " + toneladasProduccion + " toneladas");
    }
}
