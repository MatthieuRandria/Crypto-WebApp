package mg.crypto.controller.crypto;

import com.google.gson.Gson;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import jakarta.servlet.http.HttpServletRequest;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.crypto.EvolutionCrypto;
import mg.crypto.model.profil.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import java.sql.Connection;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/crypto")
public class CryptoController {
    @GetMapping("/liste")
    public String liste_crypto(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            User user=(User) request.getSession().getAttribute("user");
            if(user != null){
                Connection connection = new Connexion().getConnection();
                Crypto[] cryptos = new Crypto().getAll(connection);
                request.getSession().setAttribute("cryptos", cryptos);
                connection.close();
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
        }
        return "redirect:/crypto/cours";
    }

    @GetMapping("/cours")
    public String cours_crypto(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            User user = (User) request.getSession().getAttribute("user");
            if(user != null) {
                Connection connection = new Connexion().getConnection();
                EvolutionCrypto[] evolutionCryptos = EvolutionCrypto.getALl(connection);

                // Si c'est une requête AJAX, renvoyer uniquement les données
                String requestedWith = request.getHeader("X-Requested-With");
                if ("XMLHttpRequest".equals(requestedWith)) {
                    response.setContentType("application/json");
                    response.getWriter().write(new Gson().toJson(evolutionCryptos));
                    connection.close();
                    return null;
                }

                request.setAttribute("evolution_cryptos", evolutionCryptos);
                connection.close();
                return "frontoffice/crypto/liste_crypto";
            }
            return "profil/login";
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
            return "frontoffice/crypto/liste_crypto";
        }
    }
}
