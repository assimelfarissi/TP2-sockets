
import java.net.*;
import java.util.*;

public class Ex5_ProverbeUDPUnicast {

    static List<String> proverbes = Arrays.asList(
        "La patience est une vertu.",
        "Qui ne tente rien n'a rien.",
        "Après la pluie, le beau temps.",
        "Petit à petit, l'oiseau fait son nid."
    );

    public static void main(String[] args) throws Exception{

        if(args.length == 0){

            DatagramSocket socket = new DatagramSocket(7677);
            byte[] buffer = new byte[1024];

            System.out.println("Receiver UDP Proverbe 7677");

            while(true){

                DatagramPacket packet =
                    new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                String msg =
                    new String(packet.getData(),0,packet.getLength());

                System.out.println("Proverbe : " + msg);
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
                InetAddress.getByName("localhost"),
                7677
            );

            socket.send(packet);
            socket.close();
        }
    }
}
