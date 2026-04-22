package a.com.ux.strategy.Istrategy;

public class WalkingStrategy implements RouteStrategy{
    @Override
    public void buildRoute(String origin, String destination) {
        System.out.println("Calculando ruta caminando " + "origen " + origin + "destino " + destination);
    }
}
