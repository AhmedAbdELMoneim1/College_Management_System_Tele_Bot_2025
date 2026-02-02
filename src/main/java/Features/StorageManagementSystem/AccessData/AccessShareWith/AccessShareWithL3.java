package Features.StorageManagementSystem.AccessData.AccessShareWith;

import Features.StorageManagementSystem.AccessData.AccessLayers;
import Features.StorageManagementSystem.AccessData.OperationsArrayList;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Forward;
import Features.ActionsData;

import java.util.HashMap;

public class AccessShareWithL3 implements AccessLayers {
    static AccessShareWithL3 INSTANCE = new AccessShareWithL3();
    public static AccessShareWithL3 getINSTANCE() {return INSTANCE;}
    private AccessShareWithL3(){}
    String invalidMsg = "plz chose any file/folder from current keyBoard or go to root by /sms";
    final static String SMSGroupChatId = ActionsData.SMSGroupChatId;

    @Override
    public void access(SMSUserData userData, String path) {
        String currentRootOpened = userData.getCurrentRootOpened();
        String userId = userData.getUserId();
        String pathId;
        if (currentRootOpened != null) { // check user choose root and not choose specific id yet
            String anotherUserId;
            SMSUserData anotherUserData;
            HashMap<String, String> currentRootPaths;
            if (SMSDataManage.getUsersRoots().containsKey(currentRootOpened)) {
                anotherUserId = SMSDataManage.getUsersRoots().get(currentRootOpened);

                SMSDataManage.checkUserLoaded(DataManage.User.UserMemoryManage.checkUserLoaded(anotherUserId));
                anotherUserData = SMSUserData.getUserData(anotherUserId);

                if (!AccessShareWithL1.checkAnotherUserShareWithYou(anotherUserData, userData)) return;

                currentRootPaths = anotherUserData.getUserPaths().get(userData.getUserRoot());
            } else {
                anotherUserId = SMSDataManage.getGroupsRoots().get(currentRootOpened).get("profId");
                SMSDataManage.checkUserLoaded(DataManage.User.UserMemoryManage.checkUserLoaded(anotherUserId));
                anotherUserData = SMSUserData.getUserData(anotherUserId);

                currentRootPaths = anotherUserData.getUserPaths().get(currentRootOpened);
            }

            if (!currentRootPaths.containsKey(path)) {
                Bot.sendMessage(userData.getUserId(), invalidMsg).request();
                return;
            }
            pathId = currentRootPaths.get(path);

            if (anotherUserData.getUserStorage().get(pathId).containsKey("MessageId")){
                Forward.getINSTANCE().messageId(userData.getUserId(), SMSGroupChatId, (String) anotherUserData.getUserStorage().get(pathId).get("MessageId"));
                return;
            }
            userData.getSMS().put("parentPath", pathId);
            userData.getSMS().put("specificId", pathId);
            Bot.sendMessage(userId, "\uD83D\uDCC2 Folder " + path + " is now open. Look below! \uD83D\uDC47")
                    .replyMarkup().replyKeyboard().makeButtons(anotherUserData.getKeyboard(pathId), true, anotherUserData.getUserStorage(), OperationsArrayList.get("sharedWith")).request();
            SMSDataManage.saveSMS(userId);

        } else Bot.sendMessage(userId, invalidMsg).request();
    }
}