package Tools;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Map;

public class JsonMapperLinkedList {
    private static final ObjectMapper mapper = createCustomMapper();

    static ObjectMapper createCustomMapper() {
        ObjectMapper mapper = new ObjectMapper();
        SimpleModule module = new SimpleModule();
        module.addDeserializer(Object.class, new JsonDeserializer<Object>() {
            @Override
            public Object deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
                JsonNode node = p.getCodec().readTree(p);
                if (node.isArray()) {
                    LinkedList<Object> list = new LinkedList<>();
                    for (JsonNode element : node) { // Iterate using for-each loop
                        list.add(p.getCodec().treeToValue(element, Object.class));
                    }
                    return list;
                }
                if (node.isValueNode()) {
                    return node.asText();
                }
                if (node.isObject()) {
                    return p.getCodec().treeToValue(node, Map.class);
                }
                return null;
            }
        });
        mapper.registerModule(module);
        return mapper;
    }

    public static ObjectMapper getMapper() {
        return mapper;
    }
}