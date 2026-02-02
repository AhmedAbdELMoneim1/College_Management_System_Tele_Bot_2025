package DataManage;

import DataManage.JsonManage.DataOperations;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.HashMap;

public class SystemData {
    public static final Dotenv dotenv = Dotenv.load();

    static final DataOperations jm = DataOperations.getInstance();
    static final HashMap<String, HashMap<String, Object>> activeUsers =  new HashMap<>();
    static final HashMap<String, String> groupsIds = jm.loadSystemFile("groups_ids");
    static final HashMap<String, String> emails = jm.loadSystemFile("emails");
    static final HashMap<String, Boolean> usersIds = jm.loadSystemFile("users_ids");

    static final SystemData INSTANCE = new SystemData();
    private SystemData(){}
    public static SystemData getInstance(){return INSTANCE;}

    public HashMap<String, Boolean> getUsersIds() {return usersIds;}
    public HashMap<String, String> getGroupsIds() {return groupsIds;}
    public HashMap<String, HashMap<String, Object>> getActiveUsers() {return activeUsers;}
    public HashMap<String, String> getEmails() {return emails;}

    public void saveGroupsIds(){jm.saveSystemFile("groups_ids",groupsIds);}
    public void saveUsers_ids(){jm.saveSystemFile("users_ids",usersIds);}
}
