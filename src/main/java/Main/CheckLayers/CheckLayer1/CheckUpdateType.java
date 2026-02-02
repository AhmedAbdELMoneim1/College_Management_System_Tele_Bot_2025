package Main.CheckLayers.CheckLayer1;

import Main.CheckLayers.CheckLayer2.CheckUserData;
import Main.CheckLayers.CheckLayer3.CallbackExecute;
import Main.CheckLayers.CheckLayer3.CheckMsg;

import java.util.HashMap;

public class CheckUpdateType{
    public static void check(HashMap<String, Object> update){
        if (update.containsKey("message"))
            CheckUserData.check((HashMap<String, Object>) update.get("message"), CheckMsg.getINSTANCE());
        else if (update.containsKey("callback_query"))
            CheckUserData.check((HashMap<String, Object>) update.get("callback_query"), CallbackExecute.getINSTANCE());
    }
}
