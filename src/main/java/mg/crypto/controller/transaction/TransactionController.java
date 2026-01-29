package mg.crypto.controller.transaction;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.crypto.EvolutionCrypto;
import mg.crypto.model.fonds.Fonds;
import mg.crypto.model.portefeuille.DetailsPortefeuille;
import mg.crypto.model.profil.User;
import mg.crypto.model.transaction.DetailsTransaction;
import mg.crypto.model.transaction.TotalTransaction;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.Connection;

@Controller
@RequestMapping("/transaction")
public class TransactionController {
    @PostMapping("/{type}")
    public String transaction(HttpServletRequest request,
                           @RequestParam("id_crypto") String id_crypto,
                              @RequestParam("nom_crypto") String nom_crypto,
                              @RequestParam("acronyme") String acronyme,
                           @RequestParam("prix") String prix,
                           @RequestParam("quantite") String quantite,
                           @PathVariable String type) throws Exception {
        try{
            Connection connection = new Connexion().getConnection();
            User user=(User) request.getSession().getAttribute("user");
            if(user != null) {
                EvolutionCrypto evolutionCrypto=new EvolutionCrypto(id_crypto, prix);
                evolutionCrypto.setNom_crypto(nom_crypto);
                evolutionCrypto.setAcronyme(acronyme);
                if(type.equals("achat")){
                    user.acheter(connection, evolutionCrypto, quantite);
                    return "redirect:/graphe/"+id_crypto+"?achat=Achat effectue";
                }
                if(type.equals("vente")){
                    user.vendre(connection, evolutionCrypto, quantite);
                    return "redirect:/graphe/"+id_crypto+"?vente=Vente effectue";
                }
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            e.printStackTrace();
            return "redirect:/graphe/"+id_crypto+"?error_transaction="+e.getLocalizedMessage();
        }
        return "redirect:/graphe/"+id_crypto;
    }

    @GetMapping("/liste")
    public String liste_transactions(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            User user=(User) request.getSession().getAttribute("user");
            if(user != null){
                Connection connection = new Connexion().getConnection();
                Crypto[] cryptos=new Crypto().getAll(connection);
                request.setAttribute("cryptos", cryptos);
//                criteres
                String id_crypto=request.getParameter("id_crypto");
                String daty_min=request.getParameter("daty_min");
                String daty_max=request.getParameter("daty_max");
                String type=request.getParameter("type");
                String id_user=request.getParameter("id_user");
                String historique=request.getParameter("historique");

                if((id_user != "" || id_user != null) && (historique !=null && historique.equals("user"))){
                    DetailsTransaction details=new DetailsTransaction(id_crypto, id_user, daty_min, daty_max, type);
                    DetailsTransaction[] details_transaction=details.getListeTransactions(connection);
                    request.setAttribute("id_user", id_user);
                    request.setAttribute("details_transaction", details_transaction);
                    connection.close();
                    return "frontoffice/transaction/historique_user";
                }
                else{
                    DetailsTransaction details=new DetailsTransaction(id_crypto, "", daty_min, daty_max, type);
                    DetailsTransaction[] details_transaction=details.getListeTransactions(connection);
                    request.setAttribute("details_transaction", details_transaction);
                    connection.close();
                    return "frontoffice/transaction/liste_transaction";
                }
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

    @GetMapping("/total")
    public String total_transaction(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            User user=(User) request.getSession().getAttribute("user");
            if(user != null){
                Connection connection = new Connexion().getConnection();
                String daty_max=request.getParameter("daty_max");
                TotalTransaction total=new TotalTransaction(daty_max);
                TotalTransaction[] total_transactions=total.getTotalTransactions(connection);
                request.setAttribute("total_transactions", total_transactions);
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
        }
        return "frontoffice/transaction/total_transaction";
    }
}
