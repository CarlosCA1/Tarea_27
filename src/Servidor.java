import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) {
        final int puerto = 6666;

        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor ECO escuchando en el puerto " + puerto + "...");

            Socket socket = servidor.accept();
            System.out.println("Cliente conectado desde " + socket.getInetAddress());

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                System.out.println("Cliente: " + mensaje);

                if (mensaje.equals("adios")) {
                    System.out.println("El cliente ha cerrado la conexión.");
                    break;
                }

                salida.println("ECO: " + mensaje);
            }

            socket.close();
            System.out.println("Servidor cerrado.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
