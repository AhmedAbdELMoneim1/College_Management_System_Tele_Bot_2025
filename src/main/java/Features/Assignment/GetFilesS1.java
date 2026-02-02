package Features.Assignment;

import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;
import TelegramBotAPI.Forward;

import java.util.ArrayList;
import java.util.HashMap;

public class GetFilesS1 implements Actions {
    static GetFilesS1 INSTANCE = new GetFilesS1();
    private GetFilesS1(){}
    public static GetFilesS1 getINSTANCE() {
        return INSTANCE;
    }

    private ArrayList<String> getUserFiles(String userId, String title){
        ArrayList<String> filesIds;
        HashMap<String, HashMap<String,Object>> userAssignments =
                (HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("assignments");
        if (userAssignments.get(title).containsKey("files"))
            filesIds = (ArrayList<String>) userAssignments.get(title).get("files");
        else
            filesIds = (ArrayList<String>) userAssignments.get(title).get("assignmentFiles");
        return filesIds;
    }

    private boolean checkForTitle(String userId, String title) {
        return ((HashMap<String, HashMap<String, Object>>) data.getActiveUsers().get(userId).get("assignments")).containsKey(title);
    }

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        MessageDTO message = user.getLastMessageData();

        if (message.getText() != null){
            if(checkForTitle(userId, message.getText())){
                HashMap<String, HashMap<String, Object>> userAssignments = (HashMap<String, HashMap<String, Object>>) user.getUserData().get("assignments");
                ArrayList<String> files = getUserFiles(userId, message.getText());
                if (userAssignments.get(message.getText()).containsKey("files") || userAssignments.get(message.getText()).containsKey("assignmentFiles")){
                    Forward.getINSTANCE().messagesIds(userId, SMSGroupChatId, files);
                }else bot.sendMessage(userId, "You don't have any files for this assignment").request();
            }else bot.sendMessage(userId, "This assignment doesn't exist!\n" +
                    "You could /get_your_assignment_titles").request();
            user.getSNI().put("currentFunc", null);
            UserMemoryManage.saveSNI(userId);
        }else bot.sendMessage(userId, "This isn't a title, Please send /get_your_assignment_files again and provide a valid one \n" +
                "You could /get_your_assignment_titles").request();
    }
}
