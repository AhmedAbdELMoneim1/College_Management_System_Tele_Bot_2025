package Features.Assignment;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;

public class GetFiles implements Actions {
    static GetFiles INSTANCE;
    static {
        INSTANCE = new GetFiles();
        menuButtons.installNewCommand("get_your_assignment_files","Get the user assignment files", "prof","profA","student");
    }
    private GetFiles(){}
    public static GetFiles getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        String userId = user.getUserId();

        if (data.getUsersIds().get(userId)){
            if (user.getSNI().containsKey("assignments")){
                bot.sendMessage(userId, "Send the assignment title: ").request();
                user.getSNI().put("currentFunc", "GetFilesS1");
                UserMemoryManage.saveSNI(userId);
            } else bot.sendMessage(userId, "You don't have any assignments").request();
        } else bot.sendMessage(userId, "You have to /login first \uD83D\uDE05").request();
    }
}
