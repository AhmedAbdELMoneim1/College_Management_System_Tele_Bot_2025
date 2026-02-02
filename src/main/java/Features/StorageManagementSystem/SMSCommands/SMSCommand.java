package Features.StorageManagementSystem.SMSCommands;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.MenuButtonCommands;

public class SMSCommand implements Actions {
    private static final String SMSCommandMessage = "\uD83D\uDCC2 Your root directory is open. Look below! \uD83D\uDC47";
    private static final String SMSGetRootName = """
          💡 To Use This Feature: \s
         
          📝 You must set your **root name. \s
            - This name will be visible to anyone you share files or folders with. \s
            - It helps others recognize the source of the shared content. \s

          ✨ Set your root name (in english and less than 25 letters) now to get started! \s
          """;

    static SMSCommand INSTANCE = new SMSCommand();

    public static SMSCommand getINSTANCE() {return INSTANCE;}

    public SMSCommand(){}
    static {
        MenuButtonCommands.getINSTANCE().installNewCommand("sms","Storage Management System to need more info pres /sms_info",
                "default");
    }

    private void runGuest(USER user){
        user.getSNI().put("currentFunc", "CheckRootName");
        UserMemoryManage.saveSNI(user.getUserId());
        SMSInfo.getINSTANCE().run(user);
        bot.sendMessage(user.getUserId(), SMSGetRootName).request();
    }

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        if(user.isNewerUser()){
            bot.sendMessage(userId, "\uD83D\uDD12 You need to /login first to use this feature.").request();
            return;
        }
        if (!user.isFeatureCreated("SMS")) {
            runGuest(user);
            return;
        }
        SMSUserData currentUser = reset(user);
        bot.sendMessage(userId, SMSCommandMessage).replyMarkup()
                .replyKeyboard().makeButtons(currentUser.getKeyboard("0"), false,currentUser.getUserStorage(),null).request();
    }

    public SMSUserData reset(USER user){
        String userId = user.getUserId();
        SMSDataManage.checkUserLoaded(user);
        SMSUserData currentUser = SMSUserData.getUserData(userId);
        currentUser.getUserSNI().put("currentFunc", null);
        currentUser.getUserSNI().put("funcData", null);
        currentUser.getSMS().put("currentLayer", "userStorage");
        currentUser.getSMS().put("specificId", null);
        currentUser.getSMS().put("parentPath", "0");
        currentUser.getSMS().put("currentRootOpened", null);
        SMSDataManage.saveSMS(userId);
        return currentUser;
    }
}
