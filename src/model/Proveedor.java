package model;

public class Proveedor extends Persona {
    private String empresa;

    public Proveedor(String nombre, String apellido, Rut rut, Direccion direccion, String empresa) {
        super(nombre, apellido,rut, direccion);
        this.empresa= empresa;
    }

    public  String getEmpresa() {
        return empresa;
    }
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    @Override
    public String toString() {
        return "[PROVEEDOR] " + super.toString() + " | Empresa: " + empresa;
    }
    @Override
    public void registrar() {
        System.out.println("Proveedor registrado: " + getNombre() + " " + getApellido());
    }


}
