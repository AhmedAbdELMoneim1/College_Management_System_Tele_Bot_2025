package Features.AddGroupFeature.AddNewGroup;

import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.InlineKeyboardMarkup;

public class AddGroup implements Actions {
    private final static String choosingGroupText =
            "خطوات اضافة البوت للجروب \n" +
            "1- اضف البوت للجروب و اجعله ادمن \n" +
            "2- اكتب /save_group في الجروب لاضافته في البوت";

    private final static InlineKeyboardMarkup addGroupButton = new InlineKeyboardMarkup()
            .nextButton("copy /save_group").copyMessage("/save_group")
            .nextButtonRow("choose group").chooseAnotherChat("اضف البوت للجروب و اجعه ادمن \n /save_group", false,true);

    static AddGroup INSTANCE = new AddGroup();
    private AddGroup(){
        menuButtons.installNewCommand("add_group","add a new group", "prof","profA","student");
    }
    public static AddGroup getINSTANCE() {
        return INSTANCE;
    }

    @Override
    public void run(USER userData) {
        String userId = userData.getUserId();
        if (!userData.isNewerUser()){
            if (data.getUsersIds().get(userId)) {
                final String type = userData.getSNI().get("type");
                if (type.equals("prof") || type.equals("profA") || userData.getSNI().get("permission").equals("delegate")) {
                    bot.sendMessage(userId, choosingGroupText).replyMarkup()
                            .inlineKeyboard(addGroupButton).request();
                } else bot.sendMessage(userId, "You don't have permissions").request();
            } else bot.sendMessage(userId, "You Have To /login First \uD83D\uDE05").request();
        } else bot.sendMessage(userId, "You Have To /login First \uD83D\uDE05").request();
    }
}
