package Features.StorageManagementSystem.AccessData;

import Features.StorageManagementSystem.AccessData.AccessShareWith.AccessShareWithL1;
import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Interfaces.BotInterface;
import TelegramBotAPI.TelegramBotApiFactory;

import java.util.HashMap;
import java.util.LinkedList;

public class Access{
    static HashMap<String, SMS> specialActions = new HashMap<>();
    static HashMap<String,AccessLayers> Layers = new HashMap<>();
    static BotInterface Bot = TelegramBotApiFactory.getTelegramBotAPI();
    private Access(){}
    static {
        Layers.put("userStorage", AccessLayerUserStorage.getINSTANCE());
        Layers.put("userShared", AccessLayerUserSharedFiles.getINSTANCE());
        Layers.put("sharedWith", AccessShareWithL1.getINSTANCE());
        Layers.put("chosePath", ChoosePath.getINSTANCE());
    }
    public static void access_(String userId, SMSUserData userData, LinkedList<String> keyBoard, String pathName) {
        String operationType = userData.getUserId().equals(userId) ? "userShared" : "sharedWith";
        Bot.sendMessage(userId, "\uD83D\uDCC2 Folder " + pathName + " is now open. Look below! \uD83D\uDC47")
                .replyMarkup().replyKeyboard().makeButtons(keyBoard, true, userData.getUserStorage(), OperationsArrayList.get(operationType)).request();
    }
    public static void access_(String userId, LinkedList<String> keyBoard, String pathName, String operationType) {
        Bot.sendMessage(userId, "\uD83D\uDCC2 Folder " + pathName + " is now open. Look below! \uD83D\uDC47")
                .replyMarkup().replyKeyboard().makeButtons(keyBoard, true, OperationsArrayList.get(operationType)).request();
    }

    public static void setSpecialAction(String specialActionName, SMS smsAction) {
        specialActions.put(specialActionName, smsAction);
    }

    public static void accessLayer(String layerName, String path, SMSUserData userData){
        Layers.get(layerName).access(userData, path);
    }
}
