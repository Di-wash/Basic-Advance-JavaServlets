package netwokProgramming;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetAddressExample {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress address = InetAddress.getByName("www.tu.edu.np");
        System.out.println(address);
    }
}
