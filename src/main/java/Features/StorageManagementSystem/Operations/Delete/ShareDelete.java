package Features.StorageManagementSystem.Operations.Delete;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashSet;

public class ShareDelete implements SMS {
    @Override
    public void run(SMSUserData userData) {
        for (String selected: userData.getSelector()){
            if (userData.getCurrentRootOpened() == null) deleteRoot(userData, selected);
            else deleteFiles(userData, selected, userData.getCurrentRootOpened());
        }
        userData.getSMS().put("selector", new HashSet<>());
        userData.getSMS().put("currentRootOpened", null);
        userData.getSMS().put("specificId", null);
        userData.getUserSNI().put("funcData", null);
        UserMemoryManage.saveSNI(userData.getUserId());
        SMSDataManage.saveSMS(userData.getUserId());
        SMSDataManage.saveUserPaths(userData.getUserId());
        SMSDataManage.saveUserStorage(userData.getUserId());
        SMSDataManage.saveYourSharedFolder(userData.getUserId());
        AccessLayerUserStorage.access_(userData,
                "2",
                "//userSharedStorage");
    }

    private void deleteRoot(SMSUserData userData, String root){
        userData.getUserPaths().remove(root);
        userData.getUserSharedStorage().remove(root);
        userData.getKeyboard("2").remove(root);
    }

    private void deleteFiles(SMSUserData userData, String fileId, String root){
        userData.getUserSharedStorage().get(root).remove(fileId);
        userData.getUserPaths().get(root).remove(userData.getUserStorage().get(fileId).get("name"));
    }
}
