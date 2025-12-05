package Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.service;

import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;
import java.util.ArrayList;
import java.util.List;

public class VisitaMedicaService {
    
    private List<VisitaMedicaLog> logs = new ArrayList<>();
    private EncriptacioMD5Service md5Service = new EncriptacioMD5Service();
    private EncriptacioSHA256Service sha256Service = new EncriptacioSHA256Service();
    private EncriptacioAESService aesService;
    
    public VisitaMedicaService() throws Exception {
        this.aesService = new EncriptacioAESService();
    }
    
    public VisitaMedicaService(String aesKeyBase64) {
        this.aesService = new EncriptacioAESService(aesKeyBase64);
    }
    
    public VisitaMedicaLog encriptarVisitaMedica(VisitaMedica visita, String algoritme) throws Exception {
        if (!ValidadorVisitaMedica.validarVisitaMedica(visita)) {
            throw new IllegalArgumentException("Dades de la visita incompletes o incorrectes");
        }
        
        VisitaMedica visitaEncriptada = new VisitaMedica();
        visitaEncriptada.setIdVisita(visita.getIdVisita());
        visitaEncriptada.setNomMetge(visita.getNomMetge());
        visitaEncriptada.setData(visita.getData());
        
        switch (algoritme.toUpperCase()) {
            case "MD5":
                visitaEncriptada.setNomPacient(md5Service.encripta(visita.getNomPacient()));
                visitaEncriptada.setDiagnostic(md5Service.encripta(visita.getDiagnostic()));
                break;
                
            case "SHA256":
                visitaEncriptada.setNomPacient(sha256Service.encripta(visita.getNomPacient()));
                visitaEncriptada.setDiagnostic(sha256Service.encripta(visita.getDiagnostic()));
                break;
                
            case "AES":
                visitaEncriptada.setNomPacient(aesService.encripta(visita.getNomPacient()));
                visitaEncriptada.setDiagnostic(aesService.encripta(visita.getDiagnostic()));
                break;
                
            default:
                throw new IllegalArgumentException("Algorisme no suportat: " + algoritme);
        }
        
        VisitaMedicaLog log = new VisitaMedicaLog(algoritme, "ENCRIPTAR", visitaEncriptada);
        logs.add(log);
        return log;
    }
    
    public VisitaMedicaLog desencriptarVisitaMedica(VisitaMedica visitaEncriptada) throws Exception {
        if (!visitaEncriptada.getNomPacient().matches("[A-Za-z0-9+/=]+")) {
            throw new IllegalArgumentException("Les dades no semblen estar encriptades amb AES");
        }
        
        VisitaMedica visitaDesencriptada = new VisitaMedica();
        visitaDesencriptada.setIdVisita(visitaEncriptada.getIdVisita());
        visitaDesencriptada.setNomMetge(visitaEncriptada.getNomMetge());
        visitaDesencriptada.setData(visitaEncriptada.getData());
        
        try {
            visitaDesencriptada.setNomPacient(aesService.desencripta(visitaEncriptada.getNomPacient()));
            visitaDesencriptada.setDiagnostic(aesService.desencripta(visitaEncriptada.getDiagnostic()));
        } catch (Exception e) {
            throw new IllegalArgumentException("No s'ha pogut desencriptar. Assegura't que les dades estan encriptades amb AES");
        }
        
        VisitaMedicaLog log = new VisitaMedicaLog("AES", "DESENCRIPTAR", visitaDesencriptada);
        logs.add(log);
        return log;
    }
    
    public List<VisitaMedicaLog> getLogs() {
        return new ArrayList<>(logs);
    }
    
    public String getAESKeyBase64() {
        return aesService.getSecretKeyBase64();
    }
}