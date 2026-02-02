package Tools;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;

public class Request {
    public static HttpResponse<String> request(String url){
            try {
//                System.out.println(url);
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(new URI(url))
                        .GET()
                        .build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//                System.out.println(response.body());
                return response;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        public static HashMap requestGetResponseHashMap(String url){
            try {
                return new ObjectMapper().readValue(request(url).body(), HashMap.class);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
                return null;
            }
            catch (Exception e){
                return null;
            }
        }
    }


