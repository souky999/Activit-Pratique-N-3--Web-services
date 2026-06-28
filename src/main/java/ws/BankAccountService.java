package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;
@WebService (serviceName = "BankWs")
public class BankAccountService {

    @WebMethod(operationName = "ConversionEuroToDh")
    public double convertToDh(@WebParam(name = "montant") double amount) {
        return amount * 11;
    }
    @WebMethod
    public Account getAccount(int code) {
        return new Account(code, 40000, new Date());
    }
    @WebMethod
    public List<Account> listAccounts() {
        return List.of(
                new Account(1, 44003, new Date()),
                new Account(2, 17597, new Date()),
                new Account(3, 70048, new Date())
        );
    }
}