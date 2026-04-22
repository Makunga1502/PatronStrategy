package a.com.ux.strategy.Istrategy;

public class PublicTransportStrategy implements RouteStrategy{
    @Override
    public void buildRoute(String origin, String destination) {
        System.out.println("Calculando ruta de transporte " + "origen " + origin + "destino " + destination);
    }
}
