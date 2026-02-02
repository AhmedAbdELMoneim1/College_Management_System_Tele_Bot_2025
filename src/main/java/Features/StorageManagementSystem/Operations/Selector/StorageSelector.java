package Features.StorageManagementSystem.Operations.Selector;

import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSActions;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashSet;

public class StorageSelector implements SMS {
    private static final StorageSelector INSTANCE = new StorageSelector();
    private StorageSelector(){}
    public static StorageSelector getInstance(){return INSTANCE;}
    private static final HashSet<String> operations = new HashSet<>();
    public static void setOperation(String operationName) {operations.add(operationName);}

    @Override
    public void run(SMSUserData userData) {
        String messageText = userData.getUser().getLastMessageData().getText();
        if (messageText.equals("Done Selection")){
            if (userData.getSelector().isEmpty()) {
                bot.sendMessage(userData.getUserId(), "Please select a file/folder \n or you can /cancel").request();
                return;
            }
            userData.getUserSNI().put("currentFunc", null);
            if (operations.contains(userData.getUserSNI().get("funcData"))) {
                userData.getSMS().put("currentLayer", "chosePath");
                AccessLayerUserStorage.access_(userData, "1", "//");
            }else {
                SMSActions.runActionOperation(userData.getUser().getSNI().get("funcData"), userData);
            }
            SMSDataManage.saveSMS(userData.getUserId());
            return;
        }
        if (userData.getUserPaths().containsKey(messageText) &&
                userData.getUserPaths().get(messageText).containsKey(userData.getParentPathId())){
            String fileId = userData.getUserPaths().get(messageText).get(userData.getParentPathId());
            addToSelector(userData, messageText, fileId);
            SMSDataManage.saveSMS(userData.getUserId());
        }else bot.sendMessage(userData.getUserId(), "Please choose file or folder from buttons \uD83D\uDC47\uD83C\uDFFC \n or /cancel").request();
    }

    private void addToSelector(SMSUserData userData, String fileName,  String fileId){
        if (userData.getSelector().contains(fileId)) {
            userData.getSelector().remove(fileId);
            bot.sendMessage(userData.getUserId(), fileName+" was deselected").request();
        } else {
            userData.getSelector().add(fileId);
            bot.sendMessage(userData.getUserId(), fileName + " was selected").request();
        }
    }
}
