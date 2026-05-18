package servicio;

import modelo.Expedicion;
import modelo.Participante;

import java.util.ArrayList;

public class AgenciaServicio {

    private ArrayList<Expedicion> catalogo;

    public AgenciaServicio() {
        this.catalogo = new ArrayList<>();
    }


    public String registrarExpedicion(String nombre, String destino, String dificultad,
                                      int duracionDias, double costoBase) {
        String dif = dificultad.toLowerCase();
        if (!dif.equals("bajo") && !dif.equals("medio") && !dif.equals("alto")) {
            return "ERROR: La dificultad debe ser 'bajo', 'medio' o 'alto'.";
        }

        // Nombre único
        if (buscarExpedicion(nombre) != null) {
            return "ERROR: Ya existe una expedición con el nombre '" + nombre + "'.";
        }

        catalogo.add(new Expedicion(nombre, destino, dificultad, duracionDias, costoBase));
        return "Expedición '" + nombre + "' registrada correctamente.";
    }


    public String inscribirParticipante(String nombreExpedicion, String nombreCompleto,
                                        String documento, int edad, double peso, double valorSeguro) {
        Expedicion exp = buscarExpedicion(nombreExpedicion);
        if (exp == null) {
            return "ERROR: No se encontró la expedición '" + nombreExpedicion + "'.";
        }

        Participante p = new Participante(nombreCompleto, documento, edad, peso, valorSeguro);
        return exp.inscribirParticipante(p);
    }


    public String eliminarParticipante(String nombreExpedicion, String documento) {
        Expedicion exp = buscarExpedicion(nombreExpedicion);
        if (exp == null) {
            return "ERROR: No se encontró la expedición '" + nombreExpedicion + "'.";
        }

        String resultado = exp.eliminarParticipante(documento);
        if (resultado == null) {
            return "ERROR: No se encontró ningún participante con el documento '" + documento + "' en esa expedición.";
        }
        return resultado;
    }


    public ArrayList<Expedicion> consultarPorDificultad(String dificultad) {
        ArrayList<Expedicion> resultado = new ArrayList<>();
        for (Expedicion exp : catalogo) {
            if (exp.getDificultad().equals(dificultad.toLowerCase())) {
                resultado.add(exp);
            }
        }
        return resultado;
    }


    public String calcularSeguros(String nombreExpedicion) {
        Expedicion exp = buscarExpedicion(nombreExpedicion);
        if (exp == null) {
            return "ERROR: No se encontró la expedición '" + nombreExpedicion + "'.";
        }
        double total = exp.calcularTotalSeguros();
        return "Total recaudado en seguros médicos para '" + nombreExpedicion + "': $" + total;
    }


    public int reporteExpedicionesLargas() {
        int contador = 0;
        for (Expedicion exp : catalogo) {
            if (exp.getDuracionDias() > 3) {
                contador++;
            }
        }
        return contador;
    }


    public ArrayList<Expedicion> getCatalogo() {
        return catalogo;
    }

    public Expedicion buscarExpedicion(String nombre) {
        for (Expedicion exp : catalogo) {
            if (exp.getNombre().equalsIgnoreCase(nombre)) {
                return exp;
            }
        }
        return null;
    }
}
