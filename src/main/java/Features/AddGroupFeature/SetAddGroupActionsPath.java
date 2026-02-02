package Features.AddGroupFeature;

import DataManage.ActionsDTO;
import Features.AddGroupFeature.AddMembersToGroup.AddMembersList;
import Features.AddGroupFeature.AddMembersToGroup.CheckStudentLogin;
import Features.AddGroupFeature.AddMembersToGroup.Refresh;
import Features.AddGroupFeature.AddNewGroup.AddGroup;
import Features.AddGroupFeature.AddNewGroup.SaveGroup;

public class SetAddGroupActionsPath {
    static void set(){
        AddGroupActions.setAction("/add_students_to_the_group", AddMembersList.getINSTANCE());
        ActionsDTO.setNewAction("CheckStudentLogin", CheckStudentLogin.getINSTANCE());
        ActionsDTO.setNewAction("Refresh", Refresh.getINSTANCE());

        AddGroupActions.setAddGroupGuestAction("/add_group", AddGroup.getINSTANCE());
        AddGroupActions.setAddGroupGuestAction("/save_group", SaveGroup.getINSTANCE());

        AddGroupActions.setAddGroupsGroupAction("/save_group", SaveGroup.getINSTANCE());
        AddGroupActions.setAddGroupsGroupAction("/add_students_to_the_group", AddMembersList.getINSTANCE());
    }
}
