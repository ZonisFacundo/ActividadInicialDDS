package plan;


public class PlanCorporativo extends Plan{
    double tarifaPersonalizada;
    double descuento;

    public PlanCorporativo(double tarifaPersonalizada, float descuento){
        this.tarifaPersonalizada = tarifaPersonalizada;
        this.descuento = descuento;
    }


    public double montoAPagar(int NumeroDeDispositivos){
        return tarifaPersonalizada * (1 - (descuento / 100));
    }

}
