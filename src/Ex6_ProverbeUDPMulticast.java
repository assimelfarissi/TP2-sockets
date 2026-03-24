
import java.net.*;
import java.util.*;

public class Ex6_ProverbeUDPMulticast {

    static List<String> proverbes = Arrays.asList(
        "La patience est une vertu.",
        "Qui ne tente rien n'a rien.",
        "Après la pluie, le beau temps."
    );

    public static void main(String[] args) throws Exception{

        String group = "224.0.0.1";
        int port = 8686;

        if(args.length == 0){

            MulticastSocket socket = new MulticastSocket(port);
            InetAddress addr = InetAddress.getByName(group);
            socket.joinGroup(addr);

            byte[] buffer = new byte[1024];

            System.out.println("Multicast Receiver");

            while(true){

                DatagramPacket packet =
                    new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                String msg =
                    new String(packet.getData(),0,packet.getLength());

                System.out.println("Message : " + msg);
            }
        }
        else{

            DatagramSocket socket = new DatagramSocket();

            Random r = new Random();
            String p = proverbes.get(r.nextInt(proverbes.size()));

            byte[] data = p.getBytes();

            DatagramPacket packet = new DatagramPacket(
                data,
                data.length,
                InetAddress.getByName(group),
                port
            );

            socket.send(packet);
            socket.close();
        }
    }
}
