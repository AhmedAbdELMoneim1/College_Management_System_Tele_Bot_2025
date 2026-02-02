package Features.StorageManagementSystem.AccessData.AccessBack;

import Features.StorageManagementSystem.AccessData.Access;
import Features.StorageManagementSystem.SMSCommands.SMSCommand;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class BackL2 implements BackLayers{
    static BackL2 INSTANCE = new BackL2();
    private BackL2(){}
    public static BackL2 getINSTANCE() {return INSTANCE;}

    @Override
    public void accessBack(SMSUserData userData) {
        String parentId = userData.getParentPathId();
        String specificId = userData.getSpecificId();
        String currentRoot = userData.getCurrentRootOpened();
        String userId = userData.getUserId();

//        System.out.println("\n" +
//                " ***--> access Back user shared"+
//                "\n   -> specific id : "+ userData.getSpecificId()+
//                "\n   -> current root opened : "+ userData.getCurrentRootOpened()+
//                "\n   -> Back .. "+ " parent id : " + parentId);

        // check user will back to current root opened
        if (currentRoot != null && specificId != null && specificId.equals(parentId)) {
            userData.getSMS().put("specificId", null);
            userData.getSMS().put("parentPath", "2");
            Access.access_(userId ,userData, userData.getUserSharedStorage().get(currentRoot), currentRoot);
        }
        else if (currentRoot != null && specificId != null) {
            userData.getSMS().put("parentPath", userData.pathControl().getParentId(parentId));
            BackL1.accessBack(userData,userData.pathControl().getParentId(parentId));
        }
        // check user will back to userSharedStorage roots
        else if (currentRoot != null){
            userData.getSMS().put("currentRootOpened", null);
            Access.access_(userId ,userData.getKeyboard("2"), "//userSharedStorage", "userShared");
        } else {
            SMSCommand.getINSTANCE().run(userData.getUser());
            return;
        }
        SMSDataManage.saveSMS(userId);
    }
}
