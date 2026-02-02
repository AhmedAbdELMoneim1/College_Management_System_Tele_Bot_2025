package Main.CheckLayers.CheckLayer3;

import DataManage.ActionsDTO;
import DataManage.User.USER;
import Features.StorageManagementSystem.SMSChecker;

import java.util.HashMap;
import java.util.List;

public class CheckMsg implements Checker {
    static CheckMsg INSTANCE = new CheckMsg();
    public static CheckMsg getINSTANCE() {
        return INSTANCE;
    }

    String getCommand(HashMap<String, Object> messageUpdate, String messageText){
        if (messageUpdate.containsKey("entities")){
            HashMap<String, Object> entitiesData = ((HashMap<String, Object>) ((((List<Object>) messageUpdate.get("entities")).getFirst())));
            if (entitiesData.get("type").equals("bot_command")) {
                int index = (Integer) entitiesData.get("offset"), length = (Integer) entitiesData.get("length");
                if (length > 27 && String.valueOf(messageText.charAt(length-27)).equals("@")) length-=27;
                return messageText.substring(index,index+length);
            }
        }
        return null;
    }

    @Override
    public void check(USER userData, String userId, HashMap<String, Object> messageUpdate) {
        userData.updateData(messageUpdate, true);
        String chatId = userData.getLastMessageData().getChatId();
        String messageText = userData.getLastMessageData().getText();
        String currentFunc = userData.getSNI().get("currentFunc");
        String command = getCommand(messageUpdate, messageText);

        if (!chatId.startsWith("-")){
            if (ActionsDTO.executeForceAction(messageText, userData)) // check force actions like /cancel
                return;
            if (currentFunc != null)
                ActionsDTO.executeAction(currentFunc, userData);
            else if (command != null)
                ActionsDTO.executeAction(command, userData);
            else if (userData.isFeatureCreated("SMS"))
                SMSChecker.getINSTANCE().run(userData);
        } else if (command != null)
            ActionsDTO.executeGroupAction(command, userData);
    }
}
