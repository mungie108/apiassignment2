import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

//not required in the assignment, but next version should use a config

public class Main {
    public static void main(String[] args) {
        try {
            // API endpoint for air quality from Redwood City, CA
            // public key, so not critical that repo is also public.
            String apiUrl = "https://hub.juheapi.com/aqi/v1/ip"
                    + "?apikey=434306d581f376e3aa290e7c7df966fc"
                    + "&ip=8.8.8.8";

            // make url and call the endpoint
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            // get method to connect
            conn.setRequestMethod("GET");

            // takes in the stuff from the api formats to string
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // spits out the bare json. Future ver format the json output,
            // e.g. name to string, values to double and println it.
            System.out.println("API Response:");
            System.out.println(response.toString());

            // close the door
            conn.disconnect();

            //wonky exception handling, don't do in real life
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
