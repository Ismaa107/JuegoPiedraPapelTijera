package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
	
	private static final int PORT = 2500;
	
	public static void main (String [] args) {
		
		// ServerSocket abre el puerto y queda a la espera de conexiones.
		try (ServerSocket server = new ServerSocket (PORT)) {
			
			System.out.println ("Servidor iniciado...");
		
			// Bucle infinito, cada vez que entra un cliente, se crea un socket y un hilo que comienza a ejecutarse.
			while (true) {
				
				Socket sc = server.accept ();
				
				System.out.println ("Cliente conectado desde: " + sc.getInetAddress ());
				
				ClientHandler handler = new ClientHandler (sc);
				handler.start ();
			
			}
		
		} catch (IOException e) {
			
			System.out.println (e.getMessage ());
			
		}
		
	}
	
}