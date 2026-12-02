import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {

    static Vector<Socket> clients = new Vector<>();

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(5000);

        System.out.println("Server Started");

        while (true) {

            Socket socket = server.accept();

            clients.add(socket);

            new Thread(() -> {

                try {

                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                    String name = in.readLine();

                    String msg;

                    while ((msg = in.readLine()) != null) {

                        for (Socket s : clients) {

                            if (s != socket) {

                                PrintWriter out = new PrintWriter(
                                    s.getOutputStream(), true);

                                out.println(name + ": " + msg);
                            }
                        }
                    }

                } catch (Exception e) {

                } finally {

                    clients.remove(socket);

                    try {
                        socket.close();
                    } catch (Exception e) {}
                }

            }).start();
        }
    }
}