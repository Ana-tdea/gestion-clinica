package com.clinica.modelo.entidades;

import com.clinica.modelo.abstractas.Persona;
import com.clinica.modelo.enums.Genero;

public class Paciente extends Persona {

    private Genero genero;
    private SeguroMedico seguroMedico;
    private ContactoEmergencia contactoEmergencia;
}
