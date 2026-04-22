package a.com.ux.strategy.Istrategy;

public class BicycleStrategy implements RouteStrategy{
    @Override
    public void buildRoute(String origin, String destination) {
        System.out.println("Calculado ruta en bicicleta " + "origen " + origin + "destino " + destination);
    }
}
