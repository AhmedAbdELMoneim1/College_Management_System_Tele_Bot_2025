package DataManage;

import Features.AddGroupFeature.AddGroupActions;
import Features.AddUserByAdmin.SetAddUserByAdminActions;
import Features.Assignment.AssignmentActions;
import Features.Commands.SetCommandsActions;
import Features.Login.LoginActionsManage.LoginActions;
import Features.StorageManagementSystem.SMSActions;


public class SetFeaturesActionsPath {
    public static void set(){
        SetCommandsActions.setToOrigin();
        LoginActions.setToOrigin();
        SetAddUserByAdminActions.setToOrigin();
        AssignmentActions.setToOrigin();
        AddGroupActions.setToOrigin();
        SMSActions.setToOrigin();


    }
}
