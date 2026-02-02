package Features.Login.LoginActionsManage;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;

public class LoginChecker implements Actions {
    private LoginChecker(){}
    static LoginChecker INSTANCE = new LoginChecker();
    public static LoginChecker getINSTANCE() { return INSTANCE;}

    @Override
    public void run(USER user) {
        Boolean isMsg = user.lastUpdateIsMsg();
        String userId = user.getUserId();

        if (!isMsg)
            if (UserMemoryManage.isActiveUser(userId))
                bot.editMessage(userId, "You are Logged In", user.getLastCallbackData().getMessageId()).request();
            else LoginActions.runAction((String) user.getLastCallbackData().getCallBackData().getFirst(), user);
        else if (user.getSNI().get("currentFunc") != null)
            LoginActions.runAction(user.getSNI().get("currentFunc"), user);
        else LoginActions.runAction(user.getLastMessageData().getText(), user);
    }
}
