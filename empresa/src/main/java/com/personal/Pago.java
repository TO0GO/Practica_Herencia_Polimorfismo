package com.personal;

public interface Pago {
   default void imprimirRecibo(){
    System.out.println("Recibo impreso");
   }
}
