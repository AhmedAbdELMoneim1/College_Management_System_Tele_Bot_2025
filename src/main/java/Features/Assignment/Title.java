package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;

import java.util.ArrayList;
import java.util.HashMap;


public class Title implements Actions {
    public final static String askForFileText = "After that, deliver an assignment file or /cancel";
    HashMap<String, HashMap<String, Object>> profAssignments;
    ArrayList<String> titles;
    String title;
    static Title INSTANCE = new Title();
    private Title(){}
    public static Title getINSTANCE() {return INSTANCE;}
    @Override
    public void run(USER user) {
        MessageDTO message = user.getLastMessageData();
        title = message.getText();
        HashMap<String, Object> profData = data.getActiveUsers().get(message.getUserId());
        if (!profData.containsKey("assignments")) {
            profAssignments = new HashMap<>();
            profData.put("assignments", profAssignments);
        }else profAssignments = (HashMap<String, HashMap<String, Object>>) profData.get("assignments");

        profAssignments.put(title, new HashMap<>());
        if (!profAssignments.containsKey("data")) profAssignments.put("data", new HashMap<>());
        if (!profAssignments.get("data").containsKey("titles")) profAssignments.get("data").put("titles", new ArrayList<String>());
        titles = ((ArrayList<String>) profAssignments.get("data").get("titles"));
        if (!titles.contains(title)) titles.add(title);
        profAssignments.get("data").put("titles", titles);
//        System.out.println(profAssignments.get("data").get("titles"));
        user.getSNI().put("funcData", title);
        user.getSNI().put("currentFunc", "File");
        user.getSNI().put("assignments", "added");
        //Saving the prof data
        DataOperations.getInstance().saveUserData(message.getUserId(), "assignments", profAssignments);
        DataOperations.getInstance().saveUserData(message.getUserId(), "sni", user.getSNI());
        bot.sendMessage(message.getChatId(), "The title is Added as: " + title).request();
        //The bot ask the prof for adding files
        bot.sendMessage(message.getUserId(),askForFileText).request();
    }
}
