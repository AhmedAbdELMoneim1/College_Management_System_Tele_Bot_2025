package Features.StorageManagementSystem.Operations.Rename;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class RenameS2 implements SMS {
    @Override
    public void run(SMSUserData userData) {
        String messageText = userData.getUser().getLastMessageData().getText();
        if (userData.getUserPaths().get(messageText).containsKey(userData.getParentPathId())){
            userData.getUserSNI().put("currentFunc", "RenameS3");
            userData.getUserSNI().put("funcData", messageText);
            bot.sendMessage(userData.getUserId(), messageText+" was selected \n enter the new name").request();
            UserMemoryManage.saveSNI(userData.getUserId());
        }else bot.sendMessage(userData.getUserId(), "you can't rename files/folders that are not here \n chose another file or /cancel").request();
    }
}
