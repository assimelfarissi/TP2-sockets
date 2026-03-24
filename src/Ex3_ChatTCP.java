
import java.io.*;
import java.net.*;
import java.util.*;

public class Ex3_ChatTCP {

    static Set<PrintWriter> clients = new HashSet<>();

    public static void main(String[] args) throws Exception {

        if(args.length == 0){

            ServerSocket server = new ServerSocket(6000);
            System.out.println("Serveur chat TCP sur 6000");

            while(true){

                Socket socket = server.accept();

                Thread t = new Thread(new Runnable(){

                    public void run(){

                        try{

                            BufferedReader in = new BufferedReader(
                                new InputStreamReader(socket.getInputStream())
                            );

                            PrintWriter out = new PrintWriter(
                                socket.getOutputStream(), true
                            );

                            clients.add(out);

                            String msg;

                            while((msg = in.readLine()) != null){

                                for(PrintWriter p : clients){
                                    p.println(msg);
                                }
                            }

                            clients.remove(out);
                            socket.close();

                        }catch(Exception e){}

                    }

                });

                t.start();
            }
        }
        else{

            Socket s = new Socket("localhost",6000);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream())
            );

            PrintWriter out = new PrintWriter(
                s.getOutputStream(), true
            );

            BufferedReader clavier = new BufferedReader(
                new InputStreamReader(System.in)
            );

            Thread reception = new Thread(new Runnable(){
                public void run(){
                    try{
                        String m;
                        while((m = in.readLine()) != null){
                            System.out.println(m);
                        }
                    }catch(Exception e){}
                }
            });

            reception.start();

            String texte;
            while((texte = clavier.readLine()) != null){
                out.println(texte);
            }
        }
    }
}
