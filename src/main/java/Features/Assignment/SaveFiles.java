package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.Forward;
import Tools.Encoding;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class SaveFiles implements Actions {
    String profId, assignmentTitle;
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime currentTime, deadline;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    ArrayList<String> filesIds, senderStudentsIds;
    HashMap<String, Object> studentData, profData;
    HashMap<String, HashMap<String,Object>> studentAssignments, profAssignments;
    static SaveFiles INSTANCE = new SaveFiles();
    private SaveFiles(){}
    public static SaveFiles getINSTANCE() {
        return INSTANCE;
    }
    @Override
    public void run(USER user) {
        MessageDTO message = user.getLastMessageData();
//        System.out.println(user.getName());
        if (message.getText() == null){
            assignmentTitle = user.getSNI().get("funcData");
            studentData = data.getActiveUsers().get(message.getUserId());
            studentAssignments = (HashMap<String, HashMap<String,Object>>) studentData.get("assignments");
            profId = (String) studentAssignments.get(assignmentTitle).get("senderProf");
            profData = data.getActiveUsers().get(profId);
            profAssignments = (HashMap<String, HashMap<String,Object>>) profData.get("assignments");
            deadline = LocalDateTime.parse((String) profAssignments.get(assignmentTitle).get("deadline"), formatter);
            //Sending the file to the data group
            String forwardMessageId = Forward.getINSTANCE().messageId(SMSGroupChatId, message.getUserId(), message.getMessageId());
            if (!studentAssignments.get(assignmentTitle).containsKey("files")) studentAssignments.get(assignmentTitle).put("files", new ArrayList<String>());
            filesIds = (ArrayList<String>) studentAssignments.get(assignmentTitle).get("files");
            if(forwardMessageId != null && (filesIds.isEmpty() || !filesIds.contains(forwardMessageId))) filesIds.add(forwardMessageId);
            studentAssignments.get(assignmentTitle).put("files", filesIds);
            if (!profAssignments.get(assignmentTitle).containsKey("senderStudentsIds")) profAssignments.get(assignmentTitle).put("senderStudentsIds", new ArrayList<String>());
            senderStudentsIds = (ArrayList<String>) profAssignments.get(assignmentTitle).get("senderStudentsIds");
            if (!senderStudentsIds.contains(message.getUserId())) senderStudentsIds.add(message.getUserId());
            user.getSNI().put("currentFunc", null);
            user.getSNI().put("funcData", null);
            DataOperations.getInstance().saveUserData(message.getUserId(), "sni", user.getSNI());
            DataOperations.getInstance().saveUserData(message.getUserId(), "assignments", studentAssignments);
            DataOperations.getInstance().saveUserData(profId, "assignments", profAssignments);
            currentTime = LocalDateTime.parse(now.format(formatter), formatter);
            if(deadline.isAfter(currentTime)){
                //Adding a button (Deliver) asking the student to send the file and forwarding him to the bot
                bot.sendMessage(message.getUserId(), "You could send another file").replyMarkup().inlineKeyboard("Deliver").callback("StudentsFiles", profId, Encoding.get(
                        (String) profAssignments.get(assignmentTitle).get("deadline")), assignmentTitle)
                        .nextButton("Cancel").callback("CancelCurrentFunc").request();
            }
        }else bot.sendMessage(message.getUserId(), "This isn't a file!, Please deliver a file or /cancel").request();
    }
}
