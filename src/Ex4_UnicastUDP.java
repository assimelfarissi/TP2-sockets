
import java.net.*;
import java.util.*;

public class Ex4_UnicastUDP {

    public static void main(String[] args) throws Exception{

        if(args.length == 0){

            DatagramSocket socket = new DatagramSocket(7676);
            byte[] buffer = new byte[1024];

            System.out.println("Receiver UDP sur 7676");

            while(true){

                DatagramPacket packet =
                    new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                String msg =
                    new String(packet.getData(),0,packet.getLength());

                System.out.println("Message reçu : " + msg);
            }
        }
        else{

            DatagramSocket socket = new DatagramSocket();

            Scanner sc = new Scanner(System.in);
            System.out.print("Message : ");
            String msg = sc.nextLine();

            byte[] data = msg.getBytes();

            DatagramPacket packet = new DatagramPacket(
                data,
                data.length,
                InetAddress.getByName("localhost"),
                7676
            );

            socket.send(packet);
            socket.close();
        }
    }
}
