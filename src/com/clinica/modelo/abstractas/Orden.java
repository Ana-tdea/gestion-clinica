package com.clinica.modelo.abstractas;

import java.time.LocalDate;

public abstract class Orden {

    protected int numeroOrden;
    protected String cedulaPaciente;
    protected String cedulaMedico;
    protected LocalDate fecheCreacion;
}
