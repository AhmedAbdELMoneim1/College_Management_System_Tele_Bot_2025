package DataManage.User;

import DataManage.JsonManage.DataOperations;
import DataManage.SystemData;

import java.util.HashMap;

public class UserMemoryManage {
    static SystemData data = SystemData.getInstance();

    public static USER checkUserLoaded(String userId){
       if (data.getUsersIds().containsKey(userId)){
            if (data.getActiveUsers().containsKey(userId))
                return (USER) data.getActiveUsers().get(userId).get("userData");
           return loadSNI(userId);
       }
       return createNewerUser(userId);
    }

    public static USER getUser(String userId){
        return checkUserLoaded(userId);
    }

    public static Boolean isActiveUser(String userId){
        return (data.getUsersIds().containsKey(userId) && (data.getUsersIds().get(userId)));
    }

    public static void saveSNI(String userId){
        if (data.getUsersIds().get(userId))
            DataOperations.getInstance().saveUserData(userId,"sni",
                    (HashMap<String,Object>) data.getActiveUsers().get(userId).get("sni"));
        else DataOperations.getInstance().saveGuestData(userId,
                (HashMap<String,Object>) data.getActiveUsers().get(userId).get("sni"));
    }

    private static USER loadSNI(String userId){
        USER newUser = new USER(userId, false);
        data.getActiveUsers().put(userId, new HashMap<>());
        if (data.getUsersIds().get(userId))
            data.getActiveUsers().get(userId).put("sni", DataOperations.getInstance().loadUserData(userId, "sni"));
        else data.getActiveUsers().get(userId).put("sni", DataOperations.getInstance().loadGuestData(userId));
        data.getActiveUsers().get(userId).put("userData", newUser);
        newUser.updateSNI();
        return newUser;
    }

    private static USER createNewerUser(String userId){
        if (data.getActiveUsers().containsKey(userId))
            return (USER) data.getActiveUsers().get(userId).get("userData");
        data.getActiveUsers().put(userId, new HashMap<>());
        USER newUser = new USER(userId, true);
        data.getActiveUsers().get(userId).put("userData", newUser);

//        System.out.println("*****---> i create a new guest user this is data of activeUser " + data.getActiveUsers());
//        System.out.println("*****---> test user is not null "+ newUser.isNewerUser());
        return newUser;
    }
}
