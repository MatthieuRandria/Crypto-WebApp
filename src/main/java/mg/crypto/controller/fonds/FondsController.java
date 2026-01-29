package mg.crypto.controller.fonds;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.fonds.DetailsFonds;
import mg.crypto.model.fonds.Fonds;
import mg.crypto.model.profil.Admin;
import mg.crypto.model.profil.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.Connection;

@Controller
@RequestMapping("/fonds")
public class FondsController {
    @PostMapping("/demander/{type}")
    public String demander(HttpServletRequest request, @RequestParam("montant") String montant, @PathVariable String type) throws Exception {
        try{
            Connection connection = new Connexion().getConnection();
            User user=(User) request.getSession().getAttribute("user");
            if(user != null) {
                Fonds fonds = new Fonds(user.getId_user(), type, montant);
                fonds.setStatus("non");
                fonds.insertDemande(connection);
                connection.close();
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            e.printStackTrace();
            return "redirect:/fonds?error="+e.getLocalizedMessage();
        }
        return "redirect:/fonds?demande=Demande envoye";
    }

    @GetMapping("/liste_demandes")
    public String liste_demandes(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            Admin admin=(Admin) request.getSession().getAttribute("admin");
            if(admin != null){
                Connection connection = new Connexion().getConnection();
                Fonds[] demandes = new Fonds().getDemandes(connection);
                request.setAttribute("demandes", demandes);
                connection.close();
                return "backoffice/demandes/liste_demandes";
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
            return "backoffice/demandes/liste_demandes";
        }
    }

    @GetMapping("/valider_demande/{id_fonds}")
    public String valider_demande(HttpServletRequest request, HttpServletResponse response, @PathVariable String id_fonds) throws Exception {
        try{
            Admin admin=(Admin) request.getSession().getAttribute("admin");
            if(admin != null){
                Connection connection = new Connexion().getConnection();
                Fonds fonds=new Fonds(id_fonds);
                fonds.validerDemande(connection);
                connection.close();
                return "redirect:/fonds/liste_demandes";
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
            return "backoffice/demandes/liste_demandes";
        }
    }

    @GetMapping
    public String getFonds(HttpServletRequest request) throws Exception {
        try{
            Connection connection = new Connexion().getConnection();
            User user=(User) request.getSession().getAttribute("user");
            if(user != null) {
                if(request.getParameter("demande") != null) {
                    request.setAttribute("demande", request.getParameter("demande"));
                }
                if(request.getParameter("error") != null) {
                    request.setAttribute("error", request.getParameter("error"));
                }
                DetailsFonds detailsFonds=new DetailsFonds(user.getId_user());
                detailsFonds=detailsFonds.getFonds(connection);
                if(detailsFonds == null){
                    detailsFonds=new DetailsFonds();
                    detailsFonds.setMontant_total(0);
                }
                request.setAttribute("details_fonds", detailsFonds);
                connection.close();
            }
            else{
                return "profil/login";
            }
        }
        catch (Exception e){
            request.setAttribute("error", e.getLocalizedMessage());
            e.printStackTrace();
        }
        return "frontoffice/demandes/demande";
    }
}
