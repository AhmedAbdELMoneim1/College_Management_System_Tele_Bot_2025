package Features.StorageManagementSystem.Operations.share;

import DataManage.User.UserMemoryManage;
import Features.StorageManagementSystem.AccessData.AccessLayerUserStorage;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;


public class Share implements SMS {
    private static final Share INSTANCE = new Share();
    private Share(){}
    public static Share getINSTANCE(){return INSTANCE;}
    SMSUserData receiverData;
    String receiver;

    @Override
    public void run(SMSUserData userData) {
        receiver = userData.getUser().getLastMessageData().getText();
        if (SMSDataManage.getUsersRoots().containsKey(receiver))
            receiverData =  SMSUserData.getUserData(SMSDataManage.getUsersRoots().get(receiver));
        if(!userData.getUserSharedStorage().containsKey(receiver)) addRootToUserSharedStorage(userData);

        for (String file: userData.getSelector()) {share(userData, file, receiver);}
        userData.getUserSNI().put("funcData", null);
        userData.getSMS().put("selector", new HashSet<>());
        UserMemoryManage.saveSNI(userData.getUserId());
        SMSDataManage.saveSMS(userData.getUserId());
        SMSDataManage.saveUserPaths(userData.getUserId());
        SMSDataManage.saveUserStorage(userData.getUserId());
        SMSDataManage.saveYourSharedFolder(userData.getUserId());
        if (receiverData != null) SMSDataManage.saveUserStorage(receiverData.getUserId());
        AccessLayerUserStorage.access_(userData,
                userData.getParentPathId(),
                (String) userData.getUserStorage().get(userData.getParentPathId()).get("name"));
    }

    private void share(SMSUserData userData, String fileId, String receiver){
        if(!userData.getUserPaths().get(receiver).containsKey(userData.getUserStorage().get(fileId).get("name"))) {
            if ( userData.getUserStorage().get(fileId).containsKey("folderData")) {
                userData.getUserSharedStorage().get(receiver).addFirst(fileId);
            } else userData.getUserSharedStorage().get(receiver).addLast(fileId);
            userData.getUserPaths().get(receiver).put((String) userData.getUserStorage().get(fileId).get("name"), fileId);
        } else bot.sendMessage(userData.getUserId(),
                userData.getUserStorage().get(fileId).get("name")+" is already shared with "+receiver).request();
    }

    private void addRootToUserSharedStorage(SMSUserData userData){
        ((LinkedList<String>)userData.getUserStorage().get("2").get("folderData")).addFirst(receiver);
        userData.getUserSharedStorage().put(receiver, new LinkedList<>());
        userData.getUserPaths().put(receiver, new HashMap<>());
        if (receiverData != null)
            ((LinkedList<String>) receiverData.getUserStorage().get("3").get("folderData"))
                    .addFirst(userData.getUserRoot());
    }
}
