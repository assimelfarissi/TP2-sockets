
import java.io.*;
import java.net.*;
import java.util.*;

public class Ex1_ProverbeTCP {

    static List<String> proverbes = Arrays.asList(
        "La patience est une vertu.",
        "Petit à petit, l'oiseau fait son nid.",
        "Qui ne tente rien n'a rien.",
        "Après la pluie, le beau temps.",
        "Mieux vaut tard que jamais."
    );

    public static void main(String[] args) throws Exception {

        if(args.length == 0){
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Serveur TCP Proverbe démarré sur 5000");

            while(true){
                Socket client = server.accept();

                Thread t = new Thread(new Runnable(){
                    public void run(){
                        try{
                            PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                            Random r = new Random();
                            String p = proverbes.get(r.nextInt(proverbes.size()));
                            out.println(p);
                            client.close();
                        }catch(Exception e){}
                    }
                });

                t.start();
            }
        }
        else{
            Socket s = new Socket("localhost",5000);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            System.out.println("Proverbe reçu : " + in.readLine());
            s.close();
        }
    }
}
