package mg.crypto.controller.commission;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.commission.AnalyseCommission;
import mg.crypto.model.commission.Commission;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.fonds.Fonds;
import mg.crypto.model.profil.Admin;
import mg.crypto.model.profil.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.Connection;

@Controller
@RequestMapping("/commission")
public class CommissionController {
    @GetMapping("/analyse_commission")
    public String analyse_commission(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            Admin admin=(Admin) request.getSession().getAttribute("admin");
            if(admin != null){
                Connection connection = new Connexion().getConnection();
                Crypto[] cryptos=new Crypto().getAll(connection);
                request.setAttribute("cryptos", cryptos);
//                % commission
                Commission commission_achat=new Commission().getCommissionAchat(connection);
                Commission commission_vente=new Commission().getCommissionVente(connection);
                request.setAttribute("commission_achat", commission_achat);
                request.setAttribute("commission_vente", commission_vente);

//                analyse
                String type_analyse=request.getParameter("type_analyse");
                if(type_analyse == null || type_analyse == ""){
                    type_analyse="moyenne";
                    request.setAttribute("nom_colonne", "moyenne");
                }
                if(type_analyse != null && type_analyse != ""){
                    request.setAttribute("nom_colonne", type_analyse);
                }
                String id_crypto=request.getParameter("id_crypto");
                String daty_min=request.getParameter("daty_min");
                String daty_max=request.getParameter("daty_max");

                AnalyseCommission analyse_commission=new AnalyseCommission(id_crypto, type_analyse, daty_min, daty_max);
                AnalyseCommission[] analyse_achat=analyse_commission.getAnalyseCommission(connection, "achat");
                request.setAttribute("analyse_achat", analyse_achat);
                AnalyseCommission[] analyse_vente=analyse_commission.getAnalyseCommission(connection, "vente");
                request.setAttribute("analyse_vente", analyse_vente);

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
        return "backoffice/commission/analyse_commission";
    }

    @GetMapping("/vers_forme")
    public String redirection(HttpServletRequest request, HttpServletResponse response) throws Exception {
        return "backoffice/commission/forme_commission";
    }

    @PostMapping("/update")
    public String login(HttpServletRequest request, @RequestParam("type_transaction") String type_transaction, @RequestParam("valeur") String valeur) throws Exception {
        try{
            Connection connection = new Connexion().getConnection();
            Admin admin=(Admin) request.getSession().getAttribute("admin");
            if(admin != null){
                Commission commission=new Commission(type_transaction, valeur);
                commission.insert(connection);
                request.setAttribute("commission", "Nouvelle commission pour "+type_transaction+" insere");
            }
            else{
                return "profil/login";
            }
            connection.close();
        }
        catch (Exception e){
            request.setAttribute("error", e.getLocalizedMessage());
            e.printStackTrace();
        }
        return "backoffice/commission/forme_commission";
    }
}
