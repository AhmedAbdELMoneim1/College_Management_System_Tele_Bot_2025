package Features.StorageManagementSystem.AccessData;

import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Forward;
import Features.ActionsData;
import java.util.HashMap;

public class AccessLayerUserSharedFiles implements AccessLayers {
    String invalidMsg = "plz chose any file/folder from current keyBoard or go to root by /sms";
    static AccessLayerUserSharedFiles INSTANCE = new AccessLayerUserSharedFiles();
    public static AccessLayerUserSharedFiles getINSTANCE() { return INSTANCE;}
    private AccessLayerUserSharedFiles() {}
    final static String SMSGroupChatId = ActionsData.SMSGroupChatId;

    @Override
    public void access(SMSUserData userData, String path) {
        String userId = userData.getUserId();
        String parentId = userData.getParentPathId();

        // in three steps parent will be :
        // "2" -> return usersRoots that user with them
        // specific id -> folder that user share it : hint -> will back to userSharedRoot
        // normal access and back -> just when user chose a specific id

//        System.out.println(
//                "\n ***--> access user shared"+
//                "\n   -> specific id : "+ userData.getSpecificId()+
//                "\n   -> current root opened : "+ userData.getCurrentRootOpened()+
//                "\n   -> path : "+ path+ " parent id : " + parentId);

        // check in normal access
        if (userData.getSpecificId() != null) {
            if (userData.getUserPaths().containsKey(path)) {
                String pathId = userData.pathControl().getPath(path, parentId);
                if (pathId == null || !userData.pathControl().checkIdInCurrentParent(pathId))
                    Bot.sendMessage(userData.getUserId(), invalidMsg).request();
                else AccessLayerUserStorage.access_(userData, pathId, path);
            } else Bot.sendMessage(userData.getUserId(), invalidMsg).request();
        }
        // check in folder "userSharedStorage" usersRoots that user with them
        else if (userData.getCurrentRootOpened() == null && // user don't choose root yet
                userData.getUserSharedStorage().containsKey(path)) { // check user choose a root in his shared roots
            userData.getSMS().put("currentRootOpened", path); // save the root that he selected to don't go here again
            userData.getSMS().put("parentPath", "2"); // make default accessBack in "2" same to "0" in normal
            userData.getUserSharedStorage().get(path)
                    .removeIf(file -> !userData.getUserStorage().containsKey(file)); // hassan edit :)
            Access.access_(userId ,userData, userData.getUserSharedStorage().get(path), path);
            SMSDataManage.saveSMS(userId);
            SMSDataManage.saveYourSharedFolder(userId);
        }
        // check if user select specific id --> Note that when to accessBack to this Specific id will return current
        else if (userData.getCurrentRootOpened() != null) { // check user choose root and not choose specific id yet
            String currentRootOpened = userData.getCurrentRootOpened();
            String pathId;
            HashMap<String, String> currentRootPaths = userData.getUserPaths().get(currentRootOpened);
            if (!currentRootPaths.containsKey(path)) {
                Bot.sendMessage(userData.getUserId(), invalidMsg).request();
                return;
            }
            pathId = currentRootPaths.get(path);
            if (userData.getUserStorage().get(pathId).containsKey("MessageId")){
                Forward.getINSTANCE().messageId(userData.getUserId(), SMSGroupChatId, (String) userData.getUserStorage().get(pathId).get("MessageId"));
                return;
            }
            userData.getSMS().put("parentPath", pathId);
            userData.getSMS().put("specificId", pathId);
            Access.access_(userId ,userData, userData.getKeyboard(pathId), path);
            SMSDataManage.saveSMS(userData.getUserId());
        } else Bot.sendMessage(userData.getUserId(), invalidMsg).request();
    }
}
