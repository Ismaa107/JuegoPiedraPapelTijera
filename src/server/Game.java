package server;

import java.util.Random;

public class Game {

	// Posibles jugadas del servidor.
	private static final String [] OPCIONES = {"PIEDRA", "PAPEL", "TIJERA"};
	
	// Genera una jugada aleatoria para el servidor y devuelve la opción correspondiente entre 0 y 2.
	public String generarJugada () {
		
		Random rng = new Random ();
		int posicion = rng.nextInt (3);
		
		return OPCIONES [posicion];
		
	}
	
	// Compara ambas jugadas y devuelve el resultado que puede ser empate, gana jugador o pierde jugador.
	public String comprobarResultado (String jugadaServidor, String jugadaCliente) {
		
		String resultado = "";
	
		if (jugadaServidor.equalsIgnoreCase (jugadaCliente)) {
			
			resultado = "EMPATE";
			
		} else if (jugadaServidor.equalsIgnoreCase ("PIEDRA") && jugadaCliente.equalsIgnoreCase ("PAPEL") ||
					jugadaServidor.equalsIgnoreCase ("PAPEL") && jugadaCliente.equalsIgnoreCase ("TIJERA") ||
					jugadaServidor.equalsIgnoreCase ("TIJERA") && jugadaCliente.equalsIgnoreCase ("PIEDRA")) {
			
			resultado = "JUGADOR GANA";
			
		} else {
			
			resultado = "JUGADOR PIERDE";
			
		}
		
		return resultado;
	
	}

}