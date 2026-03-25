package plan;


public class PlanComercio extends Plan{
    double tarifaBase = 10;
    int adicionalPorDispositivo = 2;

    public double montoAPagar(int NumeroDeDispositivos){
        return tarifaBase + adicionalPorDispositivo * NumeroDeDispositivos;
    }

}
