import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        // Leitura de dados de entrada do usuario
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite o nome do usuário: ");
        var busca = leitura.nextLine();


        // Montagem do endereco da API do GitHub
        String endereco = "https://api.github.com/users/" + busca.replace(" ", "+");
        try {
            //Criacao do cliente HTTP e requisição.
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endereco))
                    .build();

            // Envio da requisicao e recebimento da resposta
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            // Checar status
            int status = response.statusCode();
            if (status == 200) {

            //Captura do JSON retornado pela API
                String json = response.body();
            //  System.out.println(json);

            //Criacao do GSON para a desserializacao
                Gson gson = new Gson();

            //Conversao do JSON para a classe GitUsers
                GitUsers users = gson.fromJson(json, GitUsers.class);
                System.out.println(users);

            // Lancamento da excecao
            } else {
                throw new ErroConsultaGitHubException("Usuário não encontrado ou não existe.");
            }
            // Captura da excecao e tratamento
        } catch (ErroConsultaGitHubException e) {
            System.out.println(e.getMessage());


        }
    }
}
