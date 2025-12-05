package Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.service;

import Rojo.Nerea.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;

public class ValidadorVisitaMedica {

    public static boolean validarVisitaMedica(VisitaMedica visita) {
        return visita != null &&
               visita.getIdVisita() > 0 &&
               visita.getNomPacient() != null && !visita.getNomPacient().isEmpty() &&
               visita.getNomMetge() != null && !visita.getNomMetge().isEmpty() &&
               visita.getData() != null &&
               visita.getDiagnostic() != null && !visita.getDiagnostic().isEmpty();
    }
}