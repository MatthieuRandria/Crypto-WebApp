package mg.crypto.controller.crypto;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.crypto.Analyse;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.profil.User;
import mg.crypto.model.transaction.DetailsTransaction;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.sql.Connection;

@Controller
@RequestMapping("/analyse")
public class AnalyseController {
    @GetMapping("/crypto")
    public String analyse_crypto(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            User user=(User) request.getSession().getAttribute("user");
            if(user != null){
                Connection connection = new Connexion().getConnection();
                Crypto[] cryptos=new Crypto().getAll(connection);
                request.setAttribute("cryptos", cryptos);
//                criteres
                String[] id_cryptos=request.getParameterValues("id_cryptos");
                String type_analyse=request.getParameter("type_analyse");
                if(type_analyse == null || type_analyse == ""){
                    type_analyse="moyenne";
                    request.setAttribute("nom_colonne", "moyenne");
                }
                if(type_analyse != null && type_analyse != ""){
                    request.setAttribute("nom_colonne", type_analyse);
                }
                String daty_min=request.getParameter("daty_min");
                String daty_max=request.getParameter("daty_max");

                Analyse analyse=new Analyse(id_cryptos, type_analyse, daty_min, daty_max);
                Analyse[] analyse_crypto=analyse.getAnalyse(connection);
                request.setAttribute("analyse_crypto", analyse_crypto);
                connection.close();
                return "frontoffice/analyse/analyse_crypto";
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
            return "frontoffice/crypto/liste_crypto";
        }
    }
}