package DataManage.JsonManage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;


public class JsonManage {
    private static final ObjectMapper defaultMapper = new ObjectMapper();
    public static final Logger LOGGER = Logger.getLogger(JsonManage.class.getName());

    private JsonManage(){}

    static <T> HashMap<String, T> loadData(String path, ObjectMapper mapper){
        try (BufferedReader reader = new BufferedReader(new FileReader("UsersData/" +path+".json"))) {
            return mapper.readValue(reader.readLine(), new TypeReference<HashMap<String,T>>() {});
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File: " + path + " was not found", e);
        } catch (IOException e) {
            throw new RuntimeException("Error reading user data", e);
        }
    }

    static <T> boolean saveData(String path, HashMap<String, T> data){
        try (FileWriter writer = new FileWriter("UsersData/" +path+".json")) {
            writer.write(defaultMapper.writeValueAsString(data));
            return true;
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error writing user data", e);
            return false;
        }
    }
}
