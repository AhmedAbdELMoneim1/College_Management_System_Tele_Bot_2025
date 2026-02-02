package Features.StorageManagementSystem.AccessData;

import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Forward;
import TelegramBotAPI.InlineKeyboardMarkup;

import java.util.HashMap;
import java.util.LinkedList;
import Features.ActionsData;

public class AccessLayerUserStorage implements AccessLayers {
    static AccessLayerUserStorage INSTANCE = new AccessLayerUserStorage();
    public static AccessLayerUserStorage getINSTANCE() {
        return INSTANCE;
    }
    private AccessLayerUserStorage(){}
    static String invalidPath = " not found.\n📂 If you want to return to the root, type /sms.";

    final static String SMSGroupChatId = ActionsData.SMSGroupChatId;

    public static void access_(SMSUserData userData, String pathId, String pathName) {
        HashMap<String,Object> pathData = userData.getUserStorage().get(pathId);
        if (pathData.containsKey("MessageId")){
            Forward.getINSTANCE().messageId(userData.getUserId(), SMSGroupChatId, (String) pathData.get("MessageId"));
            return;
        }
        String parentId = pathId;
        userData.getSMS().put("parentPath", parentId);
        userData.getSMS().put("currentPathId", pathId);
        if (pathId.equals("3")){
            userData.getSMS().put("currentLayer", "sharedWith");
            userData.getSMS().put("currentPathId", "3");
            Access.access_(userData.getUserId() ,userData.getKeyboard("3") ,pathName, "sharedWith");
        } else if(pathId.equals("2")) {
            userData.getSMS().put("currentLayer", "userShared");
            userData.getSMS().put("currentPathId", "2");
            Access.access_(userData.getUserId() ,userData.getKeyboard("2") ,pathName, "userShared");
        }else{
//            System.out.println(userData.getCurrentLayer());
            Bot.sendMessage(userData.getUserId(), "\uD83D\uDCC2 Folder " + pathName + " is now open. Look below! \uD83D\uDC47")
                .replyMarkup().replyKeyboard().makeButtons(userData.getKeyboard(pathId), true, userData.getUserStorage(),
                    OperationsArrayList.get((String) userData.getSMS().get("currentLayer"))).request();
        }
        SMSDataManage.saveSMS(userData.getUserId());
    }
    @Override
    public void access(SMSUserData userData, String path) {
            String pathId = userData.pathControl().getPath(path, userData.getParentPathId());
//            System.out.println(userData.getUserPaths());
//            System.out.println(userData.getParentPathId());
//            System.out.println(pathId);
        if (userData.getUserPaths().containsKey(path)){
            if(userData.getUserSharedStorage().containsKey(path)) return;
            if (pathId != null){
                access_(userData, pathId,path);
            }
            else {
                HashMap<String, String> PathData =  userData.getUserPaths().get(path);
                InlineKeyboardMarkup pathsButtons = new InlineKeyboardMarkup();
                int i = 0;
                for (String parentPathId : PathData.keySet()) {
                    String parentPathName = getRoot(userData, PathData.get(parentPathId));
                    if (i++==0) pathsButtons.nextButton(parentPathName).callback("ChoosePathButton", PathData.get(parentPathId));
                    else pathsButtons.nextButtonRow(parentPathName).callback("ChoosePathButton", PathData.get(parentPathId));
                }
                pathsButtons.nextButtonRow("cancel").callback("CancelCurrentFunc");
                Bot.sendMessage(userData.getUserId(), "\uD83D\uDD04 There are multiple paths with the same name. Please choose one.")
                        .replyMarkup().inlineKeyboard(pathsButtons).request();
            }
        }else Bot.sendMessage(userData.getUserId(),"❌ Path "+ path + invalidPath).request();
    }

    public static String getRoot(SMSUserData smsUserData, String pathId) {
        LinkedList<String> path = new LinkedList<>();
        StringBuffer path_ = new StringBuffer();
        String pathName = "";
        while (!pathName.equals("//")) {
            pathName = (String) smsUserData.getUserStorage().get(pathId).get("name");
            path.addFirst(pathName);
            pathId = (String) smsUserData.getUserStorage().get(pathId).get("PId");
        }
        for (String folderName: path)
            path_.append(folderName);
        return path_.toString();
    }
}
