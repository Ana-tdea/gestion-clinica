package com.clinica.modelo.entidades;

import com.clinica.modelo.abstractas.Orden;

import java.time.LocalDate;
import java.util.List;

public class Factura {

    private Paciente paciente;
    private Usuario medico;
    private SeguroMedico seguroMedico;
    private List<Orden> ordenes;
    private double totalServicios;
    private double copago;
    private double totalAPagar;
    private LocalDate fechaEmision;

}
