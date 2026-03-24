
import java.io.*;
import java.net.*;
import java.nio.file.*;

public class Ex2_ServeurWebTCP {

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(8000);
        System.out.println("Serveur web sur http://localhost:8000");

        while(true){

            Socket client = server.accept();

            Thread t = new Thread(new Runnable(){
                public void run(){
                    try{

                        BufferedReader in = new BufferedReader(
                            new InputStreamReader(client.getInputStream())
                        );

                        OutputStream out = client.getOutputStream();

                        String line;
                        while((line = in.readLine()) != null){
                            if(line.isEmpty()) break;
                        }

                        String html = Files.readString(Paths.get("resources/page.html"));

                        String response =
                            "HTTP/1.0 200 OK\r\n" +
                            "Content-Type: text/html\r\n\r\n" +
                            html;

                        out.write(response.getBytes());
                        out.flush();

                        client.close();

                    }catch(Exception e){}
                }
            });

            t.start();
        }
    }
}
