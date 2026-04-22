package a.com.ux.strategy.context;

import a.com.ux.strategy.Istrategy.BicycleStrategy;
import a.com.ux.strategy.Istrategy.RouteStrategy;

import java.util.Scanner;

public class NavigatorSC {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

        System.out.println("Escribe un origen");
        String origen = sc.nextLine();
        System.out.println("Escribe un destino");
        String destino = sc.nextLine();
        System.out.println("Escoge una estrategia de ruta:" +
                "Public Transport, " +
                "Walking, " +
                "Bicycle, " +
                "Car " );
        String opciones = sc.nextLine();
        System.out.println("origen de " + origen + "con destino a " + destino  + " con la opcion " + opciones );

    }
}
