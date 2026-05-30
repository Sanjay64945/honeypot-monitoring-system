package com.honeypot.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

public class GeoLocationService {

    public static Map<String, String> getLocation(String ip) {

        Map<String, String> location = new HashMap<>();

        try {

            URL url = new URL(
            "http://ip-api.com/json/" + ip);

            HttpURLConnection conn =
            (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader reader =
            new BufferedReader(
            new InputStreamReader(conn.getInputStream()));

            StringBuilder response =
            new StringBuilder();

            String line;

            while((line = reader.readLine()) != null) {

                response.append(line);
            }

            reader.close();

            JSONObject obj =
            new JSONObject(response.toString());

            if(obj.getString("status").equals("success")) {

                location.put("country",
                obj.getString("country"));

                location.put("city",
                obj.getString("city"));

            } else {

                location.put("country", "Unknown");
                location.put("city", "Unknown");
            }

        } catch(Exception e) {

            e.printStackTrace();

            location.put("country", "Unknown");
            location.put("city", "Unknown");
        }

        return location;
    }
}
