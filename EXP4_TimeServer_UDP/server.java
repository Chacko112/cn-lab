import java.net.*;
import java.util.Date;

public class TimeServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket serverSocket = new DatagramSocket(9876);

        System.out.println("Concurrent UDP Time Server Started...");

        while (true) {

            byte[] receiveBuffer = new byte[1024];

            DatagramPacket requestPacket =
                new DatagramPacket(receiveBuffer, receiveBuffer.length);

            serverSocket.receive(requestPacket);

            new Thread(() -> {
                try {
                    InetAddress clientAddress = requestPacket.getAddress();
                    int clientPort = requestPacket.getPort();

                    String timeString = new Date().toString();

                    byte[] sendData = timeString.getBytes();

                    DatagramPacket responsePacket =
                        new DatagramPacket(
                            sendData,
                            sendData.length,
                            clientAddress,
                            clientPort
                        );

                    synchronized (serverSocket) {
                        serverSocket.send(responsePacket);
                    }

                    System.out.println("Time sent: " + timeString);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}