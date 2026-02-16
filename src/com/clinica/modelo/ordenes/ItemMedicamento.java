package com.clinica.modelo.ordenes;

import com.clinica.modelo.abstractas.ItemOrden;
import com.clinica.modelo.inventario.Medicamento;

public class ItemMedicamento extends ItemOrden {

    private Medicamento medicamento;
    private String dosis;
    private String duracionTratamiento;
}
