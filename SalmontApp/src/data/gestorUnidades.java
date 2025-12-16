package data;

import model.centroCultivo;
import model.unidadOperativa;
import model.plantaProceso;
import java.util.ArrayList;
import model.persona;
import model.empleado;


public class gestorUnidades {

    public ArrayList<unidadOperativa> gestorU() {
        ArrayList<unidadOperativa> unidades = new ArrayList<>();

        unidades.add(new centroCultivo("Los Mares del Sur", "Puerto Escondido", 1450.75));
        unidades.add(new centroCultivo("Bahia Tranquila", "Caleta Verde", 2023.40));

        unidades.add(new plantaProceso("Rocas Azules", "Villa del Horizonte", "Alta"));
        unidades.add(new plantaProceso("Fiordo Esperanza", "Nueva Aurora", "Media-Alta"));



        return unidades;
    }

    public ArrayList<persona> gestorE(){
        ArrayList<persona> entidades = new ArrayList<>();

        entidades.add(new empleado("Jose", "Administrador"));
        entidades.add(new empleado("Felipe", "Contador"));
        entidades.add(new persona("Manuel"));



        return entidades;
    }



}
