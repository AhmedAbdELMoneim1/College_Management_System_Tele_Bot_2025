package Main.CheckLayers.CheckLayer2;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Main.CheckLayers.CheckLayer3.CallbackExecute;
import Main.CheckLayers.CheckLayer3.CheckMsg;
import Main.CheckLayers.CheckLayer3.Checker;
import Main.CheckLayers.CheckLayer3.GuestUserCheckMsg;

import java.util.HashMap;

public class CheckUserData{
    public static void check(HashMap<String, Object> updateType, Checker nextCheck){
        String userId = String.valueOf(((HashMap<String, Object>) updateType.get("from")).get("id"));
//        System.out.println("user id is "+userId);
        USER user = UserMemoryManage.checkUserLoaded(userId);
        if (!user.isNewerUser()) nextCheck.check(user, userId, updateType);
        else if(nextCheck.equals(CheckMsg.getINSTANCE())) GuestUserCheckMsg.check(user, updateType);
        else CallbackExecute.getINSTANCE().check(user, userId, updateType);
    }
}
