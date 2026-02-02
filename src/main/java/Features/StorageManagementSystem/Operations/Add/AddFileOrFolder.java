package Features.StorageManagementSystem.Operations.Add;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class AddFileOrFolder implements SMSAdd {
    private static final AddFileOrFolder INSTANCE = new AddFileOrFolder();
    private AddFileOrFolder(){}
    public static AddFileOrFolder getInstance(){return INSTANCE;}

    @Override
    public void run(SMSUserData userData) {
        if(choice.contains(userData.getUser().getLastMessageData().getText())){
            userData.getUserSNI().put("currentFunc", userData.getUser().getLastMessageData().getText());
            UserMemoryManage.saveSNI(userData.getUserId());
            bot.sendMessage(userData.getUserId(), "Please enter its name: "+ nameSpecs).request();
        } else bot.sendMessage(userData.getUserId(), "please select file or folder \n or/cancel").request();
    }
}
