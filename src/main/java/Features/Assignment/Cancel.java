package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.User.USER;
import Features.Actions;
import Features.Commands.Cancel.CancelCurrentFunc;

import java.util.ArrayList;
import java.util.HashMap;

public class Cancel implements Actions {
    HashMap<String, HashMap<String, Object>> userAssignments, userGroupsIds;
    HashMap<String, Object> userData;
    ArrayList<String> titles, assignmentsGroupsIds;
    String userId, title;

    static Cancel INSTANCE;
    static {
        INSTANCE = new Cancel();
        CancelCurrentFunc.addSpecialAction("Cancel", INSTANCE);
    }
    private Cancel(){}
    public static Cancel getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        userId = user.getUserId();
        title = user.getSNI().get("funcData");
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
        userAssignments = (HashMap<String, HashMap<String, Object>>) user.getUserData().get("assignments");
        if(user.getSNI().get("currentFunc") != null && (user.getSNI().get("currentFunc").equals("File") || user.getSNI().get("currentFunc").equals("Deadline"))){
            userAssignments.remove(title);
            titles = (ArrayList<String>) userAssignments.get("data").get("titles");
            if (titles != null && !titles.isEmpty()) titles.remove(title);
            assignmentsGroupsIds = (ArrayList<String>) userAssignments.get("data").get("assignmentsGroupsIds");
            if (assignmentsGroupsIds != null && !assignmentsGroupsIds.isEmpty()) assignmentsGroupsIds.removeLast();
        }
        DataOperations.getInstance().saveUserData(userId, "sni", user.getSNI());
        DataOperations.getInstance().saveUserData(userId, "assignments", userAssignments);
    }
}
