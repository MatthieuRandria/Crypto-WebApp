package mg.crypto.controller.identite;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.profil.User;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/identite")
public class IdentiteController {

    @GetMapping("/inscription")
    public String inscription(HttpServletRequest request, HttpServletResponse response) throws Exception {
        return "profil/inscription";
    }

    @PostMapping("/demander_pin")
    public String demander_pin(HttpServletRequest request, HttpServletResponse response,
                               @RequestParam("nom") String nom,
                               @RequestParam("email") String email,
                               @RequestParam("mdp") String mdp
                               ) throws Exception {
        try{
            RestTemplate restTemplate=new RestTemplate();
            String url = "http://nginx:8000/api/signup"; // Remplace par l'URL de ton API Symfony

            if(email=="" || email==null){
                throw new Exception("email vide");
            }
            if(mdp=="" || mdp==null){
                throw new Exception("mot de passe vide");
            }

            // Création de l'objet JSON à envoyer
            Map<String, Object> jsonData = new HashMap<>();
            jsonData.put("name", nom);
            jsonData.put("mail", email);
            jsonData.put("password", mdp);

            // Configuration des headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Création de la requête
            HttpEntity<Map<String, Object>> req = new HttpEntity<>(jsonData, headers);

            // Envoi de la requête POST
            String res = restTemplate.postForObject(url, req, String.class);
            System.out.println("response: "+res);
            request.getSession().setAttribute("pin", extractPinFromResponse(res));
            request.getSession().setAttribute("nom", nom);
            request.getSession().setAttribute("mail", email);
            request.getSession().setAttribute("password", mdp);
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", e.getLocalizedMessage());
            return "profil/inscription";
        }
        return "profil/pin";
    }

    @PostMapping("/verif_pin")
    public String verifier_pin(HttpServletRequest request, HttpServletResponse response,
                               @RequestParam("pin") String pin
    ) throws Exception {
        try{
            if(pin.equals((String)request.getSession().getAttribute("pin"))){
                RestTemplate restTemplate=new RestTemplate();
                String url = "http://nginx:8000/api/confirm_sign"; // Remplace par l'URL de ton API Symfony

                // Création de l'objet JSON à envoyer
                Map<String, Object> jsonData = new HashMap<>();
                jsonData.put("name", (String)request.getSession().getAttribute("nom"));
                jsonData.put("mail", (String)request.getSession().getAttribute("mail"));
                jsonData.put("password", (String)request.getSession().getAttribute("password"));

                // Configuration des headers
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);

                // Création de la requête
                HttpEntity<Map<String, Object>> req = new HttpEntity<>(jsonData, headers);

                // Envoi de la requête POST
                String res = restTemplate.postForObject(url, req, String.class);
                System.out.println("response: "+res);
                User user=new User();
                user.setNom((String) request.getSession().getAttribute("nom"));
                user.setEmail((String) request.getSession().getAttribute("mail"));
                user.setMdp((String) request.getSession().getAttribute("password"));
                Connection connection = new Connexion().getConnection();
                user.inscription(connection);
                request.setAttribute("success", "Inscription de "+(String) request.getSession().getAttribute("nom")+" valide");
                connection.close();
            }
            else{
                throw new Exception("pin incorrect");
            }
        }
        catch (Exception e){
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
            return "profil/pin";
        }
        return "profil/login";
    }

    private String extractPinFromResponse(String response) {

        String pin = null;
        if (response.contains("\"pin\":\"")) {
            pin = response.split("\"pin\":\"")[1].split("\"")[0];
        }
        return pin;
    }
}
