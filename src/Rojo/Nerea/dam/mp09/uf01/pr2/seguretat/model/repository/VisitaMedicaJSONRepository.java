package Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.repository;

import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class VisitaMedicaJSONRepository {
    
    private static final String VISITES_FILE = "visites_mediques.txt";
    private static final String LOGS_FILE = "visites_logs.txt";
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
    
    public VisitaMedicaJSONRepository() {
        // Constructor vacío - sin Gson
    }
    
    public void guardarVisita(VisitaMedica visita) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(VISITES_FILE, true))) {
            writer.write(visitaToString(visita));
            writer.newLine();
        }
    }
    
    public void guardarLog(VisitaMedicaLog log) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOGS_FILE, true))) {
            writer.write(logToString(log));
            writer.newLine();
        }
    }
    
    public List<VisitaMedica> obtenirTotesVisites() throws IOException {
        List<VisitaMedica> visites = new ArrayList<>();
        File file = new File(VISITES_FILE);
        
        if (!file.exists()) {
            return visites;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    VisitaMedica visita = stringToVisita(line);
                    if (visita != null) {
                        visites.add(visita);
                    }
                }
            }
        }
        return visites;
    }
    
    public List<VisitaMedicaLog> obtenirTotsLogs() throws IOException {
        List<VisitaMedicaLog> logs = new ArrayList<>();
        File file = new File(LOGS_FILE);
        
        if (!file.exists()) {
            return logs;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    VisitaMedicaLog log = stringToLog(line);
                    if (log != null) {
                        logs.add(log);
                    }
                }
            }
        }
        return logs;
    }
    
    private String visitaToString(VisitaMedica visita) {
        return visita.getIdVisita() + "|" +
               visita.getNomPacient() + "|" +
               visita.getNomMetge() + "|" +
               visita.getData().format(dateFormatter) + "|" +
               visita.getDiagnostic();
    }
    
    private VisitaMedica stringToVisita(String str) {
        try {
            String[] parts = str.split("\\|");
            if (parts.length != 5) return null;
            
            VisitaMedica visita = new VisitaMedica();
            visita.setIdVisita(Integer.parseInt(parts[0]));
            visita.setNomPacient(parts[1]);
            visita.setNomMetge(parts[2]);
            visita.setData(LocalDate.parse(parts[3], dateFormatter));
            visita.setDiagnostic(parts[4]);
            
            return visita;
        } catch (Exception e) {
            return null;
        }
    }
    
    private String logToString(VisitaMedicaLog log) {
        return log.getAlgoritme() + "|" +
               log.getAccio() + "|" +
               visitaToString(log.getVisitaMedica());
    }
    
    private VisitaMedicaLog stringToLog(String str) {
        try {
            String[] parts = str.split("\\|", 3);
            if (parts.length != 3) return null;
            
            VisitaMedica visita = stringToVisita(parts[2]);
            if (visita == null) return null;
            
            return new VisitaMedicaLog(parts[0], parts[1], visita);
        } catch (Exception e) {
            return null;
        }
    }
}