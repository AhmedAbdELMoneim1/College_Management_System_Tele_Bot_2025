package Features.AddGroupFeature;

import DataManage.JsonManage.DataOperations;
import DataManage.User.USER;
import Features.Actions;

import java.util.HashMap;

public class AddGroupChecker implements Actions {

    private AddGroupChecker(){}
    static AddGroupChecker INSTANCE = new AddGroupChecker();
    public static AddGroupChecker getINSTANCE() { return INSTANCE;}


    public static Boolean checkGroupsIds(USER user){
        HashMap<String, Object> userData = user.getUserData();
        // check user have groups_ids file
        if (user.getSNI().containsKey("groups_ids")) {
            // check data loaded
            if (!userData.containsKey("groups_ids"))
                userData.put("groups_ids", DataOperations.getInstance().loadUserData(user.getUserId(), "groups_ids"));
            return true;
        }
        return false;
    }


    @Override
    public void run(USER userData) {
        checkGroupsIds(userData);
        if (!userData.lastUpdateIsMsg()){
            AddGroupActions.runAction((String) userData.getLastCallbackData().getCallBackData().getFirst(), userData);
        }else if (userData.getSNI().get("currentFunc") != null)
                AddGroupActions.runAction(userData.getSNI().get("currentFunc"), userData);
        else{
            String messageText = userData.getLastMessageData().getText();
            AddGroupActions.runAction(messageText, userData);
        }
    }
}
