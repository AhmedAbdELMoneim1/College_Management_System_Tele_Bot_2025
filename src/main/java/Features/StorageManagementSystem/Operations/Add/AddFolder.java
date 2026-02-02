package Features.StorageManagementSystem.Operations.Add;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class AddFolder implements SMSAdd {
    private static final AddFolder INSTANCE = new AddFolder();
    private AddFolder(){}
    public static AddFolder getInstance(){return INSTANCE;}

    @Override
    public void run(SMSUserData userData) {
        String messageText = userData.getUser().getLastMessageData().getText();
        if(messageText.matches(nameRegex)){
            messageText = "//" + messageText;
            if(!userData.getUserPaths().containsKey(messageText) ||
                    !userData.getUserPaths().get(messageText).containsKey(userData.getParentPathId())){
                String newId = userData.storageControl().getNewId();
                userData.storageControl().addNewFolder(newId, messageText, userData.getParentPathId());
                userData.getUserSNI().put("currentFunc", null);
                UserMemoryManage.saveSNI(userData.getUserId());
                SMSDataManage.saveSMS(userData.getUserId());
                SMSDataManage.saveUserPaths(userData.getUserId());
                SMSDataManage.saveUserStorage(userData.getUserId());
                AccessLayerUserStorage.access_(userData,
                        userData.getParentPathId(),
                        (String)userData.getUserStorage().get(userData.getParentPathId()).get("name"));
            } else bot.sendMessage(userData.getUserId(), alreadyExists).request();
        } else bot.sendMessage(userData.getUserId(), "⚠\uFE0F Invalid Input: "+nameSpecs).request();
    }
}

