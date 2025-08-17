package netwokProgramming;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
    public static void main(String[] args) throws IOException {
        try{
            ServerSocket ss = new ServerSocket(6666);
            Socket s = ss.accept();
            DataInputStream dis = new DataInputStream(s.getInputStream());
            String str = (String)dis.readUTF();
            System.out.println("Message: " + str);

            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            dout.writeUTF("Hii Client From Server....");
            dout.flush();
            dout.close();
            s.close();
            ss.close();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
