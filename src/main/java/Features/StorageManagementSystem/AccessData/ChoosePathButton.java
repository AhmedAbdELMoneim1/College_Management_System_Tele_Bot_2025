package Features.StorageManagementSystem.AccessData;

import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import static Features.StorageManagementSystem.AccessData.AccessLayerUserStorage.access_;

public class ChoosePathButton implements Actions {
    @Override
    public void run(USER user) {
        SMSUserData smsUserData = SMSDataManage.checkUserLoaded(user);
        CallbackDTO callback = user.getLastCallbackData();
        String pathId = (String) callback.getCallBackData().get(1);
        if (smsUserData.getUserStorage().containsKey(pathId)) {
            bot.editMessage(user.getUserId(), "ok ..",callback.getMessageId()).request();
            access_(smsUserData, pathId, (String) smsUserData.getUserStorage().get(pathId).get("name"));
        }
        else bot.editMessage(user.getUserId(), "You delete this folder/file",callback.getMessageId()).request();
    }
}