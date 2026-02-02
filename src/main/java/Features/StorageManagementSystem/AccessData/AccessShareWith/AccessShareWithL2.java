package Features.StorageManagementSystem.AccessData.AccessShareWith;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.AddGroupFeature.AddGroupChecker;
import Features.StorageManagementSystem.AccessData.AccessLayers;
import Features.StorageManagementSystem.AccessData.OperationsArrayList;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;
import java.util.LinkedList;

public class AccessShareWithL2 implements AccessLayers {
    static String invalidMsg = "plz chose any file/folder from current keyBoard or go to root by /sms";
    static String invalidGroupAccess = "\uD83D\uDEAB Access denied. You’re not in this group to access the shared root.";
    static AccessShareWithL2 INSTANCE = new AccessShareWithL2();
    public static AccessShareWithL2 getINSTANCE() {return INSTANCE;}
    private AccessShareWithL2(){}

    @Override
    public  void access(SMSUserData userData, String path) {
        String userId = userData.getUserId();
        String currentRootOpened = userData.getCurrentRootOpened();
        if (currentRootOpened == null){  // user don't choose root yet
            if (SMSDataManage.getUsersRoots().containsKey(path)) {
                String anotherUserId = SMSDataManage.getUsersRoots().get(path);
                SMSUserData anotherSMSUserData = SMSUserData.getUserData(anotherUserId);
                if (AccessShareWithL1.checkAnotherUserShareWithYou(anotherSMSUserData, userData)) {
                    LinkedList<String> FolderSharedWithUser =
                            anotherSMSUserData.getUserSharedStorage().get(userData.getUserRoot());
                    userData.getSMS().put("currentRootOpened", path); // save the root that he selected to don't go here again
                    userData.getSMS().put("parentPath", "3"); // make default accessBack in "2" same to "0" in normal
                    Bot.sendMessage(userId, "\uD83D\uDCC2 Folder " + path + " is now open. Look below! \uD83D\uDC47")
                            .replyMarkup().replyKeyboard().makeButtons(FolderSharedWithUser, true, anotherSMSUserData.getUserStorage(), OperationsArrayList.get("sharedWith")).request();
                    SMSDataManage.saveSMS(userData.getUserId());
                }
            } else if (SMSDataManage.getGroupsRoots().containsKey(path)){
                USER user = userData.getUser();
                String anotherUserId = SMSDataManage.getGroupsRoots().get(path).get("profId");
                String groupId = SMSDataManage.getGroupsRoots().get(path).get("id");
                USER anotherUser = UserMemoryManage.checkUserLoaded(anotherUserId);

                if (!AddGroupChecker.checkGroupsIds(user)) {
                    Bot.sendMessage(userId, invalidGroupAccess).request();
                    return;
                }
                HashMap<String, HashMap<String, Object>> userGroupsIds = (HashMap<String, HashMap<String, Object>>) user.getUserData().get("groups_ids");
                if (!userGroupsIds.containsKey(groupId)) {
                    Bot.sendMessage(userId, invalidGroupAccess).request();
                    return;
                }
                if (anotherUser.isFeatureCreated("SMS")){
                    SMSUserData anotherSMSUserData = SMSDataManage.checkUserLoaded(anotherUser);
                    LinkedList<String> FolderSharedWithUser = anotherSMSUserData.getUserSharedStorage().get(path);
                    userData.getSMS().put("currentRootOpened", path); // save the root that he selected to don't go here again
                    userData.getSMS().put("parentPath", "3"); // make default accessBack in "2" same to "0" in normal
                    Bot.sendMessage(userId, "\uD83D\uDCC2 Folder " + path + " is now open. Look below! \uD83D\uDC47")
                            .replyMarkup().replyKeyboard().makeButtons(FolderSharedWithUser, true, anotherSMSUserData.getUserStorage(), OperationsArrayList.get("sharedWith")).request();
                    SMSDataManage.saveSMS(userData.getUserId());
                } else Bot.sendMessage(userId, "⚠\uFE0F  This group owner hasn’t added the SMS feature. Please contact them to activate it.").request();
            } else Bot.sendMessage(userId, invalidMsg).request();
        } else AccessShareWithL3.getINSTANCE().access(userData, path);
    }
}
