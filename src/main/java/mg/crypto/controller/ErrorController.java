package mg.crypto.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorController {
    @GetMapping("/error")
    public String error(HttpServletRequest request) throws Exception {
//        try{
//            Connection connection = new Connexion().getConnection();
//            Crypto[] cryptos = new Crypto().getAll(connection);
//            request.setAttribute("cryptos", cryptos);
//            connection.close();
//        }
//        catch (Exception e){
////            request.setAttribute("error", e.getLocalizedMessage());
//            e.printStackTrace();
//        }
        return "error";
    }
}
