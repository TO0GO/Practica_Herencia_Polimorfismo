package com.personal;

public class Empresa {
    private static final int NUM=4;
    Empleado [] empleados;

    public Empresa(){
        empleados=new Empleado[NUM];
    }


    int indice=0;
    public void ingresarEmpleado(Empleado e){
        if(indice<empleados.length){
           empleados[indice]=e;
           indice++;
        }
    }

    public void imprimirEmpleado(){
        for(Empleado e:empleados){
            if(e!=null){  //evita NullPointerException
              System.out.println(e.calcularSalario());
            }
        }
    }

    public Empleado empleadoConMasComision(){
        Empleado eMasComision=null;
        
        int max=-1;
        for(Empleado e:empleados){
            if(e instanceof Comision){
               Comision emp=(Comision) e;

               int num=emp.getNumCliente();
               if(num>max){
                 max=num;
                 eMasComision=e;
               }
            }
        }
        return eMasComision;
    }

    public void imprimirPago(){
       for(Empleado e:empleados){
        if(e instanceof Pago){
           Pago pg=(Pago)e;
           pg.imprimirRecibo();
        }
       }
    }

}