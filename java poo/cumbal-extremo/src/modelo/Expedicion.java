package modelo;

import java.util.ArrayList;

public class Expedicion {

    private String nombre;
    private String destino;
    private String dificultad;   // bajo, medio, alto
    private int duracionDias;
    private double costoBase;
    private ArrayList<Participante> participantes;

    public Expedicion(String nombre, String destino, String dificultad, int duracionDias, double costoBase) {
        this.nombre       = nombre;
        this.destino      = destino;
        this.dificultad   = dificultad.toLowerCase();
        this.duracionDias = duracionDias;
        this.costoBase    = costoBase;
        this.participantes = new ArrayList<>();
    }

    public String inscribirParticipante(Participante p) {
        // RF3 – bloquear menores en expediciones de dificultad alta
        if (dificultad.equals("alto") && p.getEdad() < 18) {
            return "REGISTRO DENEGADO: Los menores de edad no pueden inscribirse en expediciones de dificultad ALTA.";
        }
        for (Participante existente : participantes) {
            if (existente.getDocumento().equals(p.getDocumento())) {
                return "REGISTRO DENEGADO: Ya existe un participante con el documento " + p.getDocumento() + " en esta expedición.";
            }
        }

        participantes.add(p);
        return "Participante '" + p.getNombreCompleto() + "' inscrito correctamente en '" + nombre + "'.";
    }


    public String eliminarParticipante(String documento) {
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getDocumento().equals(documento)) {
                String nombreEliminado = participantes.get(i).getNombreCompleto();
                participantes.remove(i);
                return "Participante '" + nombreEliminado + "' eliminado correctamente de '" + nombre + "'.";
            }
        }
        return null;
    }

    public double calcularTotalSeguros() {
        double total = 0;
        for (Participante p : participantes) {
            total += p.getValorSeguro();
        }
        return total;
    }


    public String getNombre()       { return nombre; }
    public String getDestino()      { return destino; }
    public String getDificultad()   { return dificultad; }
    public int getDuracionDias()    { return duracionDias; }
    public double getCostoBase()    { return costoBase; }
    public ArrayList<Participante> getParticipantes() { return participantes; }


}
