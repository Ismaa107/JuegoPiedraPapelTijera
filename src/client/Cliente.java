package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
	
	// Dirección y puerto del servidor.
	private static final String HOST = "localhost";
	private static final int PORT = 2500;
	
	public static void main (String [] args) {
	
		Scanner sn = new Scanner (System.in);
		
		// Conexión con el servidor + canales de comunicación que se cierran con try-with-resources, entrada recibe mensajes y salida los envía al servidor.
		try (Socket sc = new Socket (HOST, PORT);
			 BufferedReader entrada = new BufferedReader (new InputStreamReader (sc.getInputStream ()));
			 PrintWriter salida = new PrintWriter (sc.getOutputStream (), true)) {
			
			boolean exit = false;
			
			// Mientras exit sea false el juego estará activo.
			while (!exit) {
				
				System.out.println ("Introduce PIEDRA, PAPEL o TIJERA.");
				
				// Solicita jugada al jugador y la envía al servidor.
				String jugadaCliente = sn.nextLine ().trim ();
				salida.println (jugadaCliente);
				
				// Recibe respuesta del servidor, separa los datos con formato Jugada;Resultado y la muestra al jugador.
				String respuesta = entrada.readLine ();
				String [] datos = respuesta.split (";");
				String jugadaServidor = datos [0];
				String resultado = datos [1];
				
				System.out.println ("Servidor: " + jugadaServidor + "\n" +
									"Resultado: " + resultado);
				
				// En caso de existir empate, se pregunta al jugador para continuar.
				if (resultado.equalsIgnoreCase ("EMPATE")) {
					
					System.out.println ("¿Quieres continuar? (S/N)");
					String continuar = sn.nextLine ();
					
					if (continuar.equalsIgnoreCase ("N")) {
						
						salida.println ("SALIR");
						exit = true;
						
					}
					
				} else {
					
					exit = true;
					
				}
				
			}
			
		} catch (IOException e) {
			
			System.out.println (e.getMessage ());
			
		}
		
	}
	
}