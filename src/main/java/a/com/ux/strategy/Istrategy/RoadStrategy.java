package a.com.ux.strategy.Istrategy;

public class RoadStrategy implements RouteStrategy{

    @Override
    public void buildRoute(String origin, String destination) {
        System.out.println("Calculando ruta de carretera " + "origen " + origin + "destino " + destination);

    }
}
