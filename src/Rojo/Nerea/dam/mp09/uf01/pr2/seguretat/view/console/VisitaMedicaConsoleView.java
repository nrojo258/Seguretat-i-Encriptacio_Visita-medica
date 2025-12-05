package Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.view.console;

import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.controller.VisitaMedicaController;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class VisitaMedicaConsoleView {
    
    private VisitaMedicaController controller;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;
    
    public VisitaMedicaConsoleView() throws Exception {
        this.controller = new VisitaMedicaController();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }
    
    public void inici() {
        boolean sortir = false;
        
        while (!sortir) {
            mostrarMenu();
            int opcio = llegirEnter("Selecciona una opció: ");
            
            try {
                switch (opcio) {
                    case 1:
                        encriptarVisita();
                        break;
                    case 2:
                        desencriptarVisita();
                        break;
                    case 3:
                        mostrarVisites();
                        break;
                    case 4:
                        mostrarLogs();
                        break;
                    case 5:
                        mostrarClauAES();
                        break;
                    case 0:
                        sortir = true;
                        System.out.println("Sortint de l'aplicació...");
                        break;
                    default:
                        System.out.println("Opció no vàlida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            
            System.out.println("\nPrem Enter per continuar...");
            scanner.nextLine();
        }
        
        scanner.close();
    }
    
    private void mostrarMenu() {
        System.out.println("\n=== GESTIÓ DE VISITES MÈDIQUES ENCRIPTADES ===");
        System.out.println("1. Encriptar visita mèdica");
        System.out.println("2. Desencriptar visita mèdica (AES)");
        System.out.println("3. Mostrar totes les visites");
        System.out.println("4. Mostrar logs d'operacions");
        System.out.println("5. Mostrar clau AES (Base64)");
        System.out.println("0. Sortir");
    }
    
    private void encriptarVisita() throws Exception {
        System.out.println("\n--- ENCRIPTAR VISITA MÈDICA ---");
        
        int idVisita = llegirEnter("ID de la visita: ");
        String nomPacient = llegirText("Nom del pacient: ");
        String nomMetge = llegirText("Nom del metge: ");
        LocalDate data = llegirData("Data de la visita (dd/MM/yyyy): ");
        String diagnostic = llegirText("Diagnòstic: ");
        
        System.out.println("\nAlgorismes disponibles:");
        System.out.println("1. MD5");
        System.out.println("2. SHA256");
        System.out.println("3. AES");
        int algoOpcio = llegirEnter("Selecciona algorisme (1-3): ");
        
        String algoritme;
        switch (algoOpcio) {
            case 1:
                algoritme = "MD5";
                break;
            case 2:
                algoritme = "SHA256";
                break;
            case 3:
                algoritme = "AES";
                break;
            default:
                throw new IllegalArgumentException("Opció no vàlida");
        }
        
        VisitaMedicaLog log = controller.encriptarVisita(idVisita, nomPacient, nomMetge, data, diagnostic, algoritme);
        
        System.out.println("\nVisita encriptada amb èxit!");
        System.out.println("Algorisme: " + log.getAlgoritme());
        System.out.println("Acció: " + log.getAccio());
        System.out.println("Visita encriptada: " + log.getVisitaMedica());
    }
    
    private void desencriptarVisita() throws Exception {
        System.out.println("\n--- DESENCRIPTAR VISITA MÈDICA (AES) ---");
        
        int idVisita = llegirEnter("ID de la visita: ");
        String nomPacientEncriptat = llegirText("Nom del pacient (encriptat): ");
        String nomMetge = llegirText("Nom del metge: ");
        LocalDate data = llegirData("Data de la visita (dd/MM/yyyy): ");
        String diagnosticEncriptat = llegirText("Diagnòstic (encriptat): ");
        
        VisitaMedicaLog log = controller.desencriptarVisita(idVisita, nomPacientEncriptat, nomMetge, data, diagnosticEncriptat);
        
        System.out.println("\nVisita desencriptada amb èxit!");
        System.out.println("Algorisme: " + log.getAlgoritme());
        System.out.println("Acció: " + log.getAccio());
        System.out.println("Visita desencriptada: " + log.getVisitaMedica());
    }
    
    private void mostrarVisites() throws Exception {
        System.out.println("\n--- LLISTAT DE VISITES ---");
        List<VisitaMedica> visites = controller.obtenirTotesVisites();
        
        if (visites.isEmpty()) {
            System.out.println("No hi ha visites emmagatzemades.");
        } else {
            for (int i = 0; i < visites.size(); i++) {
                System.out.println("\nVisita #" + (i + 1) + ":");
                System.out.println(visites.get(i));
            }
        }
    }
    
    private void mostrarLogs() throws Exception {
        System.out.println("\n--- LOGS D'OPERACIONS ---");
        List<VisitaMedicaLog> logs = controller.obtenirTotsLogs();
        
        if (logs.isEmpty()) {
            System.out.println("No hi ha logs d'operacions.");
        } else {
            for (int i = 0; i < logs.size(); i++) {
                System.out.println("\nLog #" + (i + 1) + ":");
                System.out.println(logs.get(i));
            }
        }
    }
    
    private void mostrarClauAES() {
        System.out.println("\n--- CLAU AES (Base64) ---");
        System.out.println("Clau: " + controller.obtenirClauAES());
        System.out.println("\nIMPORTANT: Guarda aquesta clau per poder desencriptar les dades!");
    }
    
    private int llegirEnter(String missatge) {
        while (true) {
            try {
                System.out.print(missatge);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Si us plau, introdueix un número vàlid.");
            }
        }
    }
    
    private String llegirText(String missatge) {
        System.out.print(missatge);
        return scanner.nextLine();
    }
    
    private LocalDate llegirData(String missatge) {
        while (true) {
            try {
                System.out.print(missatge);
                String dataStr = scanner.nextLine();
                return LocalDate.parse(dataStr, dateFormatter);
            } catch (Exception e) {
                System.out.println("Format de data incorrecte. Utilitza dd/MM/yyyy");
            }
        }
    }
}