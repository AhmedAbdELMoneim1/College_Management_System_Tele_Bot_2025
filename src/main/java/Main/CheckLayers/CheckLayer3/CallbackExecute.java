package Main.CheckLayers.CheckLayer3;

import DataManage.ActionsDTO;
import DataManage.User.USER;
import Tools.JsonReader;

import java.util.HashMap;

public class CallbackExecute implements Checker {
    static CallbackExecute INSTANCE = new CallbackExecute();

    public static CallbackExecute getINSTANCE() {
        return INSTANCE;
    }

    @Override
    public void check(USER user, String userId,HashMap<String, Object> callbackUpdate) {
        user.updateData(callbackUpdate, false);
        ActionsDTO.executeAction(
                String.valueOf(JsonReader.list(String.valueOf(callbackUpdate.get("data"))).getFirst()),
                user);
    }
}
