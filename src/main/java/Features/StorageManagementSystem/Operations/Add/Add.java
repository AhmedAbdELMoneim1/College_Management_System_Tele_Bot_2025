package Features.StorageManagementSystem.Operations.Add;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class Add implements SMSAdd {
    private static final Add INSTANCE = new Add();
    private Add(){
        choice.add(file);
        choice.add(folder);
    };
    public static Add getInstance() {return INSTANCE;}

    @Override
    public void run(SMSUserData userData) {
        if (!userData.getParentPathId().equals("0") &&
                userData.getCurrentLayer().equals("userStorage") &&
                userData.getUserStorage().containsKey(userData.getParentPathId())){
            userData.getUserSNI().put("currentFunc", "AddFileOrFolder");
            UserMemoryManage.saveSNI(userData.getUserId());
            bot.sendMessage(userData.getUserId(), "choose file or folder")
                    .replyMarkup()
                    .replyKeyboard()
                    .makeButtons(choice,false, null)
                    .request();
        } else bot.sendMessage(userData.getUserId(), "You can't add in this folder").request();
    }
}
