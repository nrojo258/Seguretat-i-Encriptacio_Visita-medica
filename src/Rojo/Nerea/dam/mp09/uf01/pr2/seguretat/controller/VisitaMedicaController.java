package Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.controller;

import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.repository.VisitaMedicaJSONRepository;
import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.service.VisitaMedicaService;
import java.time.LocalDate;
import java.util.List;

public class VisitaMedicaController {
    
    private VisitaMedicaService visitaMedicaService;
    private VisitaMedicaJSONRepository repository;
    
    public VisitaMedicaController() throws Exception {
        this.visitaMedicaService = new VisitaMedicaService();
        this.repository = new VisitaMedicaJSONRepository();
    }
    
    public VisitaMedicaController(String aesKeyBase64) {
        this.visitaMedicaService = new VisitaMedicaService(aesKeyBase64);
        this.repository = new VisitaMedicaJSONRepository();
    }
    
    public VisitaMedicaLog encriptarVisita(int idVisita, String nomPacient, String nomMetge, LocalDate data, String diagnostic, String algoritme) throws Exception {
        VisitaMedica visita = new VisitaMedica(idVisita, nomPacient, nomMetge, data, diagnostic);
        VisitaMedicaLog log = visitaMedicaService.encriptarVisitaMedica(visita, algoritme);
        
        repository.guardarVisita(log.getVisitaMedica());
        repository.guardarLog(log);
        
        return log;
    }
    
    public VisitaMedicaLog desencriptarVisita(int idVisita, String nomPacientEncriptat, String nomMetge, LocalDate data, String diagnosticEncriptat) throws Exception {
        VisitaMedica visitaEncriptada = new VisitaMedica(idVisita, nomPacientEncriptat, nomMetge, data, diagnosticEncriptat);
        return visitaMedicaService.desencriptarVisitaMedica(visitaEncriptada);
    }
    
    public List<VisitaMedica> obtenirTotesVisites() throws Exception {
        return repository.obtenirTotesVisites();
    }
    
    public List<VisitaMedicaLog> obtenirTotsLogs() throws Exception {
        return repository.obtenirTotsLogs();
    }
    
    public String obtenirClauAES() {
        return visitaMedicaService.getAESKeyBase64();
    }
}