# API de Consulta de CEP (Spring Boot)

Este é um projeto simples de API REST desenvolvido com **Java** e **Spring Boot**. O objetivo é demonstrar o consumo de uma API externa (ViaCEP) aplicando o padrão de projeto **Singleton** através da Injeção de Dependência do Spring.

## ⚙️ Padrões de Projeto

### Singleton
O padrão **Singleton** é utilizado na classe `ViaCepService`.
- **Como funciona aqui:** Ao anotar a classe com `@Service`, o container do Spring (IoC) garante que **apenas uma única instância** dessa classe seja criada e mantida na memória durante todo o ciclo de vida da aplicação.
- **Benefício:** Economia de recursos e centralização da lógica de consumo da API externa.

### Facade (Fachada)
O `ViaCepService` também atua como uma fachada, simplificando a complexidade da chamada HTTP externa e expondo apenas um método simples (`consultarCep`) para o restante do sistema.

### 🔌 Endpoints
**Consultar Endereço por CEP**
Retorna os dados do endereço (Logradouro, Bairro, Localidade, UF) a partir de um CEP válido.

Requisição:
`GET /cep/{cep}`

Exemplo de URL:
`http://localhost:8080/cep/01001000`

Exemplo de Resposta (JSON):
````json
{
  "cep": "01001-000",
  "logradouro": "Praça da Sé",
  "bairro": "Sé",
  "localidade": "São Paulo",
  "uf": "SP"
}
````

### 🛠️ Estrutura do Projeto
- `controller/CepController.java`: Recebe a requisição HTTP.
- `service/ViaCepService.java`: Contém a lógica de negócio e consumo externo (Singleton).
- `model/Endereco.java`: Representação dos dados (Record/DTO).