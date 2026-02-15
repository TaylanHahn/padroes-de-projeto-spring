package dio.padroes_de_projeto.model;

public record Endereco(
   String cep,
   String logradouro,
   String localidade,
   String uf,
   String erro
) {}
