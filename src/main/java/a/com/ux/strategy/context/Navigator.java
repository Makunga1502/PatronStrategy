package a.com.ux.strategy.context;

import a.com.ux.strategy.Istrategy.PublicTransportStrategy;
import a.com.ux.strategy.Istrategy.RoadStrategy;
import a.com.ux.strategy.Istrategy.RouteStrategy;
import a.com.ux.strategy.Istrategy.WalkingStrategy;

public class Navigator {
    public static void main(String[] args) {
        RouteStrategy strategy = new PublicTransportStrategy();
        strategy.buildRoute("Xalapa ", "CDMX");
        strategy = new WalkingStrategy();
        strategy.buildRoute("General Daniel Plata ", "Generales 30");
        strategy = new RoadStrategy();
        strategy.buildRoute("Cuernava ", "CDMX");

    }
}
