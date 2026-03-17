package Oficina.de.TI.projeto.controller;
import Oficina.de.TI.projeto.model.Oficina;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class OficinaController {
    @GetMapping("/Oficina")
    public List<Oficina> listarOficinas() {

        List<Oficina> oficinas = new ArrayList<>();
        oficinas.add(new Oficina(1001, "Computador", "Dell", "Não liga"));
        oficinas.add(new Oficina(1002, "Notebook", "HP", "Tela quebrada"));
        oficinas.add(new Oficina(1003, "Impressora", "Epson", "Não imprime"));
        oficinas.add(new Oficina(1004, "Roteador", "TP-Link", "Sem conexão"));
        oficinas.add(new Oficina(1005, "Monitor", "Samsung", "Sem imagem"));
        oficinas.add(new Oficina(1006, "Teclado", "Logitech", "Teclas não funcionam"));
        oficinas.add(new Oficina(1007, "Mouse", "Razer", "Cursor travando"));
        oficinas.add(new Oficina(1008, "Servidor", "IBM", "Superaquecimento"));
        oficinas.add(new Oficina(1009, "HD Externo", "Seagate", "Não reconhecido"));
        oficinas.add(new Oficina(1010, "Switch", "Cisco", "Portas inativas"));
        oficinas.add(new Oficina(1011, "Placa de Vídeo", "Nvidia", "Artefatos na tela"));
        oficinas.add(new Oficina(1012, "Memória RAM", "Kingston", "Falha intermitente"));
        oficinas.add(new Oficina(1013, "Fonte", "Corsair", "Não fornece energia"));
        oficinas.add(new Oficina(1014, "Placa-mãe", "Asus", "Não inicializa"));
        oficinas.add(new Oficina(1015, "SSD", "Sandisk", "Baixa performance"));
        oficinas.add(new Oficina(1016, "Scanner", "Canon", "Erro ao digitalizar"));
        oficinas.add(new Oficina(1017, "Webcam", "Microsoft", "Imagem distorcida"));
        oficinas.add(new Oficina(1018, "Projetor", "BenQ", "Lâmpada queimada"));
        oficinas.add(new Oficina(1019, "No-break", "APC", "Não segura carga"));
        oficinas.add(new Oficina(1020, "Tablet", "Samsung", "Tela não responde"));
        return oficinas;
    }
}