package com.personal;

public abstract class Empleado {
    private String DNI;
    private String nombre;
    private String apellido;
    private int añoIngreso;

    public Empleado(String DNI,String nombre,String apellido, int añoIngreso){
       this.DNI=DNI;
       this.nombre=nombre;
       this.apellido=apellido;
       this.añoIngreso=añoIngreso;

    }
    
    public int getAñoIngreso(){
        return this.añoIngreso;
    }

    public abstract double calcularSalario();

    public String nombreCompleto(){
        return nombre+" "+apellido;
    }


}
