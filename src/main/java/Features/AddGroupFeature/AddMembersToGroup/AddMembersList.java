package Features.AddGroupFeature.AddMembersToGroup;

import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.Bot;
import TelegramBotAPI.InlineKeyboardMarkup;

import java.util.HashMap;

public class AddMembersList implements Actions {
    private final static InlineKeyboardMarkup chooseGroupButton = new InlineKeyboardMarkup()
            .nextButton("Copy: /add_students_to_the_group").copyMessage("/add_students_to_the_group")
            .nextButtonRow("Choose a group to add the students in").chooseAnotherChat("\n /add_students_to_the_group", false,true);
    private final static String addMembersText = "كل طالب في الجروب يضغط على join:\n" +
            "لو كنت مش عامل login اعمله هنا:";

    private static final AddMembersList INSTANCE = new AddMembersList();
    public static AddMembersList getINSTANCE() {
        return INSTANCE;}

    private AddMembersList(){
        menuButtons.installNewCommand("add_students_to_the_group","add student to the group", "prof","profA");
    }
    public String getAddMembersText(){return addMembersText;}

    @Override
    public void run(USER userData) {
        String userId = userData.getUserId();
        String chatId = userData.getLastMessageData().getChatId();
//        System.out.println(userId);

        if (data.getUsersIds().get(userId)){
            //Available for prof and profA to send this command: "/add_student_to_the_group"
            final String type = userData.getSNI().get("type");
            if (type.equals("prof") || type.equals("profA")) {
                if (!data.getActiveUsers().get(userId).containsKey("groups_ids"))
                    data.getActiveUsers().get(userId).put("groups_ids", new HashMap<String, HashMap<String, Object>>());
                //Check for chat to be supergroup or group, and it's id is in prof's groups_ids
                HashMap<String, HashMap<String, Object>> profGroupsIds = (HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("groups_ids");
                if ((userData.getLastMessageData().getChat().get("type").equals("supergroup") ||
                        userData.getLastMessageData().getChat().get("type").equals("group"))){
                    if (profGroupsIds.containsKey(chatId)) {
                    //It sends button : "join" and it's callback: (CheckStudentInGroup class) and (prof's id) to group
                    bot.sendMessage(chatId, addMembersText + "\n" + Bot.getBot_Link()).parseMode("HTML").replyMarkup().inlineKeyboard("Join").callback("CheckStudentLogin", userId).
                            nextButton("Refresh").callback("Refresh", userId).request();
                    }else bot.sendMessage(chatId, "Please /save_group first").request();
                } else bot.sendMessage(chatId, "Please send /add_students_to_the_group in the group").replyMarkup().inlineKeyboard(chooseGroupButton).request();
            } else bot.sendMessage(chatId, "@" + userData.getLastMessageData().getFrom().get("username") + " : You don't have permissions").request();
        } else bot.sendMessage(chatId, "@" + userData.getLastMessageData().getFrom().get("username") + " : You have to login at " +  Bot.getBot_Link() + " first \uD83D\uDE05").parseMode("HTML").request();
    }
}
