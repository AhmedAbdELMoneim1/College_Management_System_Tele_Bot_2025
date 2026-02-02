package Features.StorageManagementSystem.SMSDataManage;

import DataManage.JsonManage.DataOperations;
import DataManage.SystemData;
import DataManage.User.USER;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;
import java.util.LinkedList;

public class CreateNewUserDataSMS {
    static SystemData Data = SystemData.getInstance();


    public static SMSUserData create(USER user, String userRoot) {
        String userId = user.getUserId();
        HashMap<String, Object> userData = Data.getActiveUsers().get(userId);

        HashMap<String, HashMap<String, String>> userPathsCopy =
                DataOperations.getInstance().loadSystemFile("SMSUserPathsDefaultData");

        HashMap<String, HashMap<String, Object>> userStorageCopy =
                DataOperations.getInstance().loadObjectAsLinkedList("SMSUserStorageDefaultData");

        userData.put("SMS", DefaultData.getSMS(userRoot));
        userData.put("userPaths", userPathsCopy); // Use the deep copy
        userData.put("userStorage", userStorageCopy); // Use the deep copy
        userData.put("userSharedStorage", new HashMap<String, LinkedList<String>>());

        SMSUserData currentUser = new SMSUserData(user);
        currentUser.update();
        userData.put("SMSMemory", currentUser);

        SMSDataManage.saveSMS(userId);
        SMSDataManage.saveUserPaths(userId);
        SMSDataManage.saveUserStorage(userId);
        SMSDataManage.saveYourSharedFolder(userId);
        return currentUser;
    }
}