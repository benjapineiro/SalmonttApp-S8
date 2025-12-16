package model;

public class persona implements registrable{
    private String nombre;


    public persona(String nombre){
        this.nombre = nombre;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

   @Override
    public void mostrarResumen(){
       System.out.println("Nombre: " + nombre);
   }
}
