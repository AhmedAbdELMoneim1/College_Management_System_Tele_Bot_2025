package Features.StorageManagementSystem.AccessData.AccessShareWith;

import Features.StorageManagementSystem.AccessData.Access;
import Features.StorageManagementSystem.AccessData.AccessLayers;
import Features.StorageManagementSystem.SMSCommands.SMSCommand;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Forward;
import Features.ActionsData;

public class AccessShareWithL1 implements AccessLayers {
    static AccessShareWithL1 INSTANCE = new AccessShareWithL1();
    public static AccessShareWithL1 getINSTANCE() {return INSTANCE;}
    private AccessShareWithL1(){}
    String invalidMsg = "plz chose any file/folder from current keyBoard or go to root by /sms";
    final static String SMSGroupChatId = ActionsData.SMSGroupChatId;

    public static Boolean checkAnotherUserShareWithYou(SMSUserData anotherUserData, SMSUserData userData){
        if (!anotherUserData.getUserSharedStorage().containsKey(userData.getUserRoot())) {
            Bot.sendMessage(userData.getUserId(), "this user stop share with you").request();
            userData.getKeyboard("3").remove(anotherUserData.getUserRoot());
            SMSDataManage.saveUserStorage(userData.getUserId());
            SMSCommand.getINSTANCE().run(userData.getUser());
            return false;
        } return true;
    }

    @Override
    public  void access(SMSUserData userData, String path) {
        String userId = userData.getUserId();
        String parentId = userData.getParentPathId();

//        System.out.println(
//                "\n ***--> access user shared"+
//                "\n   -> specific id : "+ userData.getSpecificId()+
//                "\n   -> user root : "+ userData.getUserRoot()+
//                "\n   -> current root opened : "+ userData.getCurrentRootOpened()+
//                "\n   -> path : "+ path+ " parent id : " + parentId
//        );

        if (userData.getSpecificId() != null) {
            String anotherUserId, currentRootOpened = userData.getCurrentRootOpened();
            SMSUserData anotherUserData;

            if (SMSDataManage.getUsersRoots().containsKey(currentRootOpened)) {
                anotherUserId = SMSDataManage.getUsersRoots().get(currentRootOpened);

                SMSDataManage.checkUserLoaded(DataManage.User.UserMemoryManage.checkUserLoaded(anotherUserId));
                anotherUserData = SMSUserData.getUserData(anotherUserId);

                if (!checkAnotherUserShareWithYou(anotherUserData, userData)) return;
                if (!anotherUserData.getUserSharedStorage().get(userData.getUserRoot()).contains(userData.getSpecificId())){
                    Bot.sendMessage(userId,
                            anotherUserData.getUserRoot() + " stop share this folder " + anotherUserData.getUserStorage().get(userData.getSpecificId()).get("name") + " with you").request();
                    return;
                }
            }else {
                anotherUserId = SMSDataManage.getGroupsRoots().get(currentRootOpened).get("profId");
                SMSDataManage.checkUserLoaded(DataManage.User.UserMemoryManage.checkUserLoaded(anotherUserId));
                anotherUserData = SMSUserData.getUserData(anotherUserId);
            }
            if (anotherUserData.getUserPaths().containsKey(path)) {
                String pathId = anotherUserData.pathControl().getPath(path, parentId);
                if (pathId == null || !anotherUserData.pathControl().checkIdInParentId(parentId ,pathId))
                    Bot.sendMessage(userId, invalidMsg).request();
                else {
                    if (anotherUserData.getUserStorage().get(pathId).containsKey("MessageId")){
                        Forward.getINSTANCE().messageId(userData.getUserId(), SMSGroupChatId, (String) anotherUserData.getUserStorage().get(pathId).get("MessageId"));
                        return;
                    }
                    userData.getSMS().put("parentPath", pathId);
                    userData.getSMS().put("currentPathId", pathId);
                    Access.access_(userId ,anotherUserData, anotherUserData.getKeyboard(pathId), path);
                    SMSDataManage.saveSMS(userId);
                }
            } else Bot.sendMessage(userId, invalidMsg).request();
        } else AccessShareWithL2.getINSTANCE().access(userData, path);
    }
}
