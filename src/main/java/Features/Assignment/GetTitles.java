package Features.Assignment;

import DataManage.User.USER;
import Features.Actions;

import java.util.ArrayList;
import java.util.HashMap;

public class GetTitles implements Actions {
    HashMap<String, Object> userData;
    HashMap<String, HashMap<String,Object>> userAssignments;
    ArrayList<String> titles;
    static GetTitles INSTANCE;
    static {
        INSTANCE = new GetTitles();
        menuButtons.installNewCommand("get_your_assignment_titles","Get the user assignment titles", "prof","profA","student");
    }
    private GetTitles(){}
    public static GetTitles getINSTANCE() {return INSTANCE;}

    private ArrayList<String> getUserAssignmentTitles(String userId){
        userData = data.getActiveUsers().get(userId);
//        System.out.println(userData);
        userAssignments = (HashMap<String, HashMap<String, Object>>) userData.get("assignments");
//        System.out.println(userAssignments);
        titles = (ArrayList<String>) userAssignments.get("data").get("titles");
        return titles;
    }

    @Override
    public void run(USER user) {
        if (data.getUsersIds().get(user.getUserId())){
            if (user.getSNI().containsKey("assignments") || !getUserAssignmentTitles(user.getUserId()).isEmpty()){
                bot.sendMessage(user.getUserId(), "Your assignment titles: " + getUserAssignmentTitles(user.getUserId()).toString()).request();
            }else bot.sendMessage(user.getUserId(), "You don't have any assignments").request();
        }else bot.sendMessage(user.getUserId(), "You have to /login first \uD83D\uDE05").request();
    }
}
