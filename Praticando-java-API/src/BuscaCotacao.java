import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class BuscaCotacao {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite o nome da Criptomoeda para saber a cotaçao atual (ex: bitcoin, ethereum): ");
        var cripto = leitura.nextLine().toUpperCase();

        System.out.println("Digite a moeda de conversao (ex: brl, usd): ");
        var moeda = leitura.nextLine().toUpperCase();

        String endereco = "https://api.coingecko.com/api/v3/simple/price" +
                "?ids=" + cripto + "&vs_currencies=" + moeda ;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());
    }
}

