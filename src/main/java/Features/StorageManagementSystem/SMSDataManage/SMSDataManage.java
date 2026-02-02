package Features.StorageManagementSystem.SMSDataManage;

import DataManage.JsonManage.DataOperations;
import DataManage.SystemData;
import DataManage.User.USER;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;
import java.util.LinkedList;

/*
sms contain 5 files
    -> SMS contains needed sms feature data
    -> userStorage this contains all paths ids to paths Data
    -> userPaths this contains paths to paths ids
    -> SharedWithYou
    -> YourSharedFolder
 */
public class SMSDataManage {
    private final static DataOperations JSON_DATA_MANAGE = DataOperations.getInstance();
    private final static SystemData DATA = SystemData.getInstance();
    private final static HashMap<String, String> USERS_ROOTS =
            DataOperations.getInstance().loadSystemFile("SMSUsersRoots");
    private final static HashMap<String, HashMap<String,String>> GROUPS_ROOTS =
            DataOperations.getInstance().loadSystemFile("SMSGroupsRoots");
    private static HashMap<String, Object> userData;

    private SMSDataManage(){}

    public static SMSUserData checkUserLoaded(USER user){
        userData = DATA.getActiveUsers().get(user.getUserId());
        if (!userData.containsKey("SMS")) loadSMSData(user);
        return (SMSUserData) userData.get("SMSMemory");
    }

    public static void loadSMSData(USER user) {
        String userId = user.getUserId();
        userData = DATA.getActiveUsers().get(userId);
        userData.put("SMS", JSON_DATA_MANAGE.loadUserObjectAsHashSet(userId, "SMS"));
        userData.put("userStorage", JSON_DATA_MANAGE.loadUserObjectAsLinkedList(userId, "userStorage"));
        userData.put("userPaths", JSON_DATA_MANAGE.loadUserData(userId, "userPaths"));
        HashMap<String, LinkedList<String>> userSharedStorage =
                JSON_DATA_MANAGE.loadUserObjectAsLinkedList(userId, "yourSharedFolder");
        if (userSharedStorage == null) userSharedStorage = new HashMap<>();
        userData.put("userSharedStorage", userSharedStorage);
        userData.put("SMSMemory", new SMSUserData(user));
    }

    public static HashMap<String, String> getUsersRoots() {
        return USERS_ROOTS;
    }
    public static HashMap<String, HashMap<String,String>> getGroupsRoots() {
        return GROUPS_ROOTS;
    }
    public static void saveSMS(String userId){
        JSON_DATA_MANAGE.saveUserData(userId,"SMS",
                (HashMap<String,Object>) DATA.getActiveUsers().get(userId).get("SMS"));
    }
    public static void saveUserStorage(String userId){
        JSON_DATA_MANAGE.saveUserData(userId,"userStorage",
                (HashMap<String,Object>) DATA.getActiveUsers().get(userId).get("userStorage"));
    }
    public static void saveUserPaths(String userId){
        JSON_DATA_MANAGE.saveUserData(userId,"userPaths",
                (HashMap<String,Object>) DATA.getActiveUsers().get(userId).get("userPaths"));
    }
    public static void saveYourSharedFolder(String userId){
        JSON_DATA_MANAGE.saveUserData(userId,"yourSharedFolder",
                (HashMap<String,Object>) DATA.getActiveUsers().get(userId).get("userSharedStorage"));
    }
    public static void saveSMSUsersRoots(){
        JSON_DATA_MANAGE.saveSystemFile("SMSUsersRoots", USERS_ROOTS);
    }
    public static void saveSMSGroupsRoots(){
        JSON_DATA_MANAGE.saveSystemFile("SMSGroupsRoots", GROUPS_ROOTS);
    }
}
