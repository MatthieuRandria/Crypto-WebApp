package mg.crypto.controller.profil;

import jakarta.servlet.http.HttpServletResponse;
import mg.crypto.model.connection.Connexion;
import jakarta.servlet.http.HttpServletRequest;
import mg.crypto.model.profil.Admin;
import mg.crypto.model.profil.User;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@Controller
@RequestMapping("/profil")
public class ProfilController {
    @PostMapping("/{type}")
    public String login(HttpServletRequest request, @RequestParam("email") String email, @RequestParam("mdp") String mdp, @PathVariable String type) throws Exception {
        try{
            Connection connection = new Connexion().getConnection();
            if(type.equals("user")){
                ResponseEntity<String> login=login_symfony(email, mdp);
                if(login.getStatusCodeValue()==202){
                    throw new Exception("Mot de passe incorrect");
                }
                if(login.getStatusCodeValue()==203){
                    throw new Exception("User inexistant");
                }
                if(login.getStatusCodeValue()==201){
                    String reinitialisation = send_reinitialisation(email);
                    request.getSession().setAttribute("pin", extractPinFromResponse(reinitialisation));
                    request.getSession().setAttribute("type", "reinitialisation");
                    request.getSession().setAttribute("email", email);
                    return "profil/pin";
                }
                if(login.getStatusCodeValue()==200){
                    User user = new User(email, mdp).loginUser(connection);
                    if(user != null){
                        request.getSession().setAttribute("user", user);
                        return "redirect:/crypto/liste";
                    }
                    else{
                        throw new Exception("User invalide");
                    }
                }
            }
            if(type.equals("admin")){
                Admin admin = new Admin(email, mdp).loginAdmin(connection);
                if(admin != null){
                    request.getSession().setAttribute("admin", admin);
                    return "redirect:/fonds/liste_demandes";
                }
                else{
                    throw new Exception("Admin invalide");
                }
            }
            connection.close();
        }
        catch (Exception e){
            request.setAttribute("error", e.getLocalizedMessage());
            e.printStackTrace();
        }
        return "profil/login";
    }

    @PostMapping("/reinitialiser")
    public String reinitialiser(HttpServletRequest request, HttpServletResponse response,
                              @RequestParam("pin") String pin) throws Exception {
        try{
            if(pin.equals((String) request.getSession().getAttribute("pin"))){
                RestTemplate restTemplate=new RestTemplate();
                String url = "http://nginx:8000/api/reinitialise"; // Remplace par l'URL de ton API Symfony

                // Création de l'objet JSON à envoyer
                Map<String, Object> jsonData = new HashMap<>();
                jsonData.put("mail", (String) request.getSession().getAttribute("email"));

                // Configuration des headers
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);

                // Création de la requête
                HttpEntity<Map<String, Object>> req = new HttpEntity<>(jsonData, headers);

                // Envoi de la requête POST
                ResponseEntity<String> res = restTemplate.exchange(url, HttpMethod.POST, req, String.class);
                request.setAttribute("success", "Reinitialisation du max attempt reussi pour "+(String) request.getSession().getAttribute("email"));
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

    public String send_reinitialisation(String email) throws Exception {
        try{
            RestTemplate restTemplate=new RestTemplate();
            String url = "http://nginx:8000/api/send_reinitialisation"; // Remplace par l'URL de ton API Symfony

            if(email=="" || email==null){
                throw new Exception("email vide");
            }
            // Création de l'objet JSON à envoyer
            Map<String, Object> jsonData = new HashMap<>();
            jsonData.put("mail", email);

            // Configuration des headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Création de la requête
            HttpEntity<Map<String, Object>> req = new HttpEntity<>(jsonData, headers);

            // Envoi de la requête POST
            String res = restTemplate.postForObject(url, req, String.class);
            System.out.println(res);
            return res;
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public ResponseEntity<String> login_symfony(String email, String mdp) throws Exception {
        try{
            RestTemplate restTemplate=new RestTemplate();
            String url = "http://nginx:8000/api/check_password"; // Remplace par l'URL de ton API Symfony

            if(email=="" || email==null){
                throw new Exception("email vide");
            }
            if(mdp=="" || mdp==null){
                throw new Exception("mot de passe vide");
            }

            // Création de l'objet JSON à envoyer
            Map<String, Object> jsonData = new HashMap<>();
            jsonData.put("mail", email);
            jsonData.put("password", mdp);

            // Configuration des headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Création de la requête
            HttpEntity<Map<String, Object>> req = new HttpEntity<>(jsonData, headers);

            // Envoi de la requête POST
            ResponseEntity<String> res = restTemplate.exchange(url, HttpMethod.POST, req, String.class);
            System.out.println("Status: "+res.getStatusCode());
            System.out.println("Headers: "+res.getHeaders());
            System.out.println("Corps: "+res.getBody());
            return res;
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    private String extractPinFromResponse(String response) {

        String pin = null;
        if (response.contains("\"pin\":\"")) {
            pin = response.split("\"pin\":\"")[1].split("\"")[0];
        }
        return pin;
    }
}
