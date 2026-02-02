package Features.StorageManagementSystem.AccessData;

import Features.StorageManagementSystem.SMSUser.SMSUserData;

public class ChoosePath implements AccessLayers{
    static ChoosePath INSTANCE = new ChoosePath();
    private ChoosePath(){}
    public static ChoosePath getINSTANCE() {return INSTANCE;}

    public static Boolean check(SMSUserData userData, String pathId, String parentId){
        String operation = userData.getUserSNI().get("funcData");
//        System.out.println( userData.getUserStorage().get(pathId).get("PId") + parentId);
        if (!userData.getUserStorage().get(pathId).get("PId").equals(parentId)){
            Bot.sendMessage(userData.getUserId(), "⚠\uFE0F Please choose a folder from the buttons below or /cancel ." + operation).request();
            return false;
        }
        if (userData.getSelector().contains(pathId)){
            Bot.sendMessage(userData.getUserId(), "❌ You can't perform "+ operation +" here. or /cancel").request();
            return false;
        }
        return true;
    }

    @Override
    public void access(SMSUserData userData, String path) {
        String parentId = userData.getParentPathId();

        String pathId = userData.pathControl().getPath(path,parentId);
        if (check(userData, pathId, parentId))
            if (userData.getUserStorage().get(pathId).containsKey("MessageId"))
                Bot.sendMessage(userData.getUserId(), "⚠\uFE0F You must choose a folder, not a file. or /cancel").request();
            else AccessLayerUserStorage.access_(userData,pathId,path);
    }
}
