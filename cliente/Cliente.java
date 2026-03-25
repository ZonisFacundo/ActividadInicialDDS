package cliente;

import facturaMensual.*;
import plan.*;

public  class Cliente {
    public FacturaMensual facturaActual = new FacturaMensual(this);

    public Plan planActual;

    private int NumeroDeDispositivos; 

   public int NumeroDeDispositivos(){
    return NumeroDeDispositivos;
   }
   public Cliente (int nroDisp,Plan plan){
    NumeroDeDispositivos = nroDisp;
    planActual = plan;
   }

    public Plan getPlanActual(){
        return this.planActual;
    }
    public double averiguarMontoAPagar() {
        return this.facturaActual.calcularMonto(); 
    }
}




