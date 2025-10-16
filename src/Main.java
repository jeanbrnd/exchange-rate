import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    public static void main(String[] args) throws Exception {
        String key = "SUA API KEY";
        String url = "https://v6.exchangerate-api.com/v6/" + key + "/latest/USD";

        String body = HttpClient.newHttpClient()
            .send(HttpRequest.newBuilder(URI.create(url)).GET().build(), HttpResponse.BodyHandlers.ofString())
            .body();

        int i = body.indexOf("\"BRL\":");
        if (i != -1) {
            int s = i + 6;
            int e = body.indexOf(",", s);
            if (e == -1) e = body.indexOf("}", s);
            System.out.println("USD -> BRL: " + body.substring(s, e).trim());
        }
    }
}
