package Features.StorageManagementSystem;

import DataManage.JsonManage.DataOperations;
import DataManage.User.USER;
import Features.AddGroupFeature.AddGroupChecker;
import Features.StorageManagementSystem.SMSDataManage.SMSDataManage;
import Features.StorageManagementSystem.SMSUser.SMSUserData;

import java.util.HashMap;
import java.util.LinkedList;

public class CheckGroups {
    static void check(SMSUserData smsUserData){
        USER user = smsUserData.getUser();
        String groupRoot, userId = smsUserData.getUserId();
        int groupsNum = Integer.parseInt((String) smsUserData.getSMS().get("groupsNum"));

        if (!AddGroupChecker.checkGroupsIds(user)) return;
        HashMap<String, HashMap<String, Object>> groupsIds =
                (HashMap<String, HashMap<String, Object>>) user.getUserData().get("groups_ids");
        if (groupsNum == groupsIds.size()) return;

        if (user.getSNI().get("type").startsWith("prof")) {
            for (String groupId : groupsIds.keySet()) {
                groupRoot = "//" + groupsIds.get(groupId).get("name");
                if (!smsUserData.getUserSharedStorage().containsKey(groupRoot)) {
                    HashMap<String, String> newGroupRoot = new HashMap<>();
                    newGroupRoot.put("id", groupId);
                    newGroupRoot.put("profId", userId);

                    SMSDataManage.getGroupsRoots().put(groupRoot, newGroupRoot);
                    smsUserData.getUserSharedStorage().put(groupRoot, new LinkedList<>());
                    smsUserData.getUserPaths().put(groupRoot, new HashMap<>());
                    smsUserData.getKeyboard("2").addLast(groupRoot);
                    smsUserData.getSMS().put("groupsNum", ""+(++groupsNum));

                    if (groupsNum == groupsIds.size()) break;
                }
            }
            SMSDataManage.saveUserPaths(userId);
            SMSDataManage.saveYourSharedFolder(userId);
            SMSDataManage.saveSMSGroupsRoots();
        } else {
            for (String groupId : groupsIds.keySet()){
                groupRoot = "//" + groupsIds.get(groupId).get("name");
                if (!groupsIds.get(groupId).containsKey("sms")){
                    groupsIds.get(groupId).put("sms", "added");
                    smsUserData.getKeyboard("3").addLast(groupRoot);
                    smsUserData.getSMS().put("groupsNum", ""+(++groupsNum));
                    if (groupsNum == groupsIds.size()) break;
                }
            }
            DataOperations.getInstance().saveUserData(userId,"groups_ids", groupsIds);
        }
        SMSDataManage.saveUserStorage(userId);
        SMSDataManage.saveSMS(userId);
    }
}
