package Features.StorageManagementSystem.Operations.Add;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class AddFileS1 implements SMSAdd {
    private static final AddFileS1 INSTANCE = new AddFileS1();
    private AddFileS1(){}
    public static AddFileS1 getInstance(){return INSTANCE;}

    @Override
    public void run(SMSUserData userData) {
        String messageText = userData.getUser().getLastMessageData().getText();
        if(messageText.matches(nameRegex) ){
            messageText = "//"+messageText;
            if(!userData.getUserPaths().containsKey(messageText) ||
                    !userData.getUserPaths().get(messageText).containsKey(userData.getParentPathId())){
                userData.getUserSNI().put("currentFunc", "AddFileS2");
                userData.getUserSNI().put("funcData", messageText);
                UserMemoryManage.saveSNI(userData.getUserId());
                bot.sendMessage(userData.getUserId(), "please upload your file").request();
            } else bot.sendMessage(userData.getUserId(), alreadyExists);
        } else bot.sendMessage(userData.getUserId(), "⚠\uFE0F Invalid Input: "+nameSpecs).request();
    }
}
