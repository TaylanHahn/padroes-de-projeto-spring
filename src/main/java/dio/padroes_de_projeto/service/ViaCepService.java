package dio.padroes_de_projeto.service;

import dio.padroes_de_projeto.model.Endereco;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ViaCepService {

    public ViaCepService(){
        System.out.println(">>> Singleton do ViaCepService iniciado <<<");
    }

    public Endereco consultarCep(String cep){
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        // vai na URL e tranforma o json em objeto
        return restTemplate.getForObject(url, Endereco.class);
    }
}
