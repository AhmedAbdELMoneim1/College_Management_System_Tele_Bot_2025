package Features.StorageManagementSystem.Operations.Delete;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashSet;

public class Delete implements SMS {

    @Override
    public void run(SMSUserData userData) {
        for (String file : userData.getSelector()) delete(userData, file, userData.getParentPathId());
        userData.getSMS().put("selector", new HashSet<>());
        userData.getUserSNI().put("funcData", null);
        UserMemoryManage.saveSNI(userData.getUserId());
        SMSDataManage.saveSMS(userData.getUserId());
        SMSDataManage.saveUserPaths(userData.getUserId());
        SMSDataManage.saveUserStorage(userData.getUserId());
        AccessLayerUserStorage.access_(userData,
                userData.getParentPathId(),
                (String) userData.getUserStorage().get(userData.getParentPathId()).get("name"));
    }

    private void delete(SMSUserData user, String fileID, String parentID) {
        if (user.getUserStorage().get(fileID) == null) return;
        if (user.getUserStorage().get(fileID).containsKey("folderData")) {
            int length = user.getKeyboard(fileID).size();
            for (int i=0; i<length; i++){
                delete(user, user.getKeyboard(fileID).getFirst(), fileID);}
        }
            user.pathControl().deletePath(fileID, parentID);
            user.getUserStorage().remove(fileID);
            user.getKeyboard(parentID).remove(fileID);
    }
}
