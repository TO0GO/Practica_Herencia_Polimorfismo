package com.personal;

public class Main {
    public static void main(String[] args) {
        Empresa emp=new Empresa();
        //Empleados Sueldo Fijo
        emp.ingresarEmpleado(new SalarioFijo("123456", "Mateo", "Peres", 2020, 450.25));
        emp.ingresarEmpleado(new SalarioFijo("789456", "Pedro", "Caseres", 2023, 550.25));
    
        //Empleado Comision
        emp.ingresarEmpleado(new Comision("456123", "Lucas", "Salas", 2023, 450.26,8 , 25.00)); 
        emp.ingresarEmpleado(new Comision("65417", "Juan", "Dominguez", 2020, 450.26,10, 25.00)); 
        
        emp.imprimirEmpleado();
        
        System.out.println("Empleado con mas comision "+emp.empleadoConMasComision().nombreCompleto());

        emp.imprimirPago();
    
    }
}