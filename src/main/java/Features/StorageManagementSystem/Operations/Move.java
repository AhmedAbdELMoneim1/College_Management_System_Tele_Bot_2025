package Features.StorageManagementSystem.Operations;

import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.Operations.Selector.StorageSelector;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashSet;

public class Move implements SMS {
    private static final Move INSTANCE = new Move();
    private Move(){
        StorageSelector.setOperation("moveAction");}
    public static Move getInstance(){return INSTANCE;}

    @Override
    public void run(SMSUserData userData) {
        for(String file: userData.getSelector())
            if (!userData.getUserStorage().get(file).get("PId").equals(userData.getParentPathId()))
                move(userData, file, userData.getParentPathId());
        userData.getSMS().put("selector", new HashSet<>());
        SMSDataManage.saveSMS(userData.getUserId());
        SMSDataManage.saveUserPaths(userData.getUserId());
        SMSDataManage.saveUserStorage(userData.getUserId());
        AccessLayerUserStorage.access_(userData,
                userData.getParentPathId(),
                (String) userData.getUserStorage().get(userData.getParentPathId()).get("name"));
    }

    private void move(SMSUserData userData, String fileId, String newParentId) {
        String fileName = userData.pathControl().rename(fileId, newParentId);
        String oldParentId = (String)userData.getUserStorage().get(fileId).get("PId");
        userData.getKeyboard(oldParentId).remove(fileId);
        if(userData.getUserStorage().get(fileId).containsKey("folderData"))
            userData.getKeyboard(newParentId).addFirst(fileId);
        else userData.getKeyboard(newParentId).addLast(fileId);
        userData.pathControl().deletePath(fileId, oldParentId);
        userData.pathControl().addPath(fileName, newParentId, fileId);
        userData.getUserStorage().get(fileId).put("name", fileName);
        userData.getUserStorage().get(fileId).put("PId", newParentId);

    }
}
