package Features.Login.LoginActionsManage;

import DataManage.ActionsDTO;
import DataManage.User.USER;
import Features.Actions;

import java.util.HashMap;

public class LoginActions {
    static HashMap<String, Actions> LoginActions = new HashMap<>();
    static HashMap<String, Actions> LoginGuestActions = new HashMap<>();
    static void setAction(String actionName, Actions loginAction) {
        LoginActions.put(actionName, loginAction);
    }

    static void setGuestAction(String loginGuestActionName, Actions loginGuestAction) {
        LoginGuestActions.put(loginGuestActionName, loginGuestAction);
    }

    static void runAction(String loginAction, USER user) {
        if (LoginActions.containsKey(loginAction))
            LoginActions.get(loginAction).run(user);
    }

    public static void setToOrigin() {
        SetLoginActionsPath.set();
        for (String loginActionName : LoginActions.keySet())
            ActionsDTO.setNewAction(loginActionName, LoginChecker.getINSTANCE());
        for (String loginGuestActionName : LoginGuestActions.keySet()) {
            ActionsDTO.setNewAction(loginGuestActionName, LoginGuestActions.get(loginGuestActionName));
            ActionsDTO.setNewGuestAction(loginGuestActionName, LoginGuestActions.get(loginGuestActionName));
        }
    }
}


