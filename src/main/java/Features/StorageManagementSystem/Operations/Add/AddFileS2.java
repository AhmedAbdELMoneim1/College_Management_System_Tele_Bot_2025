package Features.StorageManagementSystem.Operations.Add;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Forward;

public class AddFileS2 implements SMSAdd{
    private static final AddFileS2 INSTANCE = new AddFileS2();
    private AddFileS2(){}
    public static AddFileS2 getInstance() {return INSTANCE;}


    @Override
    public void run(SMSUserData userData) {
        if (userData.getUser().getLastMessageData().getText() == null){
            userData.storageControl().addNewFile(userData.getUserSNI().get("funcData"),
                    userData.getParentPathId(),
                    Forward.getINSTANCE().messageId(SMSGroupChatId,
                            userData.getUserId(),
                            userData.getUser().getLastMessageData().getMessageId()));
            AccessLayerUserStorage.access_(userData,
                    userData.getParentPathId(),
                    (String)userData.getUserStorage().get(userData.getParentPathId()).get("name"));
            bot.sendMessage(userData.getUserId(), acceptMsg).request();
            userData.getUserSNI().put("funcData", null);
            userData.getUserSNI().put("currentFunc", null);
            UserMemoryManage.saveSNI(userData.getUserId());
            SMSDataManage.saveSMS(userData.getUserId());
            SMSDataManage.saveUserPaths(userData.getUserId());
            SMSDataManage.saveUserStorage(userData.getUserId());
        }else bot.sendMessage(userData.getUserId(), "this type can't be added as a File").request();
    }
}
