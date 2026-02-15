package dio.padroes_de_projeto.controller;

import dio.padroes_de_projeto.model.Endereco;
import dio.padroes_de_projeto.service.ViaCepService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cep") // define a rota
public class CepController {
    private final ViaCepService service;

    public CepController(ViaCepService service) {
        this.service = service;
    }

    @GetMapping("/{cep}")
    public Endereco buscar(@PathVariable String cep){
        return service.consultarCep(cep);
    }

}
