package DataManage.JsonManage;

import Tools.JsonMapperHashSet;
import Tools.JsonMapperLinkedList;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.logging.Logger;


public class DataOperations implements JSON {
    private static final DataOperations INSTANCE = new DataOperations();
    private static final ObjectMapper defaultMapper = new ObjectMapper();
    public static final Logger LOGGER = Logger.getLogger(DataOperations.class.getName());

    private DataOperations(){}

    public static DataOperations getInstance() {
        return INSTANCE;
    }
    
    @Override
    public <T> boolean saveGuestData(String id, HashMap<String, T> data){
        return JsonManage.saveData("NotActive/" + id.hashCode(), data);
    }
    @Override
    public <T> boolean saveUserData(String id, String file_name, HashMap<String, T> data){
        return JsonManage.saveData(id.hashCode() + "/" + file_name, data);
    }
    @Override
    public <T> boolean saveSystemFile(String file_name, HashMap<String, T> data){
        return JsonManage.saveData(file_name, data);
    }
    
    @Override
    public <T> HashMap<String, T> loadGuestData(String id){
        return JsonManage.loadData("NotActive/" + id.hashCode(), defaultMapper);
    }
    @Override
    public <T> HashMap<String, T> loadUserData(String id, String file_name){
        return JsonManage.loadData(id.hashCode() + "/" + file_name, defaultMapper);
    }
    @Override
    public <T> HashMap<String, T> loadSystemFile(String file_name){
        return JsonManage.loadData(file_name, defaultMapper);
    }

    public <T> HashMap<String, T> loadObjectAsLinkedList(String path){
        return JsonManage.loadData(path, JsonMapperLinkedList.getMapper());
    }

    public <T> HashMap<String, T> loadUserObjectAsLinkedList(String userID, String fileName){
        return JsonManage.loadData(userID.hashCode()+"/"+fileName, JsonMapperLinkedList.getMapper());
    }

    public <T> HashMap<String, T> loadUserObjectAsHashSet(String userID, String fileName){
        return JsonManage.loadData(userID.hashCode()+"/"+fileName, JsonMapperHashSet.getMapper());
    }
}