package ClientRMI;

import ServerRMI.CalculatriceIntrf;

import java.rmi.Naming;

public class CalculatriceClient {
    public static void main(String[] args) {
        try {
            CalculatriceIntrf calc = (CalculatriceIntrf) Naming.lookup("rmi://localhost/od");

            System.out.println("Addition: " + calc.add(5, 3));
            System.out.println("Soustraction: " + calc.sub(5, 3));
            System.out.println("Multiplication: " + calc.mul(5, 3));
            System.out.println("Division: " + calc.div(6, 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
}}
