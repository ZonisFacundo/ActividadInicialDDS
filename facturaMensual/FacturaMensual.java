package facturaMensual;

import cliente.*;

public  class FacturaMensual { 

    public Cliente cliente;

    public FacturaMensual(Cliente c){
        this.cliente = c;
    }
    public double calcularMonto(){
      
      
      return  cliente.getPlanActual().montoAPagar(cliente.NumeroDeDispositivos());
    }
}   