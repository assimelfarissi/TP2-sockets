
import java.net.*;
import java.util.*;

public class Ex7_ChatMulticastUDP {

    public static void main(String[] args) throws Exception{

        String group = "224.0.0.1";
        int port = 8686;

        MulticastSocket socket = new MulticastSocket(port);
        InetAddress addr = InetAddress.getByName(group);
        socket.joinGroup(addr);

        Scanner sc = new Scanner(System.in);

        System.out.print("Pseudo : ");
        String pseudo = sc.nextLine();

        Thread reception = new Thread(new Runnable(){
            public void run(){
                try{
                    byte[] buffer = new byte[1024];

                    while(true){

                        DatagramPacket packet =
                            new DatagramPacket(buffer, buffer.length);

                        socket.receive(packet);

                        String msg =
                            new String(packet.getData(),0,packet.getLength());

                        System.out.println(msg);
                    }
                }catch(Exception e){}
            }
        });

        reception.start();

        while(true){

            String texte = sc.nextLine();
            String msg = pseudo + " : " + texte;

            byte[] data = msg.getBytes();

            DatagramPacket packet = new DatagramPacket(
                data,
                data.length,
                addr,
                port
            );

            socket.send(packet);
        }
    }
}
