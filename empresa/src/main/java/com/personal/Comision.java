package com.personal;

public class Comision extends Empleado implements Pago{
 private double salarioMinimo;
 private int numCliente;
 private double montoCobrarCliente;

    public Comision(String DNI, String nombre, String apellido, int añoIngreso,double salarioMinimo,int numCliente, double montoCobrar) {
        super(DNI, nombre, apellido, añoIngreso);
        this.numCliente=numCliente;
        this.montoCobrarCliente=montoCobrar;
    }

    public int getNumCliente(){
        return this.numCliente;
    }

    @Override
    public double calcularSalario() {
       double salarioClientes=montoCobrarCliente*numCliente;
        if(salarioClientes>salarioMinimo){
             return salarioClientes;
        }else{
            return salarioMinimo;
        }

    }
    @Override
    public void imprimirRecibo(){
      System.out.println("recibo de pago Comision");
    }
   

    
  
}
