package mg.crypto.controller.portefeuille;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.portefeuille.DetailsPortefeuille;
import mg.crypto.model.profil.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.sql.Connection;

@Controller
@RequestMapping("/portefeuille")
public class PortefeuilleController {
    @GetMapping("/details")
    public String details_portefeuille(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            User user=(User) request.getSession().getAttribute("user");
            if(user != null){
                Connection connection = new Connexion().getConnection();
                DetailsPortefeuille[] details_portefeuille = new DetailsPortefeuille(user.getId_user()).getPortefeuille(connection);
                request.setAttribute("details_portefeuille", details_portefeuille);
                connection.close();
                return "frontoffice/portefeuille/details_portefeuille";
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
