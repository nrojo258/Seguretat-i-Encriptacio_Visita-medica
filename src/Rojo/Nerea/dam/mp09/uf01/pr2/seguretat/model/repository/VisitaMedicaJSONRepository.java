package Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.repository;

import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class VisitaMedicaJSONRepository {
    
    private static final String VISITES_FILE = "visites_mediques.json";
    private static final String LOGS_FILE = "visites_logs.json";
    private Gson gson;
    
    public VisitaMedicaJSONRepository() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(LocalDate.class, new LocalDateAdapter());
        gsonBuilder.setPrettyPrinting();
        this.gson = gsonBuilder.create();
    }
    
    public void guardarVisita(VisitaMedica visita) throws IOException {
        List<VisitaMedica> visites = obtenirTotesVisites();
        visites.add(visita);
        
        try (FileWriter writer = new FileWriter(VISITES_FILE)) {
            gson.toJson(visites, writer);
        }
    }
    
    public void guardarLog(VisitaMedicaLog log) throws IOException {
        List<VisitaMedicaLog> logs = obtenirTotsLogs();
        logs.add(log);
        
        try (FileWriter writer = new FileWriter(LOGS_FILE)) {
            gson.toJson(logs, writer);
        }
    }
    
    public List<VisitaMedica> obtenirTotesVisites() throws IOException {
        try (FileReader reader = new FileReader(VISITES_FILE)) {
            Type listType = new TypeToken<ArrayList<VisitaMedica>>(){}.getType();
            List<VisitaMedica> visites = gson.fromJson(reader, listType);
            return visites != null ? visites : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
    
    public List<VisitaMedicaLog> obtenirTotsLogs() throws IOException {
        try (FileReader reader = new FileReader(LOGS_FILE)) {
            Type listType = new TypeToken<ArrayList<VisitaMedicaLog>>(){}.getType();
            List<VisitaMedicaLog> logs = gson.fromJson(reader, listType);
            return logs != null ? logs : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}

class LocalDateAdapter implements com.google.gson.JsonSerializer<LocalDate>, com.google.gson.JsonDeserializer<LocalDate> {
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
    
    @Override
    public com.google.gson.JsonElement serialize(LocalDate src, java.lang.reflect.Type typeOfSrc,
            com.google.gson.JsonSerializationContext context) {
        return new com.google.gson.JsonPrimitive(formatter.format(src));
    }
    
    @Override
    public LocalDate deserialize(com.google.gson.JsonElement json, java.lang.reflect.Type typeOfT,
            com.google.gson.JsonDeserializationContext context) throws com.google.gson.JsonParseException {
        return LocalDate.parse(json.getAsString(), formatter);
    }
}