package Features.StorageManagementSystem.Operations.Rename;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class RenameS3 implements SMS {
    String oldFileName;
    String fileId;

    @Override
    public void run(SMSUserData userData) {
        String messageText = userData.getUser().getLastMessageData().getText();
        oldFileName = userData.getUserSNI().get("funcData");
        fileId = userData.getUserPaths().get(oldFileName).get(userData.getParentPathId());
        if(messageText.matches("^[a-zA-Z0-9]{1,25}$")){
            if( !userData.getUserPaths().containsKey("//"+messageText) ||
                !userData.getUserPaths().get("//"+messageText).containsKey(userData.getParentPathId())){
                renameShared(userData, "//"+messageText);
                userData.pathControl().deletePath(fileId, userData.getParentPathId());
                userData.pathControl().addPath("//"+messageText, userData.getParentPathId(), fileId);
                userData.getUserStorage().get(fileId).put("name","//"+messageText);
                userData.getUserSNI().put("currentFunc", null);
                userData.getUserSNI().put("funcData", null);
                UserMemoryManage.saveSNI(userData.getUserId());
                SMSDataManage.saveUserStorage(userData.getUserId());
                SMSDataManage.saveUserPaths(userData.getUserId());
                AccessLayerUserStorage.access_(userData, userData.getParentPathId(),
                        (String) userData.getUserStorage().get(userData.getParentPathId()).get("name"));
            } else bot.sendMessage(userData.getUserId(), "this file/folder already exists, enter another name or /cancel").request();
        } else bot.sendMessage(userData.getUserId(), "file/folder names have to be in english only\n and maximum 25 characters").request();
    }

    private void renameShared(SMSUserData userData, String newName){
        for (String root: userData.getUserSharedStorage().keySet()){
            if (userData.getUserPaths().get(root).containsKey(oldFileName) &&
                    userData.getUserPaths().get(root).get(oldFileName).equals(fileId)){
                userData.getUserPaths().get(root).remove(oldFileName);
                userData.getUserPaths().get(root).put(newName, fileId);
            }
        }
    }
}
