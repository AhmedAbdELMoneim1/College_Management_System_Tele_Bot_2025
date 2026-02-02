package Features.StorageManagementSystem.Operations;

import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.Operations.Selector.StorageSelector;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashSet;

public class Copy implements SMS {
    private static final Copy INSTANCE = new Copy();
    private Copy(){StorageSelector.setOperation("copyAction");}
    public static Copy getInstance(){return INSTANCE;}

    @Override
    public void run(SMSUserData userData) {
        for (String file: userData.getSelector()) copy(userData, file, userData.getParentPathId());
        userData.getSMS().put("selector", new HashSet<>());
        SMSDataManage.saveSMS(userData.getUserId());
        SMSDataManage.saveUserStorage(userData.getUserId());
        SMSDataManage.saveUserPaths(userData.getUserId());
        AccessLayerUserStorage.access_(userData,
                userData.getParentPathId(),
                (String) userData.getUserStorage().get(userData.getParentPathId()).get("name"));
    }

    private void copy(SMSUserData userData, String fileID, String newParentId) {
        if (userData.getUserStorage().get(fileID) == null) return;
        String newID = userData.storageControl().getNewId();
        String fileName = userData.pathControl().rename(fileID, newParentId);
        userData.pathControl().addPath(fileName, newParentId, newID);
        if (userData.getUserStorage().get(fileID).containsKey("folderData")) {
            userData.storageControl().addNewFolder(newID, fileName, newParentId);
            for (String folder : userData.getKeyboard(fileID))
                copy(userData, folder, newID);
        } else userData.storageControl().addNewFile(fileName,
                newParentId,
                (String) userData.getUserStorage().get(fileID).get("MessageId"));
    }
}
