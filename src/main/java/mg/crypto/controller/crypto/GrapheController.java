package mg.crypto.controller.crypto;

import com.google.gson.Gson;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.crypto.Graphe;
import mg.crypto.model.profil.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.sql.Connection;

@Controller
@RequestMapping("/graphe")
public class GrapheController {
    @GetMapping("/{id_crypto}")
    public String cours_id_crypto(HttpServletRequest request, HttpServletResponse response, @PathVariable String id_crypto) throws Exception {
        try {
            User user = (User) request.getSession().getAttribute("user");
            if(user != null) {
                if(request.getParameter("achat") != null){
                    request.setAttribute("achat", request.getParameter("achat"));
                }
                if(request.getParameter("vente") != null){
                    request.setAttribute("vente", request.getParameter("vente"));
                }
                if(request.getParameter("error_transaction") != null){
                    request.setAttribute("error_transaction", request.getParameter("error_transaction"));
                }
                Connection connection = new Connexion().getConnection();
                Graphe[] graphe = new Graphe(id_crypto).getByIdCrypto(connection);

                // Si c'est une requête AJAX, renvoyer uniquement les données
                String requestedWith = request.getHeader("X-Requested-With");
                if ("XMLHttpRequest".equals(requestedWith)) {
                    response.setContentType("application/json");
                    response.getWriter().write(new Gson().toJson(graphe));
                    connection.close();
                    return null;
                }
                request.setAttribute("evolution_cryptos", graphe);
                connection.close();
                return "frontoffice/crypto/graphe";
            }
            return "profil/login";
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
            return "frontoffice/crypto/graphe";
        }
    }
}
