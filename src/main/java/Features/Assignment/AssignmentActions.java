package Features.Assignment;

import DataManage.ActionsDTO;
import DataManage.User.USER;
import Features.Actions;

import java.util.HashMap;

public class AssignmentActions {
    static HashMap<String, Actions> AssignmentActions = new HashMap<>();
    static HashMap<String, Actions> AssignmentGroupActions = new HashMap<>();

    static void setAction(String actionName, Actions AssignmentAction) {
        AssignmentActions.put(actionName, AssignmentAction);
    }

    static void setAssignmentGroupAction(String groupActionName, Actions AssignmentGroupAction) {
        AssignmentGroupActions.put(groupActionName, AssignmentGroupAction);
    }

    static void runAction(String AssignmentAction, USER user) {
        if (AssignmentActions.containsKey(AssignmentAction)) {
            AssignmentActions.get(AssignmentAction).run(user);
        }else if (AssignmentGroupActions.containsKey(AssignmentAction)) {
            AssignmentGroupActions.get(AssignmentAction).run(user);
        }
    }

    public static void setToOrigin() {
        SetAssignmentActionsPath.set();
        for (String AssignmentAction : AssignmentActions.keySet())
            ActionsDTO.setNewAction(AssignmentAction, AssignmentChecker.getINSTANCE());
        for (String AssignmentGroupAction : AssignmentGroupActions.keySet())
            ActionsDTO.setNewAction(AssignmentGroupAction, AssignmentChecker.getINSTANCE());
    }
}
