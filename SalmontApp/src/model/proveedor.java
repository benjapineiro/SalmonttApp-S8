package model;

public class proveedor implements registrable{

    private String nombreEmpresa;
    private String tipoProducto;

    public proveedor (String nombreEmpresa, String tipoProducto){
        this.nombreEmpresa = nombreEmpresa;
        this.tipoProducto = tipoProducto;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public String getTipoProducto(){
        return  tipoProducto;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Proveedor → " + nombreEmpresa +
                " | Producto: " + tipoProducto);
    }
}

