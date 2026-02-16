package com.clinica.modelo.ordenes;

import com.clinica.modelo.abstractas.ItemOrden;
import com.clinica.modelo.enums.Especialidad;
import com.clinica.modelo.inventario.Procedimiento;

public class ItemProcedimiento extends ItemOrden {

    private Procedimiento procedimiento;
    private int cantidad;
    private String frecuencia;
    private boolean requiereEspecialista;
    private Especialidad especialidad;
}
