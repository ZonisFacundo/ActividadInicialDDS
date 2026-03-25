package tests; // O el paquete que uses para tus pruebas

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import cliente.Cliente;
import plan.PlanComercio;
import plan.PlanCorporativo;
import plan.PlanHogar;

public class FacturaMensualTest {

    @Test
    public void testCalcularMontoPlanHogar() {

        PlanHogar plan = new PlanHogar();
        Cliente miCasa = new Cliente(15, plan);
        
        double monto = miCasa.averiguarMontoAPagar();
        
        assertEquals(10.0, monto, "El Hogar debe pagar 10 de tarifa base sin importar los dispositivos.");
    }

    @Test
    public void testCalcularMontoPlanComercio() {

        PlanComercio plan = new PlanComercio();
        Cliente miLocal = new Cliente(5, plan);
        
        double monto = miLocal.averiguarMontoAPagar();
        
        assertEquals(20.0, monto, "El Comercio con 5 dispositivos debe abonar 20.0.");
    }

    @Test
    public void testCalcularMontoPlanCorporativo() {

        PlanCorporativo plan = new PlanCorporativo(1000.0, 10.0f);
        Cliente miEmpresa = new Cliente(50, plan); // Los dispositivos no afectan
        
        double monto = miEmpresa.averiguarMontoAPagar();
        
        assertEquals(900.0, monto, "El Corporativo con tarifa 1000 y 10% descuento debe abonar 900.0.");
    }
    
}