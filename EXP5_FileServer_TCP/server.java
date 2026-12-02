
import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(6000);

        long serverPid = ProcessHandle.current().pid();

        System.out.println("Server Started. PID: " + serverPid);

        while (true) {
            Socket socket = serverSocket.accept();

            Thread t = new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                    PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                    String fileName = in.readLine();

                    out.println("PID:" + serverPid);

                    File file = new File(fileName);

                    if (file.exists() && !file.isDirectory()) {
                        out.println("FOUND");

                        BufferedReader fr = new BufferedReader(
                            new FileReader(file));

                        String line;

                        while ((line = fr.readLine()) != null) {
                            out.println(line);
                        }

                        fr.close();
                    } else {
                        out.println("NOTFOUND");
                        out.println("Requested file " + fileName + " does not exist.");
                    }

                    out.println("<<END>>");

                    socket.close();

                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            t.start();
        }
    }
}
