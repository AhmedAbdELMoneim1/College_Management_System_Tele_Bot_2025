package Features.Assignment;


import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.Forward;
import Tools.Encoding;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class Advertise implements Actions {
    public final static String askForFileText = "You could deliver a file";
    String userId, title, chatId;
    HashMap<String, HashMap<String, Object>> profAssignments;
    HashMap<String, Object> userData;
    ArrayList<String> filesIds, assignmentsGroupsIds;
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime currentTime, deadline;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    static Advertise INSTANCE = new Advertise();
    private Advertise(){}
    public static Advertise getINSTANCE() {return INSTANCE;}
    @Override
    public void run(USER user) {
        userId = user.getUserId();
        CallbackDTO callback = user.getLastCallbackData();
        chatId = (String) callback.getCallBackData().get(1);
        userData = user.getUserData();
        if (user.getSNI().containsKey("assignments"))
            if(!userData.containsKey("assignments")){
                profAssignments = DataOperations.getInstance().loadUserData(userId, "assignments");
                userData.put("assignments", profAssignments);
            }
        profAssignments = (HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("assignments");
        if (!profAssignments.containsKey("data")) profAssignments.put("data", new HashMap<>());
        if (!profAssignments.get("data").containsKey("assignmentsGroupsIds")) profAssignments.get("data").put("assignmentsGroupsIds", new ArrayList<String>());
        assignmentsGroupsIds = (ArrayList<String>) profAssignments.get("data").get("assignmentsGroupsIds");
        if (!callback.getChat().get("type").equals("private") && !assignmentsGroupsIds.contains(callback.getChatId())) assignmentsGroupsIds.add(chatId);
        profAssignments.get("data").put("assignmentsGroupsIds", assignmentsGroupsIds);
        title = (String) user.getLastCallbackData().getCallBackData().get(2);
        deadline = LocalDateTime.parse((String) profAssignments.get(title).get("deadline"), formatter);
        String stringDeadline = String.valueOf(profAssignments.get(title).get("deadline"));
        filesIds = (ArrayList<String>) profAssignments.get(title).get("assignmentFiles");
        currentTime = LocalDateTime.parse(now.format(formatter), formatter);
        //Telling the students about adding a new assignment
        bot.sendMessage(chatId, "A new assignment: " + title + "\n"
                + "The deadline: " + stringDeadline + "\n"
                + "The assignment files: \n").request();
        Forward.getINSTANCE().messagesIds(chatId, SMSGroupChatId, filesIds);
        if(deadline.isAfter(currentTime)){
            //Adding a button (Deliver) asking the student to send the file and forwarding him to the bot
            bot.sendMessage(chatId, askForFileText).replyMarkup().inlineKeyboard
                    ("Deliver").callback("StudentsFiles", userId, Encoding.get(stringDeadline), title).request();
        }
    }
}
