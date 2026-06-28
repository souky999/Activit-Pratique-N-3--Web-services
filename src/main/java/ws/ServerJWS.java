package ws;
import jakarta.xml.ws.Endpoint;

public class ServerJWS {
    public static void main (String[] args){
        String url="http://localhost:8686/BankWS:";
        Endpoint.publish(url, new BankAccountService());
        System.out.print("Web Service "+url);
    }
}
