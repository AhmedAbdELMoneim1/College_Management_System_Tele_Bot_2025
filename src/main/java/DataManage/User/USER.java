package DataManage.User;

import DataManage.SystemData;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.UpdateDTOS.MessageDTO;

import java.util.HashMap;

public class USER {
    private static final SystemData data = SystemData.getInstance();
    private String userId;
    private Boolean isNewerUser;
    private MessageDTO lastMessageData;
    private CallbackDTO lastCallbackData;
    private Boolean lastUpdateIsMsg;
    private HashMap<String, Object> userData;
    private HashMap<String, String> SNI;

    public USER(String userId, Boolean isNewerUser){
        this.userId = userId;
        this.lastCallbackData = new CallbackDTO();
        this.lastMessageData = new MessageDTO();
        this.isNewerUser = isNewerUser;
    }

    public void updateData(HashMap<String, Object> update, Boolean isMes){
         if (isMes) lastMessageData.updateMessage(update);
         else lastCallbackData.updateCallBack(update);
         lastUpdateIsMsg = isMes;
         updateSNI();
    }

    public void updateSNI (){
        userData = data.getActiveUsers().get(userId);
        SNI = (HashMap<String, String>) userData.get("sni");
    }

    public void setIsNewerUser(Boolean newerUser) {isNewerUser = newerUser;}
    public MessageDTO getLastMessageData() {return lastMessageData;}
    public CallbackDTO getLastCallbackData() {return lastCallbackData;}
    public String getName() {return SNI.get("name");}
    public Boolean lastUpdateIsMsg() {return lastUpdateIsMsg;}
    public String getUserId() {return userId;}
    public HashMap<String, Object> getUserData() {return userData;}
    public HashMap<String,String> getSNI(){return SNI;}
    public Boolean isNewerUser() {return isNewerUser;}
    public Boolean isFeatureCreated(String featureName){return SNI.containsKey(featureName);}
}
