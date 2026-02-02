package Features.AddGroupFeature;

import DataManage.ActionsDTO;
import DataManage.User.USER;
import Features.Actions;

import java.util.HashMap;

public class AddGroupActions {
    static HashMap<String, Actions> AddGroupActions = new HashMap<>();
    static HashMap<String, Actions> AddGroupGroupsActions = new HashMap<>();
    static HashMap<String, Actions> AddGroupGuestActions = new HashMap<>();

    static void setAction(String actionName, Actions AddGroupAction) {
        AddGroupActions.put(actionName, AddGroupAction);
    }

    static void setAddGroupsGroupAction(String groupActionName, Actions AddGroupsGroupAction) {
        AddGroupGroupsActions.put(groupActionName, AddGroupsGroupAction);
    }

    static void setAddGroupGuestAction(String guestActionName, Actions AddGroupsGuestAction) {
        AddGroupGuestActions.put(guestActionName, AddGroupsGuestAction);
    }

    static void runAction(String AddGroupAction, USER userData) {
        if (AddGroupActions.containsKey(AddGroupAction))
            AddGroupActions.get(AddGroupAction).run(userData);
        else if (AddGroupGroupsActions.containsKey(AddGroupAction)) {
            AddGroupGroupsActions.get(AddGroupAction).run(userData);
        }
    }

    public static void setToOrigin() {
        SetAddGroupActionsPath.set();
        for (String AddGroupGroupActionName : AddGroupGroupsActions.keySet())
            ActionsDTO.setNewGroupAction(AddGroupGroupActionName, AddGroupChecker.getINSTANCE());
        for (String AddGroupActionName : AddGroupActions.keySet())
            ActionsDTO.setNewAction(AddGroupActionName, AddGroupChecker.getINSTANCE());
        for (String AddGroupGuestActionName : AddGroupGuestActions.keySet()) {
            ActionsDTO.setNewAction(AddGroupGuestActionName, AddGroupGuestActions.get(AddGroupGuestActionName));
            ActionsDTO.setNewGuestAction(AddGroupGuestActionName, AddGroupGuestActions.get(AddGroupGuestActionName));
        }
    }
}
