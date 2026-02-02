package Features.AddGroupFeature.AddMembersToGroup;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import Features.AddGroupFeature.AddGroupChecker;
import TelegramBotAPI.Bot;

import java.util.ArrayList;
import java.util.HashMap;


public class CheckStudentLogin implements Actions {
    static CheckStudentLogin INSTANCE = new CheckStudentLogin();
    public static CheckStudentLogin getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER userData) {
        String userId = userData.getUserId();
        String chatId = userData.getLastCallbackData().getChatId();
        CallbackDTO callback = userData.getLastCallbackData();
        String profId = (String) callback.getCallBackData().get(1);
        USER prof = UserMemoryManage.getUser(profId);
        AddGroupChecker.checkGroupsIds(prof);
        if(!userData.isNewerUser()) {
            //Check for student to be logged in bot
            if (!userData.getSNI().get("type").equals("student"))
                bot.sendMessage(userId,"The button is working! You could press the refresh button to display who has joined the group").request();
            else if (data.getUsersIds().containsKey(userId) && data.getUsersIds().get(userId)){
                //Adding the  student in the groupMembersIds list which in groups-ids hashmap
                HashMap<String, HashMap<String, Object>> profGroupsIds = (HashMap<String, HashMap<String, Object>>) prof.getUserData().get("groups_ids");
                ArrayList<String> profGroupMembersIds = (ArrayList<String>) profGroupsIds.get(callback.getChatId()).get("groupMemberIds");
                //Check for student groups_ids existence
                if (!AddGroupChecker.checkGroupsIds(userData)){
                    data.getActiveUsers().get(userId).put("groups_ids", new HashMap<String, HashMap<String, Object>>());
                }
                //Check for student groups_ids if it has the group id
                HashMap<String, HashMap<String, Object>> studentGroupsIds = (HashMap<String, HashMap<String, Object>>) userData.getUserData().get("groups_ids");
                if (!studentGroupsIds.containsKey(chatId)){
                    //Adding group information to student groups_ids
                    profGroupMembersIds.add(userId);
                    studentGroupsIds.put(chatId, new HashMap<String, Object>());
                    studentGroupsIds.get(chatId).put("name", callback.getChat().get("title"));
                    studentGroupsIds.get(chatId).put("index", profGroupMembersIds.size() - 1);
                    studentGroupsIds.get(chatId).put("profId", callback.getCallBackData().get(1));
                    userData.getSNI().put("groups_ids", "added");
                    UserMemoryManage.saveSNI(userId);
                    DataOperations.getInstance().saveUserData((String) callback.getCallBackData().get(1), "groups_ids", profGroupsIds);
                    DataOperations.getInstance().saveUserData(userId, "groups_ids", studentGroupsIds);
                    bot.sendMessage(userId, "You are successfully joined in " + callback.getChat().get("title") + " group").request();
                }else bot.sendMessage(userId, "You are already joined!").request();
            }// -> False : send message to student to make him login at the bot
            else bot.sendMessage(callback.getChatId(), "@" + callback.getFrom().get("username") + " Sorry! you have to login at " + Bot.getBot_Link() + " first \uD83D\uDE05").parseMode("HTML").request();
        }else bot.sendMessage(callback.getChatId(),"@" + callback.getFrom().get("username") +" You have to login at " + Bot.getBot_Link() + " first").parseMode("HTML").request();
    }
}
