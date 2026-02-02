package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import TelegramBotAPI.Bot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class StudentsFiles implements Actions {
    String profId, assignmentTitle;
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime currentTime, deadline;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    HashMap<String, Object> studentData, profData;
    HashMap<String, HashMap<String,Object>> studentAssignments, profAssignments;
    ArrayList<String> assignmentsGroupsIds, titles;
    static StudentsFiles INSTANCE = new StudentsFiles();
    private StudentsFiles(){}
    public static StudentsFiles getINSTANCE() {
        return INSTANCE;
    }
    @Override
    public void run(USER user) {
        CallbackDTO callback = user.getLastCallbackData();
        if (user.isNewerUser()) {
            bot.sendMessage(callback.getChatId(), "@" + callback.getFrom().get("username") + ": You have To login at " +  Bot.getBot_Link() + " first \uD83D\uDE05").parseMode("HTML").request();
            return;
        }
        if(data.getUsersIds().get(callback.getUserId())){
            if (user.getSNI().get("type").equals("student")){
                currentTime = LocalDateTime.parse(now.format(formatter), formatter);
                deadline = LocalDateTime.parse(((String) callback.getCallBackData().get(2)), formatter);
                studentData = user.getUserData();
                if (currentTime.isBefore(deadline)) {
                    if (user.getSNI().containsKey("assignments")) {
                        studentAssignments = DataOperations.getInstance().loadUserData(user.getUserId(), "assignments");
                        studentData.put("assignments", studentAssignments);
                    }else {
                        studentData.put("assignments", new HashMap<String, HashMap<String, Object>>());
                        studentAssignments = (HashMap<String, HashMap<String, Object>>) studentData.get("assignments");
                    }
                    assignmentTitle = (String) callback.getCallBackData().get(3);
                    if (!studentAssignments.containsKey(assignmentTitle)) {
                        profId = (String) callback.getCallBackData().get(1);
                    }else profId = (String) studentAssignments.get(assignmentTitle).get("senderProf");
                    USER prof = UserMemoryManage.getUser(profId);
                    profData = prof.getUserData();
                    if (!profData.containsKey("assignments")){
                        profAssignments = DataOperations.getInstance().loadUserData(profId, "assignments");
                        profData.put("assignments", profAssignments);
                    }else profAssignments = (HashMap<String, HashMap<String, Object>>) profData.get("assignments");
                    if (!studentAssignments.containsKey("data")) studentAssignments.put("data", new HashMap<>());
                    if (!studentAssignments.get("data").containsKey("assignmentsGroupsIds")) studentAssignments.get("data").put("assignmentsGroupsIds", new ArrayList<String>());
                    assignmentsGroupsIds = (ArrayList<String>) profAssignments.get("data").get("assignmentsGroupsIds");
                    if (!callback.getChat().get("type").equals("private") && !assignmentsGroupsIds.contains(callback.getChatId())) assignmentsGroupsIds.add(callback.getChatId());
                    studentAssignments.get("data").put("assignmentsGroupsIds", assignmentsGroupsIds);
                    if (!studentAssignments.get("data").containsKey("titles")) studentAssignments.get("data").put("titles", new ArrayList<String>());
                    titles = (ArrayList<String>)studentAssignments.get("data").get("titles");
                    if (!titles.contains(assignmentTitle)) titles.add(assignmentTitle);
                    if (!studentAssignments.containsKey(assignmentTitle)) studentAssignments.put(assignmentTitle, new HashMap<>());
                    studentAssignments.get(assignmentTitle).put("assignmentFiles", profAssignments.get(assignmentTitle).get("assignmentFiles"));
                    studentAssignments.get(assignmentTitle).put("deadline", profAssignments.get(assignmentTitle).get("deadline"));
                    studentAssignments.get(assignmentTitle).put("senderProf", profId);
                    user.getSNI().put("assignments", "added");
                    user.getSNI().put("currentFunc", "SaveFiles");
                    user.getSNI().put("funcData", assignmentTitle);
                    DataOperations.getInstance().saveUserData(callback.getUserId(), "sni", user.getSNI());
                    DataOperations.getInstance().saveUserData(callback.getUserId(), "assignments", studentAssignments);
                    DataOperations.getInstance().saveUserData(profId, "assignments", profAssignments);
                    bot.sendMessage(callback.getUserId(), "Send the file or /cancel").request();
                } else bot.editMessage(callback.getChatId(), "The deadline is left!", callback.getMessageId()).request();
            }else bot.sendMessage(callback.getUserId(), "The button is working!").request();
        }else bot.sendMessage(callback.getChatId(), "@" + callback.getFrom().get("username") + ": You have To login at " + Bot.getBot_Link() +" first \uD83D\uDE05").parseMode("HTML").request();
    }
}
