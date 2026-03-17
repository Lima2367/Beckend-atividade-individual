package Oficina.de.TI.projeto.controller;
import Oficina.de.TI.projeto.model.Login;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    @PostMapping("/login")
    public boolean autenticar(@RequestBody Login login) {

        return "admin".equals(login.getUsuario()) && "123".equals(login.getSenha());
    }
}