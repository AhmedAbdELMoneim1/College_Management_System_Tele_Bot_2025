package DataManage;

import DataManage.User.USER;
import Features.Actions;

import java.util.HashMap;

public class ActionsDTO {
    private static final HashMap<String, Actions> Actions = new HashMap<>();
    private static final HashMap<String, Actions> forceActions = new HashMap<>();
    private static final HashMap<String, Actions> guestActions = new HashMap<>();
    private static final HashMap<String, Actions> groupsActions = new HashMap<>();
    private ActionsDTO(){}

    public static void setNewAction(String actionName, Actions Action){
        Actions.put(actionName, Action);
    }
    public static void setNewGuestAction(String guestActionName, Actions guestAction){
        guestActions.put(guestActionName, guestAction);
    }
    public static void setNewGroupAction(String groupActionName, Actions groupAction){
        groupsActions.put(groupActionName, groupAction);
    }
    public static void setForceAction(String forceActionName, Actions forceAction){
        forceActions.put(forceActionName, forceAction);
    }

    public static Boolean executeGuestAction(String guestActionName, USER user) {
        if (guestActions.containsKey(guestActionName)) {
            guestActions.get(guestActionName).run(user);
            return true;
        }
        return false;
    }
    public static Boolean executeAction(String ActionName,USER user) {
        if (Actions.containsKey(ActionName)) {
            Actions.get(ActionName).run(user);
            return true;
        }
//        System.out.println("\n!! **--> in actions dto : can't find this action " + ActionName);
        return false;
    }
    public static Boolean executeForceAction(String forceActionName,USER user) {
        if (forceActions.containsKey(forceActionName)) {
            forceActions.get(forceActionName).run(user);
            return true;
        }
        return false;
    }
    public static Boolean executeGroupAction(String groupActionName, USER user) {
        if (groupsActions.containsKey(groupActionName)) {
            groupsActions.get(groupActionName).run(user);
            return true;
        }
        return false;
    }

    public static Actions getAction(String actionName){
        return Actions.get(actionName);
    }
}