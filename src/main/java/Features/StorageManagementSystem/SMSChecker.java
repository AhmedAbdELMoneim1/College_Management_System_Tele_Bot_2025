package Features.StorageManagementSystem;

import DataManage.User.USER;
import Features.Actions;
import Features.StorageManagementSystem.AccessData.Access;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class SMSChecker implements Actions {

    private SMSChecker(){}
    static SMSChecker INSTANCE = new SMSChecker();
    public static SMSChecker getINSTANCE() { return INSTANCE;}

    @Override
    public void run(USER user) {
//        System.out.println("**---> in sms checker");

        SMSUserData smsUserData = SMSDataManage.checkUserLoaded(user);
        smsUserData.update();
        CheckGroups.check(smsUserData);

        if (user.getSNI().get("currentFunc") != null) {
            SMSActions.runAction(user.getSNI().get("currentFunc"),smsUserData);
            return;
        }

        String messageText = user.getLastMessageData().getText();

        if(messageText.length() < 50) {
            if (messageText.startsWith("//"))
                Access.accessLayer(smsUserData.getCurrentLayer(),messageText,smsUserData);
            else if (SMSActions.isOperationsActions(messageText)){
                SMSActions.runActionOperation(messageText,smsUserData);
            }
        }
    }
}
