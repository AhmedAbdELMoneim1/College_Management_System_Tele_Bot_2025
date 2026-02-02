package Features.AddGroupFeature.AddNewGroup;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.Bot;

import java.util.ArrayList;
import java.util.HashMap;

public class SaveGroup implements Actions {

    // setGroup
    static SaveGroup INSTANCE = new SaveGroup();
    private SaveGroup(){
        menuButtons.installNewCommand("save_group","save the group", "prof","profA","delegate");
    }
    public static SaveGroup getINSTANCE() {
        return INSTANCE;
    }
    @Override
    public void run(USER userData) {
        String userId = userData.getUserId();
        String chatId = userData.getLastMessageData().getChatId();
        MessageDTO message = userData.getLastMessageData();
        // check private or public chat 1
        if (!userData.isNewerUser()) {
            if (data.getUsersIds().get(userId)) {
                // true -> send check "set this group?" add group "title" done and Save
                HashMap<String, Object> userDataMemory = userData.getUserData();
                String type = userData.getSNI().get("type");
                if (type.equals("prof") || type.equals("profA")) {
                    if (message.getChat().get("type").equals("supergroup") || message.getChat().get("type").equals("group")) {
                        if (!userDataMemory.containsKey("groups_ids")) {
                            userDataMemory.put("groups_ids", new HashMap<String, HashMap<String, Object>>());
                        }
                        HashMap<String, HashMap<String, Object>> groupsIds = (HashMap<String, HashMap<String, Object>>) userDataMemory.get("groups_ids");
                        if (!groupsIds.containsKey(chatId)) {// "id" : chatId
                        groupsIds.put(chatId, new HashMap<String, Object>());
                        // "name" : title
                        groupsIds.get(chatId).put("name", message.getChat().get("title"));
                        // "groupMemberIds" : new Array list
                        groupsIds.get(chatId).put("groupMemberIds", new ArrayList<>());
                        userData.getSNI().put("groups_ids", "added");
                        DataOperations.getInstance().saveUserData(userId, "sni", userData.getSNI());
                        DataOperations.getInstance().saveUserData(userId, "groups_ids", groupsIds);
                        bot.sendMessage(chatId, "Group is added successfully").request();
                        } else bot.sendMessage(chatId, "Group is already exist").request();
                    } else bot.sendMessage(chatId, "Please send /save_group in group and make the bot admin in group").request();
                } else if (userData.getSNI().get("permission").equals("delegate")) {
                    if (message.getChat().get("type").equals("supergroup") || message.getChat().get("type").equals("group")) {
                        // check for the chat if it's already exist
                        data.getGroupsIds().put(userData.getSNI().get("department") + userData.getSNI().get("level"), chatId);
                        userData.getSNI().put("groups_ids", "added");
                        DataOperations.getInstance().saveUserData(userId, "sni", userData.getSNI());
                        DataOperations.getInstance().saveSystemFile("groups_ids", data.getGroupsIds());
                        bot.sendMessage(chatId, "Group is added successfully").request();
                    } else bot.sendMessage(chatId, "Please send /save_group in group and make the bot admin in group").request();
                } else bot.sendMessage(chatId, "@" + userData.getLastMessageData().getFrom().get("username") + " : You don't have permissions").request();
            } else bot.sendMessage(chatId, "@" + userData.getLastMessageData().getFrom().get("username") + " : You have to login at " +  Bot.getBot_Link() + " first \uD83D\uDE05").parseMode("HTML").request();
        } else bot.sendMessage(chatId, "@" + userData.getLastMessageData().getFrom().get("username") + " : You have to login at " +  Bot.getBot_Link() + " first \uD83D\uDE05").parseMode("HTML").request();
    }
}
