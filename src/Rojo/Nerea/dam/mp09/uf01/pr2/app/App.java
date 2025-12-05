package Rojo.Nerea.dam.mp09.uf01.pr2.app;

import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.view.console.VisitaMedicaConsoleView;

public class App {
    public static void main(String[] args) {
        try {
            System.out.println("=== APLICACIÓ D'ENCRIPTACIÓ DE VISITES MÈDIQUES ===");
            System.out.println("==================================================\n");
            
            VisitaMedicaConsoleView view = new VisitaMedicaConsoleView();
            view.inici();
            
        } catch (Exception e) {
            System.err.println("Error inicialitzant l'aplicació: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
