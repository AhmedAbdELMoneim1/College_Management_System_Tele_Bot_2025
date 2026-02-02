package Features.StorageManagementSystem.Operations.Selector;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSActions;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;

public class ShareSelector implements SMS {
    private static final ShareSelector INSTANCE = new ShareSelector();
    private ShareSelector(){}
    public static ShareSelector getInstance(){return INSTANCE;}

    String messageText;
    String groupId;
    @Override
    public void run(SMSUserData userData) {
        messageText = userData.getUser().getLastMessageData().getText();

        if (messageText.equals("Done Selection")){
            if (userData.getSelector().isEmpty()) {
                bot.sendMessage(userData.getUserId(), "Please select a file/folder \n or you can /cancel").request();
                return;
            }
            userData.getUserSNI().put("currentFunc", null);
            UserMemoryManage.saveSNI(userData.getUserId());
            SMSDataManage.saveSMS(userData.getUserId());
            SMSActions.runActionOperation("ShareDelete", userData);
            return;
        }
        if (userData.getCurrentRootOpened() == null){
            groupId = SMSDataManage.getGroupsRoots().containsKey(messageText)?
                    SMSDataManage.getGroupsRoots().get(messageText).get("id"): null;
            if (userData.getUserSharedStorage().containsKey(messageText) &&
                    !((HashMap<String, Object>) userData.getUser().getUserData().get("groups_ids")).containsKey(groupId))
                addToSelector(userData, messageText);
            else bot.sendMessage(userData.getUserId(), "You can't select this Root").request();
        }
        else {
            if (userData.getUserPaths().get(userData.getCurrentRootOpened()).containsKey(messageText))
                addToSelector(userData, userData.getUserPaths().get(userData.getCurrentRootOpened()).get(messageText));
            else bot.sendMessage(userData.getUserId(), "Please choose file or folder from buttons \uD83D\uDC47\uD83C\uDFFC \n or /cancel").request();
        }
    }

    private void addToSelector(SMSUserData userData, String add){
        if (!userData.getSelector().contains(messageText)) {
            bot.sendMessage(userData.getUserId(), messageText + " was selected").request();
            userData.getSelector().add(add);
        }else{
            userData.getSelector().remove(add);
            bot.sendMessage(userData.getUserId(), messageText+" was deselected").request();
        }
        SMSDataManage.saveSMS(userData.getUserId());
    }
}
