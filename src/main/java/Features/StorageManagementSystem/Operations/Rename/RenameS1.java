package Features.StorageManagementSystem.Operations.Rename;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.OperationsArrayList;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class RenameS1 implements SMS {
    @Override
    public void run(SMSUserData userData) {
        if (userData.getKeyboard(userData.getParentPathId()).isEmpty()){
            bot.sendMessage(userData.getUserId(), "This folder is empty").request();
            return;
        }if (!userData.getParentPathId().equals("0") &&
            userData.getSMS().get("currentLayer").equals("userStorage")){
            userData.getUserSNI().put("currentFunc", "RenameS2");
            UserMemoryManage.saveSNI(userData.getUserId());
            bot.sendMessage(userData.getUserId(), "Choose the file/folder to rename")
                    .replyMarkup()
                    .replyKeyboard()
                    .makeButtons(userData.getKeyboard(userData.getParentPathId()), false, userData.getUserStorage(), OperationsArrayList.get("/cancel"))
                    .request();
        }else bot.sendMessage(userData.getUserId(), "you can't rename a file/folder here").request();
    }
}
