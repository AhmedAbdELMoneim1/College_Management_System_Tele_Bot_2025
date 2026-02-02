package Features.StorageManagementSystem.AccessData.AccessBack;

import Features.StorageManagementSystem.SMS;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;

public class Back implements SMS {
    static HashMap<String, BackLayers> backLayers = new HashMap<>();
    static {
        backLayers.put("userStorage", BackL1.getINSTANCE());
        backLayers.put("userShared", BackL2.getINSTANCE());
        backLayers.put("sharedWith", BackL3.getINSTANCE());
        backLayers.put("chosePath", BackOfChoseFolder.getINSTANCE());
    }


    @Override
    public void run(SMSUserData smsUserData) {
        backLayers.get(smsUserData.getCurrentLayer()).accessBack(smsUserData);
    }
}
