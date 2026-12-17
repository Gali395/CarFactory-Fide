package Logica;

import Estructuras.Lista;
import Modelo.Carro;
import Modelo.Fabrica;
import Modelo.Material;
import Modelo.Tipo_material;

public class Generador_Materiales {

    public Material generarMaterial() {

        int numero = (int) (Math.random() * 6);

        switch (numero) {
            case 0:
                return new Material(Tipo_material.MOTOR_LUJO);

            case 1:
                return new Material(Tipo_material.MOTOR_DEPORTIVO);

            case 2:
                return new Material(Tipo_material.CARROCERIA);

            case 3:
                return new Material(Tipo_material.CARROCERIA_ESPECIAL);

            case 4:
                return new Material(Tipo_material.LLANTAS_DEPORTIVAS);

            default:
                return new Material(Tipo_material.LLANTAS_TRABAJO);
        }
    }

    public Lista<Material> generarMateriales(int cantidad) {

        Lista<Material> materiales = new Lista<>();

        for (int i = 0; i < cantidad; i++) {
            materiales.agregar(generarMaterial());
        }

        return materiales;
    }

    public Material generarMaterial(Fabrica fabrica) {

        if (fabrica == null || fabrica.getTiposCarro().estaVacia()) {
            return generarMaterial();
        }

        Lista<Tipo_material> materialesDisponibles = new Lista<>();
        Lista<Tipo_material> materialesNecesarios = new Lista<>();

        for (int i = 0; i < fabrica.getTiposCarro().getTamanio(); i++) {
            Carro carro = new Carro(fabrica.getTiposCarro().obtener(i));
            
            if (!materialesDisponibles.contiene(carro.getMotor())) {
                materialesDisponibles.agregar(carro.getMotor());
            }

            if (!materialesDisponibles.contiene(carro.getCarroceria())) {
                materialesDisponibles.agregar(carro.getCarroceria());
            }

            if (!materialesDisponibles.contiene(carro.getLlantas())) {
                materialesDisponibles.agregar(carro.getLlantas());
            }
        }

        for (int i = 0; i < materialesDisponibles.getTamanio(); i++) {

            Tipo_material tipo = materialesDisponibles.obtener(i);

            if (fabrica.getConstruccion().esMaterialUtil(tipo)) {
                materialesNecesarios.agregar(tipo);
            }
        }

        if (!materialesNecesarios.estaVacia()) {

            int posicion = (int) (Math.random() * materialesNecesarios.getTamanio());

            return new Material(materialesNecesarios.obtener(posicion));
        }

        int posicion = (int) (Math.random() * materialesDisponibles.getTamanio());

        return new Material(materialesDisponibles.obtener(posicion));
    }
}
