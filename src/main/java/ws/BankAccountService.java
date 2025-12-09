package ws;


import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

@WebService(serviceName = "BankWS")
public class BankAccountService {
   @WebMethod(operationName = "ConsersionEuroToDh")
   public double converToDH(@WebParam(name = "montant") double amount){
        return amount*11;
    }
@WebMethod
    public Account getAccount(@WebParam(name="code") int code){

       return new Account(code,12.500,new Date());
    }
    @WebMethod
    public List<Account> listAccounts(){
       return List.of(getAccount(1),getAccount(2),getAccount(3));

    }
}
