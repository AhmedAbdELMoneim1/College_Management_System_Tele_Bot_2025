package Features.Assignment;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;

public class AddAssignment implements Actions {
    static AddAssignment INSTANCE;
    public final static String askForTitleText = "First, you need to type a title of the assignment or /cancel";

    private AddAssignment(){}
    static {
        menuButtons.installNewCommand("add_an_assignment","Add an assignment in the group", "prof","profA");
        INSTANCE = new AddAssignment();
    }

    public static AddAssignment getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        MessageDTO message = user.getLastMessageData();
        // check private or public chat
        if (data.getUsersIds().get(userId)) {
            final String type = user.getSNI().get("type");
            //The prof send a command to the bot
            if (type.equals("prof") || type.equals("profA")){
                if (message.getChat().get("type").equals("private")) {
                    if (user.getSNI().containsKey("groups_ids")) {
                        user.getSNI().put("currentFunc", "Title");
                        user.getSNI().put("specialFunc", "Cancel");
                        DataOperations.getInstance().saveUserData(userId, "sni", user.getSNI());
                        //The bot ask the prof for the title
                        bot.sendMessage(userId, askForTitleText).request();
                    } else bot.sendMessage(userId, "Please /add_group first").request();
                } else bot.sendMessage(message.getChatId(), "Please send /add_an_assignment in private").request();
            }else bot.sendMessage(userId, "You don't have permissions").request();
        }else bot.sendMessage(userId, "You have to /login as a doctor first \uD83D\uDE05").request();
    }
}