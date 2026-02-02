package Features.Login;

import DataManage.JsonManage.DataOperations;
import DataManage.JsonManage.JSON;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;

import java.util.HashMap;

public class LoginS1 implements Actions {
    static JSON json = DataOperations.getInstance();

    public static void guestSNICreation(USER user ,String userType){
        HashMap<String, Object> from;
        String userId = user.getUserId();
        if(user.lastUpdateIsMsg()) from = user.getLastMessageData().getFrom();
        else from = user.getLastCallbackData().getFrom();

        HashMap<String ,String> userSNI = new HashMap<>();
        userSNI.put("name", from.get("first_name") + " " + from.get("last_name"));
        userSNI.put("type", userType);
        userSNI.put("permission", "");
        userSNI.put("currentFunc", null);
        userSNI.put("funcData", null); // the data needed for the current or next function
        userSNI.put("specialAction", null); // Here if I want to go to class this just switch to another Ex in check student and promote S1

        user.getUserData().put("sni", userSNI);
        data.getUsersIds().put(userId, false);

        user.setIsNewerUser(false);
        user.updateSNI();

//        System.out.println("\n*****---> SNI Created for user -> " + userId + " <- " + userSNI.get("name") + "as " + userSNI);

        data.saveUsers_ids();
        json.saveGuestData(userId, userSNI);
    }
    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        CallbackDTO callback = user.getLastCallbackData();

        if (user.isNewerUser()) {
            String userType = String.valueOf(callback.getCallBackData().get(1));
            guestSNICreation(user,userType);
        } else if (!user.getSNI().get("type").equals(callback.getCallBackData().get(1))) {
            if (user.getSNI().get("type").equals("student")) {
                user.getSNI().remove("department");
                user.getSNI().remove("level");
            }
            user.getSNI().put("type", String.valueOf(callback.getCallBackData().get(1)));
            UserMemoryManage.saveSNI(userId);
        }
    }
}
