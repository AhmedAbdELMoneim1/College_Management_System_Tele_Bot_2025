package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import TelegramBotAPI.Forward;

import java.util.ArrayList;
import java.util.HashMap;

public class GetStudentFilesS1 implements Actions {
    HashMap<String, HashMap<String,Object>> profAssignments;
    static GetStudentFilesS1 INSTANCE = new GetStudentFilesS1();
    private GetStudentFilesS1(){}
    public static GetStudentFilesS1 getINSTANCE() {
        return INSTANCE;
    }

    private ArrayList<ArrayList<String>> getStudentsFiles(String userId, String title){
        ArrayList<ArrayList<String>> files = new ArrayList<>();
        HashMap<String, HashMap<String,Object>> userAssignments =
                (HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("assignments");
            for(String studentId :  (ArrayList<String>) userAssignments.get(title).get("senderStudentsIds")){
                USER student = UserMemoryManage.checkUserLoaded(studentId);
                HashMap<String, HashMap<String, Object>> studentAssignment;
                if (student.getSNI().containsKey("assignments")) {
                    studentAssignment = DataOperations.getInstance().loadUserData(studentId, "assignments");
                    student.getUserData().put("assignments", studentAssignment);
                }
                studentAssignment = (HashMap<String, HashMap<String, Object>>) student.getUserData().get("assignments");
                ArrayList<String> studentFiles = (ArrayList<String>) studentAssignment.get(title).get("files");
                if (!studentFiles.isEmpty()) files.add(studentFiles);
            }
            return files;
    }

    private boolean checkForTitle(String userId, String title) {
        return ((HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("assignments")).containsKey(title);
    }

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        MessageDTO message = user.getLastMessageData();
        profAssignments = (HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("assignments");
        String title = message.getText();

        if (title != null){
            if(checkForTitle(userId, title)){
                ArrayList<ArrayList<String>> files = getStudentsFiles(userId, title);
                if (!files.isEmpty() && profAssignments.get(title).containsKey("senderStudentsIds")){
                    for (ArrayList<String> file : files){
                        Forward.getINSTANCE().messagesIds(userId, SMSGroupChatId, file);
                    }
                }else bot.sendMessage(userId, "Nobody has sent the answer yet").request();
            }else bot.sendMessage(userId, "This assignment doesn't exist!\n" +
                    "You could /get_your_assignment_titles").request();
            user.getSNI().put("currentFunc", null);
            UserMemoryManage.saveSNI(userId);
        }else bot.sendMessage(userId, "This isn't a title, Please send /get_students_assignment_files again and provide a valid one \n" +
                "You could /get_your_assignment_titles").request();
    }
}
