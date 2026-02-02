package Features.StorageManagementSystem.Operations.Selector;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.OperationsArrayList;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;
import java.util.HashSet;
import java.util.function.Consumer;

public class Selector implements SMS {
    private static final Selector INSTANCE = new Selector();
    private Selector(){
        functions.put("userStorage", this::userStorage);
        functions.put("userShared", this::sharedStorage);
        functions.put("sharedWith", this::sharedWith);
    }
    public static Selector getINSTANCE(){return INSTANCE;}
    private final String folderIsEmpty= "This folder is empty";
    private String messageText;
    String selectorText;
    private HashMap<String, Consumer<SMSUserData>>  functions = new HashMap<>();

    @Override
    public void run(SMSUserData userData) {
        messageText = userData.getUser().getLastMessageData().getText();
        selectorText = "choose the file/folders you want to "+messageText +"\n or you can /cancel";
        if (!userData.getParentPathId().equals("0") && userData.getUserSNI().get("funcData") == null){
            userData.getSMS().put("selector", new HashSet<>());
            functions.get(userData.getSMS().get("currentLayer")).accept(userData);
        }
    }

    private void userStorage (SMSUserData userData){
        if (userData.getKeyboard(userData.getParentPathId()).isEmpty()) {
            bot.sendMessage(userData.getUserId(), "This folder is empty").request();
            return;
        }
        userData.getUserSNI().put("currentFunc", "StorageSelector");
        setAndSave(userData);
        bot.sendMessage(userData.getUserId(), selectorText)
                .replyMarkup()
                .replyKeyboard()
                .makeButtons(userData.getKeyboard(userData.getParentPathId()),
                        false,
                        userData.getUserStorage(),
                        OperationsArrayList.get("doneSelection")).request();

    }

    private void sharedStorage (SMSUserData userData){
        if (!messageText.equals("delete")) return;
        if (userData.getCurrentRootOpened() == null) {
            if (userData.getKeyboard("2").isEmpty()) {
                bot.sendMessage(userData.getUserId(), folderIsEmpty).request();
                return;
            } bot.sendMessage(userData.getUserId(), selectorText)
                    .replyMarkup()
                    .replyKeyboard()
                    .makeButtons(userData.getKeyboard("2"),
                            false,
                            OperationsArrayList.get("doneSelection")).request();
        } else {
            if (userData.getUserSharedStorage().get(userData.getCurrentRootOpened()).isEmpty()) {
                bot.sendMessage(userData.getUserId(), folderIsEmpty).request();
                return;
            }
            bot.sendMessage(userData.getUserId(), selectorText)
                    .replyMarkup()
                    .replyKeyboard()
                    .makeButtons(userData.getUserSharedStorage().get(userData.getCurrentRootOpened()),
                            false,
                            userData.getUserStorage(),
                            OperationsArrayList.get("doneSelection")).request();
        }
        userData.getUserSNI().put("currentFunc", "ShareSelector");
        setAndSave(userData);
    }

    private void sharedWith(SMSUserData userData){
        bot.sendMessage(userData.getUserId(), "You can't "+messageText+ " here").request();
    }

    private void setAndSave(SMSUserData userData){
        userData.getUserSNI().put("funcData", messageText+"Action");
        UserMemoryManage.saveSNI(userData.getUserId());
        SMSDataManage.saveSMS(userData.getUserId());
    }
}
