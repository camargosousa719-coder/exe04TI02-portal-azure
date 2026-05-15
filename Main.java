import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    public static void main(String[] args) throws Exception {

        String endpoint = "https://ia-camargo.cognitiveservices.azure.com";
        String key = "1teZACTNlOpZEnRoVoQYj170ONdrznLgIQdzsLlGf8LGXcttVdHOJQQJ99CEACZoyfiXJ3w3AAAaACOGrvnG";

        String json = """
        {
          "kind":"SentimentAnalysis",
          "parameters":{"modelVersion":"latest"},
          "analysisInput":{
            "documents":[
              {
                "id":"1",
                "language":"pt",
                "text":"Estou muito feliz usando Azure"
              }
            ]
          }
        }
        """;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint +
                        "/language/:analyze-text?api-version=2023-04-01"))
                .header("Content-Type", "application/json")
                .header("Ocp-Apim-Subscription-Key", key)
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpClient client = HttpClient.newHttpClient();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());
    }
}

