package Features.StorageManagementSystem.Operations.share;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;
import java.util.LinkedList;

public class ChoseReceiver implements SMS {
    private static final ChoseReceiver INSTANCE = new ChoseReceiver();
    private ChoseReceiver(){}
    public static ChoseReceiver getInstance(){return INSTANCE;}

    SMSUserData receiverData;
    @Override
    public void run(SMSUserData userData) {
        String messageText = userData.getUser().getLastMessageData().getText();
        if (userData.getUserSNI().get("currentFunc") != null) {
            if (canShareWithRoot(userData, messageText)) {
                userData.getUserSNI().put("funcData", messageText);
                userData.getUserSNI().put("currentFunc", null);
                Share.getINSTANCE().run(userData);
            } else bot.sendMessage(userData.getUserId(), "you can't share with this root choose/enter another one \n or /cancel").request();
        } else setCurrentFunc(userData);
    }

    private boolean canShareWithRoot(SMSUserData userData, String receiver){
        String userType = userData.getUserSNI().get("type");
        if (SMSDataManage.getUsersRoots().containsKey(receiver) && !receiver.equals(userData.getUserRoot())) {
            receiverData = SMSUserData.getUserData(SMSDataManage.getUsersRoots().get(receiver));
            if (userType.equals("student") &&
                    !receiverData.getUserSNI().get("type").equals("student")) return false;
            return true;
        }
        if (SMSDataManage.getGroupsRoots().containsKey(receiver) ){
            String groupId = SMSDataManage.getGroupsRoots().get(receiver).get("id");
            return !userType.equals("student") &&
                    ((HashMap<String, Object>) userData.getUser().getUserData().get("groups_ids")).containsKey(groupId);

        }return false;
    }

    private void setCurrentFunc(SMSUserData user){
        user.getUserSNI().put("currentFunc", "shareAction");
        UserMemoryManage.saveSNI(user.getUserId());
        bot.sendMessage(user.getUserId(), "please select or enter the root you will share with \n or /cancel ")
                .replyMarkup()
                .replyKeyboard()
                .makeButtons((LinkedList<String>) user.getUserStorage().get("2").get("folderData"),
                        false,
                        null).request();
    }
}
