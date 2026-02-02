package Features.StorageManagementSystem.SMSCommands;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import Features.StorageManagementSystem.SMSDataManage.CreateNewUserDataSMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class CheckRootName implements Actions {
    private static final String acceptMsg = """
            ✅ You now have a root for your storage!
            📂 This enables you to share your files and folders seamlessly. 🚀
            """;
    private static final String rejectMsg = """
                        ⚠️ Invalid Input: \s
                             - Your root name cannot contain non-English letters or spaces. \s
                             - Maximum length: -> 26 characters <-. \s
            
                        🔄 Please try again! or /cancel \s
                        """;
    @Override
    public void run(USER user){
        String userId, messageText;
        SMSUserData currentUser;
        userId = user.getUserId();
        messageText = user.getLastMessageData().getText();
        if(messageText.matches("^[a-zA-Z0-9]+$") && messageText.length() <= 25 && !messageText.isEmpty()){
            if(!SMSDataManage.getUsersRoots().containsKey("//" + messageText)) {
                currentUser = CreateNewUserDataSMS.create(user,"//" + messageText);
                currentUser.getUserSNI().put("SMS", "added");
                currentUser.getUserSNI().put("currentFunc", null);
                bot.sendMessage(userId, acceptMsg).replyMarkup()
                        .replyKeyboard().makeButtons(currentUser.getKeyboard("0"), false, currentUser.getUserStorage(),null).request();
                SMSDataManage.getUsersRoots().put("//" + messageText, userId);
                UserMemoryManage.saveSNI(userId);
                SMSDataManage.saveSMSUsersRoots();
            } else bot.sendMessage(userId, "⚠\uFE0F This root name is already taken. Please write a different one.").request();
        } else bot.sendMessage(userId, rejectMsg).request();
    }
}
