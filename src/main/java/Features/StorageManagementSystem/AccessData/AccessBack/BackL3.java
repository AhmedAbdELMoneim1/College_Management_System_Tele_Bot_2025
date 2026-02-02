package Features.StorageManagementSystem.AccessData.AccessBack;

import Features.StorageManagementSystem.AccessData.Access;
import Features.StorageManagementSystem.AccessData.AccessShareWith.AccessShareWithL1;
import Features.StorageManagementSystem.SMSCommands.SMSCommand;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.LinkedList;

public class BackL3 implements BackLayers{
    static BackL3 INSTANCE = new BackL3();
    private BackL3(){}
    public static BackL3 getINSTANCE() {return INSTANCE;}

    @Override
    public void accessBack(SMSUserData userData) {
        String parentId = userData.getParentPathId();
        String specificId = userData.getSpecificId();
        String currentRoot = userData.getCurrentRootOpened();
        String userId = userData.getUserId();
        String userRoot;
//        System.out.println(
//                "\n ***--> access Back user shared"+
//                "\n   -> specific id : "+ userData.getSpecificId()+
//                "\n   -> current root opened : "+ userData.getCurrentRootOpened()+
//                "\n   -> Back .. "+ " parent id : " + parentId);

        // check user will back to current root opened
        if (currentRoot != null && specificId != null) {

            String anotherUserId;
            SMSUserData anotherUserData;

//            System.out.println("***--> first layer --");

            if (SMSDataManage.getUsersRoots().containsKey(currentRoot)) {
                anotherUserId = SMSDataManage.getUsersRoots().get(currentRoot);
                anotherUserData = SMSUserData.getUserData(anotherUserId);
                userRoot = userData.getUserRoot();
                if (!AccessShareWithL1.checkAnotherUserShareWithYou(anotherUserData, userData)) return;
                if (!anotherUserData.getUserSharedStorage().get(userData.getUserRoot()).contains(userData.getSpecificId())){
                    Bot.sendMessage(userId,
                            anotherUserData.getUserRoot() + " stop share this folder " + anotherUserData.getUserStorage().get(userData.getSpecificId()).get("name") + " with you").request();
                    return;
                }
            }else {
                anotherUserId = SMSDataManage.getGroupsRoots().get(currentRoot).get("profId");
                anotherUserData = SMSUserData.getUserData(anotherUserId);
                userRoot = currentRoot;
            }

            if (specificId.equals(parentId)){
                LinkedList<String> FolderSharedWithUser = anotherUserData.getUserSharedStorage().get(userRoot);
                userData.getSMS().put("specificId", null);
                userData.getSMS().put("parentPath", "3");
                Access.access_(userId ,anotherUserData, FolderSharedWithUser, currentRoot);
            }else {
//                System.out.println("***--> root        : " + userRoot);
                if (anotherUserData.getUserStorage().containsKey(specificId) &&
                        anotherUserData.getUserPaths().get(userRoot).containsKey(
                                (String) anotherUserData.getUserStorage().get(specificId).get("name"))) {
                    userData.getSMS().put("parentPath", anotherUserData.pathControl().getParentId(parentId));
                    Access.access_(userId, anotherUserData,
                            anotherUserData.getKeyboard(anotherUserData.pathControl().getParentId(parentId)), "sharedWith");
                } else {
                    Bot.sendMessage(userId, anotherUserData.getUserRoot() + " stop share this folder " + anotherUserData.getUserStorage().get(userData.getSpecificId()).get("name") + " with you").request();
                    SMSCommand.getINSTANCE().run(userData.getUser());
                }
            }
        }
        // check user will back to userSharedStorage roots
        else if (currentRoot != null){
            userData.getSMS().put("currentRootOpened", null);
            Access.access_(userId ,userData.getKeyboard("3"), "//sharedStorageWithUser", "sharedWith");
        } else {
            SMSCommand.getINSTANCE().run(userData.getUser());
            return;
        }
        SMSDataManage.saveSMS(userId);
    }
}
