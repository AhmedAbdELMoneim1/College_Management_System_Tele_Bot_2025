package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;

import java.util.HashMap;

public class AssignmentChecker implements Actions {
    String userId, messageText;
    static HashMap<String, Object> userData;
    static HashMap<String, HashMap<String,Object>> userAssignments;
    static HashMap<String, HashMap<String,Object>> userGroupsIds;
    private AssignmentChecker(){}
    static AssignmentChecker INSTANCE = new AssignmentChecker();
    public static AssignmentChecker getINSTANCE() { return INSTANCE;}

    @Override
    public void run(USER user) {
        CallbackDTO callback = user.getLastCallbackData();
        userId = user.getUserId();
        userData = user.getUserData();

        if (user.getSNI().containsKey("assignments"))
            if(!userData.containsKey("assignments")){
                userAssignments = DataOperations.getInstance().loadUserData(userId, "assignments");
                userData.put("assignments", userAssignments);
            }
        if(user.getSNI().containsKey("groups_ids"))
            if (!userData.containsKey("groups_ids")) {
                userGroupsIds = DataOperations.getInstance().loadUserData(userId, "groups_ids");
                userData.put("groups_ids", userGroupsIds);
            }
        if (!user.lastUpdateIsMsg())
            AssignmentActions.runAction((String) callback.getCallBackData().getFirst(), user);
        else if (user.getSNI().get("currentFunc") != null)
                AssignmentActions.runAction(user.getSNI().get("currentFunc"), user);
        else AssignmentActions.runAction(user.getLastMessageData().getText(), user);
    }
}
