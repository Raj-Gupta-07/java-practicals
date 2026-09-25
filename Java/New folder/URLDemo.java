import java.net.*;

public class URLDemo {
    public static void main(String[] args) throws Exception {

        URL url = new URL(
            "http://www.google.com"
        );

        System.out.println("Protocol: " + url.getProtocol());
        System.out.println("Host: " + url.getHost());
        System.out.println("Port: " + url.getPort());
        System.out.println("File: " + url.getFile());
        System.out.println("Authority: " + url.getAuthority());
        System.out.println("Query: " + url.getQuery());
        System.out.println("URL: " + url.toString());
    }
}