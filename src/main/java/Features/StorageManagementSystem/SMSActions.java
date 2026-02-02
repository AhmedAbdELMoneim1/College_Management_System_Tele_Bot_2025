package Features.StorageManagementSystem;

import DataManage.ActionsDTO;
import Features.Actions;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;

public class SMSActions {
    static HashMap<String, SMS> SMSActions = new HashMap<>();
    static HashMap<String, Actions> SMSGuestActions = new HashMap<>();
    static HashMap<String, SMS> SMSOperationsActions = new HashMap<>();

    static void setAction(String actionName, SMS SMSAction){
        SMSActions.put(actionName, SMSAction);
    }
    static void setSMSOperationsAction(String operationText, SMS operationAction){
        SMSOperationsActions.put(operationText, operationAction);
    }
    static void setGuestAction(String guestActionName, Actions SMSGuestAction){
        SMSGuestActions.put(guestActionName, SMSGuestAction);
    }

    static boolean isOperationsActions(String messageText){
        return SMSOperationsActions.containsKey(messageText);
    }

    SMSActions() {SetSMSActionsPath.set();}

    static void runAction(String SMSAction, SMSUserData smsUserData) {
        if (SMSActions.containsKey(SMSAction))
            SMSActions.get(SMSAction).run(smsUserData);
    }
    public static void runActionOperation(String SMSAction, SMSUserData smsUserData) {
        if (SMSOperationsActions.containsKey(SMSAction)) 
            SMSOperationsActions.get(SMSAction).run(smsUserData);
    }

    public static void setToOrigin(){
        SetSMSActionsPath.set();

        for (String smsAction: SMSActions.keySet())
            ActionsDTO.setNewAction(smsAction, SMSChecker.getINSTANCE());
        for (String smsGuestAction: SMSGuestActions.keySet()) {
            ActionsDTO.setNewGuestAction(smsGuestAction, SMSGuestActions.get(smsGuestAction));
            ActionsDTO.setNewAction(smsGuestAction, SMSGuestActions.get(smsGuestAction));
        }
    }
}
