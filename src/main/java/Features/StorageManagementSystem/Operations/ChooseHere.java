package Features.StorageManagementSystem.Operations;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSActions;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class ChooseHere implements SMS {
    String operation;
    private static final ChooseHere INSTANCE = new ChooseHere();
    private ChooseHere(){}
    public static ChooseHere getINSTANCE(){return INSTANCE;}

    @Override
    public void run(SMSUserData userData) {
        operation = userData.getUserSNI().get("funcData");
        userData.getSMS().put("currentLayer", "userStorage");
        userData.getUserSNI().put("funcData",null);
        SMSDataManage.saveSMS(userData.getUserId());
        UserMemoryManage.saveSNI(userData.getUserId());
        SMSActions.runActionOperation(operation, userData);
    }
}
