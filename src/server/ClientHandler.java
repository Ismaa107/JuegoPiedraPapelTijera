package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {

	private Socket sc;
	
	public ClientHandler (Socket sc) {
		
		this.sc = sc;
		
	}
	
	// Se ejecuta tras llamar a .start (), contiene el código de la ejecución del juego.
	@Override
	public void run () {
		
		System.out.println ("Atendiendo cliente en hilo: " + Thread.currentThread ().getName ());
		
		// Canales de comunicación que se cierran con try-with-resources, entrada recibe mensajes del cliente y salida envía al cliente.
		try (BufferedReader entrada = new BufferedReader (new InputStreamReader (sc.getInputStream ()));
			 PrintWriter salida = new PrintWriter (sc.getOutputStream (), true)) {
			
			String jugadaCliente;
			boolean exit = false;
			
			// Mientras exit sea false el juego estará activo.
			while (!exit) {
			
				// Recibe la jugada del jugador.
				jugadaCliente = entrada.readLine ();
				
				// Comprueba si el jugador ha introducido "salir".
				if (jugadaCliente.equalsIgnoreCase ("SALIR")) {
					
					exit = true;
					
				} else {
				
					// El servidor genera su jugada y compara ambas para obtener el resultado.
					Game game = new Game ();
					String jugadaServidor = game.generarJugada ();
					String resultado = game.comprobarResultado (jugadaServidor, jugadaCliente);
					
					// Se construye la respuesta con formato Jugada;Resultado y se envía al cliente.
					String respuesta = jugadaServidor + ";" + resultado;
					salida.println (respuesta);
					
					// El juego finaliza cuando deja de haber empate.
					if (!resultado.equalsIgnoreCase ("EMPATE")) {
						
						exit = true;
						
					}
				
				}
			
			}
			
			System.out.println ("Cliente desconectado");
			
		} catch (IOException e) {
			
			System.out.println (e.getMessage ());
			
		}
		
	}
	
}