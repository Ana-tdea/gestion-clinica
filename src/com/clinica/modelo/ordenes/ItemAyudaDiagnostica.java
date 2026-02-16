package com.clinica.modelo.ordenes;

import com.clinica.modelo.abstractas.ItemOrden;
import com.clinica.modelo.enums.Especialidad;
import com.clinica.modelo.inventario.AyudaDiagnostica;

public class ItemAyudaDiagnostica extends ItemOrden {

    private AyudaDiagnostica ayudaDiagnostica;
    private int cantidad;
    private boolean requiereEspecialista;
    private Especialidad especialidad;
}
