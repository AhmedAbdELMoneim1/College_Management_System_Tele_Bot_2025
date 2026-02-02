package Features.StorageManagementSystem.AccessData.AccessBack;

import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class BackOfChoseFolder implements BackLayers{
    static BackOfChoseFolder INSTANCE = new BackOfChoseFolder();
    private BackOfChoseFolder(){}
    public static BackOfChoseFolder getINSTANCE() {return INSTANCE;}

    @Override
    public void accessBack(SMSUserData userData) {
        String parentId = userData.getParentPathId();
        if (!userData.pathControl().getParentId(parentId).equals("0")) {
            userData.getSMS().put("parentPath", userData.pathControl().getParentId(parentId));
            userData.getSMS().put("currentPathId", userData.pathControl().getParentId(parentId));
            BackL1.accessBack(userData, userData.pathControl().getParentId(parentId));
            SMSDataManage.saveSMS(userData.getUserId());
        }
    }
}
