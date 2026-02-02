package Features.Assignment;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;

public class GetStudentFiles implements Actions {
    static GetStudentFiles INSTANCE;
    static {
        INSTANCE = new GetStudentFiles();
        menuButtons.installNewCommand("get_students_assignment_files","Get the user assignment files", "prof");
    }
    private GetStudentFiles(){}
    public static GetStudentFiles getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        String userId = user.getUserId();

        if (data.getUsersIds().get(userId)){
            if (user.getSNI().get("type").equals("prof")){
                if (user.getSNI().containsKey("assignments")){
                    bot.sendMessage(userId, "Send the assignment title: ").request();
                    user.getSNI().put("currentFunc", "GetStudentFilesS1");
                    UserMemoryManage.saveSNI(userId);
                }else bot.sendMessage(userId, "You don't have any assignments yet").request();
            }else bot.sendMessage(userId, "You don't have permission").request();
        }else bot.sendMessage(userId, "You have to /login first \uD83D\uDE05").request();
    }
}
