package Main.CheckLayers.CheckLayer3;

import DataManage.ActionsDTO;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;

import java.util.HashMap;

public class GuestUserCheckMsg {
    public static void check(USER user , HashMap<String, Object> updateType){
        user.updateData(updateType, true);
        MessageDTO message = user.getLastMessageData();
        if (!message.getChatId().startsWith("-")){
            String msgText = String.valueOf(updateType.get("text"));
            ActionsDTO.executeGuestAction(msgText, user);
        } // else is "not bot user" send a msg into group so ... not important
    }
}
