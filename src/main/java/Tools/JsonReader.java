package Tools;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class JsonReader {
    private static final ObjectMapper mapper = new ObjectMapper();
    public static List<Object> list(String list){
        try {
            return mapper.readValue(list, new TypeReference<List<Object>>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
