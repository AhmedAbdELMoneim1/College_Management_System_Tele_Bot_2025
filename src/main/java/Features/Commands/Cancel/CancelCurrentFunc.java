package Features.Commands.Cancel;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import Features.StorageManagementSystem.SMSCommands.SMSCommand;

import java.util.HashMap;

public class CancelCurrentFunc implements Actions {
    static CancelCurrentFunc INSTANCE = new CancelCurrentFunc();
    private CancelCurrentFunc(){}
    public static CancelCurrentFunc getINSTANCE() { return INSTANCE; }

    private static final HashMap<String, Actions> SPECIAL_ACTIONS = new HashMap<>();

    public static void addSpecialAction(String actionName,  Actions action){
        SPECIAL_ACTIONS.put(actionName, action);
    }

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        Boolean isMsg = user.lastUpdateIsMsg();

        String specialFunc = user.getSNI().get("specialFunc");
        if (specialFunc != null && SPECIAL_ACTIONS.containsKey(specialFunc))
            SPECIAL_ACTIONS.get(specialFunc).run(user);

        if (!isMsg) bot.editMessage(userId, "❌ Canceled.",user.getLastCallbackData().getMessageId()).request();
        else bot.sendMessage(userId,"❌ The current function has been canceled.").request();

        user.getSNI().put("currentFunc", null);
        user.getSNI().put("specialFunc", null);
        user.getSNI().put("funcData", null);
        UserMemoryManage.saveSNI(userId);

        if (data.getActiveUsers().get(userId).containsKey("SMS"))
            SMSCommand.getINSTANCE().run(user);

    }
}
