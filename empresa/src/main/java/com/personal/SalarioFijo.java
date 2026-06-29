package com.personal;

import java.time.LocalDate;

public class SalarioFijo extends Empleado implements Pago{
    
   private double sueldoBasico;
  

    public SalarioFijo(String DNI, String nombre, String apellido, int añoIngreso,double sueldoBasico) {
        super(DNI, nombre, apellido, añoIngreso);
        this.sueldoBasico=sueldoBasico;
    
    }


    @Override
    public double calcularSalario() {
      
        int antiguedad=LocalDate.now().getYear()-getAñoIngreso();
       if(antiguedad>5){
          return sueldoBasico+(sueldoBasico*0.10);
       }else if(antiguedad>=2 && antiguedad <=5 ){
          return sueldoBasico+(sueldoBasico*0.05);
       }else if(antiguedad<2){
          return sueldoBasico;
       }
       return 0.00;
    
    }
    @Override
    public void imprimirRecibo(){
      System.out.println("recibo de pago Salario fijo");
    }
   
   

    
}
