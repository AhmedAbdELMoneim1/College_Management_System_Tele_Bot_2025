package Features.StorageManagementSystem.AccessData.AccessBack;

import Features.StorageManagementSystem.AccessData.OperationsArrayList;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;

public class BackL1 implements BackLayers{

    static BackL1 INSTANCE = new BackL1();
    private BackL1(){}
    public static BackL1 getINSTANCE() {return INSTANCE;}


    static void accessBack(SMSUserData userData, String pathId) {
        HashMap<String, Object> pathData = userData.getUserStorage().get(pathId);
        if (!userData.pathControl().getParentId(userData.getParentPathId()).equals("0"))
            Bot.sendMessage(userData.getUserId(), "\uD83D\uDCC2 Folder " + pathData.get("name") + " is now open. Look below! \uD83D\uDC47")
                    .replyMarkup().replyKeyboard().makeButtons(userData.getKeyboard(pathId),true
                            ,userData.getUserStorage(), OperationsArrayList.get((String) userData.getSMS().get("currentLayer"))).request();
        else Bot.sendMessage(userData.getUserId(), "\uD83D\uDCC2 Folder // is now open. Look below! \uD83D\uDC47")
                .replyMarkup().replyKeyboard().makeButtons(userData.getKeyboard("0"),false
                        ,userData.getUserStorage(),null).request();
    }

    @Override
    public void accessBack(SMSUserData userData) {
        String parentId = userData.getParentPathId();
        if (!userData.pathControl().getParentId(parentId).equals("/")) {
            if (parentId.equals("0")) {
                userData.getSMS().put("currentLayer", "userStorage");
                userData.getSMS().put("currentPathId", "0");
                userData.getSMS().put("parentPath", "0");
            } else{
                userData.getSMS().put("parentPath", userData.pathControl().getParentId(parentId));
                userData.getSMS().put("currentPathId", userData.pathControl().getParentId(parentId));
            }
            accessBack(userData, userData.pathControl().getParentId(parentId));
            SMSDataManage.saveSMS(userData.getUserId());
        }
    }
}
