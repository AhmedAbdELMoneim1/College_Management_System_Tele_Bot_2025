package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.Forward;

import java.util.ArrayList;
import java.util.HashMap;

public class File implements Actions {
    public final static String askForDeadlineText = "Then, please set a deadline Date in this format: yyyy-MM-dd HH:mm or /cancel";
    public final static String askForFileText = "If you want to add another assignment file deliver one or /set_assignment_deadline or you could /cancel";
    String title, forwardMessageId;
    ArrayList<String> filesIds;
    HashMap<String, Object> profData;
    HashMap<String, HashMap<String,Object>> profAssignments;

    static File INSTANCE = new File();
    private File(){}
    public static File getINSTANCE() {
        return INSTANCE;
    }
    @Override
    public void run(USER user) {
        MessageDTO message = user.getLastMessageData();
        String userId = user.getUserId();

//          Forbidding him if send something but file
        if (message.getText() == null) {
            profData = data.getActiveUsers().get(userId);
            profAssignments = (HashMap<String, HashMap<String, Object>>) profData.get("assignments");
            title = user.getSNI().get("funcData");
            //Adding the file to the prof's data
            if (!profAssignments.get(title).containsKey("assignmentFiles"))
                profAssignments.get(title).put("assignmentFiles", new ArrayList<String>());
            filesIds = (ArrayList<String>) profAssignments.get(title).get("assignmentFiles");
            forwardMessageId = Forward.getINSTANCE().messageId(SMSGroupChatId, userId, message.getMessageId());
            if(forwardMessageId != null && !filesIds.contains(forwardMessageId)) filesIds.add(forwardMessageId);
            profAssignments.get(title).put("assignmentFiles", filesIds);

            //Saving the prof's data
            DataOperations.getInstance().saveUserData(userId, "assignments", profAssignments);
            bot.sendMessage(userId, askForFileText).request();
        } else if (message.getText().equals("/set_assignment_deadline")) {
            user.getSNI().put("currentFunc", "Deadline");
            //The bot ask the prof for the deadline year, month, day, hour, and minuit
            bot.sendMessage(userId, askForDeadlineText).request();
            DataOperations.getInstance().saveUserData(userId, "sni", user.getSNI());
        } else bot.sendMessage(userId, "This isn't a file!, Please deliver a file").request();
    }
}
