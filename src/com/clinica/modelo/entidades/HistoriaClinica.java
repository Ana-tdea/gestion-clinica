package com.clinica.modelo.entidades;

import java.time.LocalDate;
import java.util.Map;

public class HistoriaClinica {

    private String cedulaPaciente;
    private Map<LocalDate, RegistroHistoriaClinica> registros;

}
