package Features.StorageManagementSystem.SMSUser;

import DataManage.SystemData;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class SMSUserData {
    private final USER user;
    private HashMap<String, Object> ActiveUser, SMS;
    private final String userId;
    private String userRoot, currentLayer, specificId, currentRootOpened, parentPathId;
    private HashSet<String> selector;
    private HashMap<String, HashMap<String, Object>> userStorage;
    private HashMap<String, LinkedList<String>> userSharedStorage;
    private HashMap<String, HashMap<String,String>> userPaths;

    public SMSUserData(USER user){
        this.user = user;
        this.userId = user.getUserId();
        ActiveUser = SystemData.getInstance().getActiveUsers().get(userId);
        update();
        if (userSharedStorage == null){
            userSharedStorage = new HashMap<>();
            ActiveUser.put("userSharedStorage", userSharedStorage);
        }
//        System.out.println("**--> In Add New smsUserData After Update sms");
    }

    public static SMSUserData getUserData(String userId){
        SMSDataManage.checkUserLoaded(UserMemoryManage.checkUserLoaded(userId));
        return (SMSUserData) SystemData.getInstance().getActiveUsers().get(userId).get("SMSMemory");
    }

    public void update(){
        // must check groups in sharedStorageWithUser or any new folder/file shared !
        ActiveUser = user.getUserData();
        SMS = (HashMap<String, Object>) ActiveUser.get("SMS");
        userPaths = (HashMap<String, HashMap<String,String>>) ActiveUser.get("userPaths");
        userStorage = (HashMap<String, HashMap<String, Object>>) ActiveUser.get("userStorage");
        userSharedStorage = (HashMap<String, LinkedList<String>>) ActiveUser.get("userSharedStorage");

        currentRootOpened = (String) SMS.get("currentRootOpened");
        specificId = (String) SMS.get("specificId");
        currentLayer = (String) SMS.get("currentLayer");
        userRoot = (String) SMS.get("userRoot");
        parentPathId = (String) (SMS.get("parentPath"));
        selector = (HashSet<String>) SMS.get("selector");
    }

    public USER getUser() {return user;}
    public String getUserId() { return userId;}
    public String getSpecificId() {return specificId;}
    public String getUserRoot() { return userRoot; }
    public String getCurrentRootOpened() {return currentRootOpened;}
    public String getCurrentLayer() {return currentLayer;}
    public HashSet<String> getSelector() {return selector;}
    public String getParentPathId() {return parentPathId;}
    public HashMap<String,HashMap<String,Object>> getUserStorage(){return userStorage;}
    public HashMap<String, LinkedList<String>> getUserSharedStorage() {return userSharedStorage;}
    public HashMap<String, String> getUserSNI() {return user.getSNI();}
    public HashMap<String, Object> getSMS() {return SMS;}
    public HashMap<String, HashMap<String,String>> getUserPaths() {return userPaths;}
    public PathsControl pathControl(){return PathsControl.getINSTANCE().setUserData(this);}
    public StorageControl storageControl(){return StorageControl.getInstance().setUserData(this);}
    public LinkedList<String> getKeyboard(String pathID){
        return ((LinkedList<String>) userStorage.get(pathID).get("folderData"));
    }
}
