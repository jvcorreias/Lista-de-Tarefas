# LISTA DE TAREFAS

Projeto de estudos para praticar o framework Spring Boot com o PostgreSQL em uma API REST de criação e manipulação de tarefas.

Praticando a divisão em camadas, JPA, validação (@Valid), uso de annotations, entre outros.

## Tecnologias
Java 21, Spring Boot 4.2.0, Spring Data JPA, PostgreSQL, Maven

## Como rodar
1. Pré-requisitos: PostgreSQL, Java 21, Maven;
2. É necessário criar um banco chamado "tarefas_db" no PostgreSQL;
3. No arquivo "application.yml" defina a senha do seu banco, além de seu usuário e portas do banco e do localhost (caso não use os padrões)
    (Cuidado pra não fazer um commit com a sua senha!);
4. Por ora só dá pra usar com algum programa que faça as requisições, basta rodar o TarefasApplication. Obs: usei o Insomnia.



## Endpoints
Inicialmente: http://localhost:8080/tarefas

Métodos:
GET:
  - raiz: lista todas as tarefas;
  - /{id}: busca uma tarefa pelo id;
  - ?concluido=true/false: lista todas as tarefas baseado na conclusão.

POST:
  - raiz: basta dar o nome de uma tarefa que ela será criada, o id é gerado automaticamente pelo banco e concluido é sempre iniciado como "false".
  (Fiz uma validação para que títulos vazios não possam criar tarefas, resultando em erro 400)

PUT: 
  - /{id}/alterar: muda o atributo concluido de false para true ou de true para false, a depender de em qual estado a atividade do id dado está atualmente.

DELETE:
  - /{id}: deleta uma tarefa baseado no id dado.
  

## Exemplos de uso


  Listar todas as tarefas presentes na lista
  
<img width="783" height="550" alt="resposta-metodo-get-de-toda-a-lista" src="https://github.com/user-attachments/assets/320b128d-274d-4fb5-a743-935336b1218a" />

  Adicionar nova tarefa à lista
  
<img width="786" height="282" alt="post-comer-cenouras-id-6" src="https://github.com/user-attachments/assets/d866f6f8-6a4d-4baa-b5ac-b6352d660e24" />

### Exemplo de POST em JSON:
{

  "titulo": "estudar Cálculo 3"

}

<br>
<br>

  Alterar estado da conclusão de uma tarefa
  
<img width="780" height="238" alt="put-alterar-conclusao-de-comer-cenouras-para-true" src="https://github.com/user-attachments/assets/2ff3ad8d-8193-4c34-8f53-36b4945f3b00" />

  Deletar uma tarefa ao informar seu id
  
<img width="780" height="234" alt="delete-comer-160g-de-proteina-id-2" src="https://github.com/user-attachments/assets/a54ffa59-b041-44f1-9f37-17268b48db24" />

  Exibição de resultados após aplicação das requisições acima
  - (Adição da tarefa "comer cenouras", sua alteração para "true" e remoção da tarefa de id 2 "consumir 160g de proteína".)

<img width="785" height="485" alt="resposta-metodo-get-apos-alteracoes" src="https://github.com/user-attachments/assets/68fc05d5-3ebf-4046-87a9-035807c2b695" />



## Decisões e aprendizados
- Decidi colocar apenas alterar pois é bem normal remover a conclusão de uma tarefa, seja para refazê-la ou pois ela foi erroneamente marcada como concluída;
- Usei PostgreSQL pois gostaria de usar uma tecnologia nova e já tive contato com o MySQL.
- A parte mais difícil certamente é entender como as coisas se conectam e ver um monte de termos novos, annotations, dependências... 

## Próximos passos
- Ainda estou aprendendo e sei que essa lista de tarefas está longe da perfeição, pretendo continuar incrementando e avançando meu conhecimento.
- Preciso entender uma forma mais fácil de usarem meu programa (talvez com docker), publicar e não deixar apenas no localhost,
adicionar mais funções (como buscar por nome), mensagens de quando algo der certo ou errado + tratamento de erros (provavelmente o próximo passo), deixar o código mais sofisticado e legível, talvez usar record.
