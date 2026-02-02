package Features.AddUserByAdmin;

import DataManage.User.USER;
import DataManage.User.UserMemoryManage;
import Features.Actions;

public class PromoteUserS2 implements Actions {
    private static final String buttonText = "Ask to join: \uD83D\uDCDD";

    static PromoteUserS2 INSTANCE = new PromoteUserS2();

    public static PromoteUserS2 getINSTANCE() {
        return INSTANCE;
    }

    @Override
    public void run(USER user) {
        // chang button to ask to join   Ask To join  . type;
        if (UserMemoryManage.isActiveUser(user.getUserId()) &&
                user.getLastCallbackData().getCallBackData().get(1).equals(user.getSNI().get("permission"))){
            bot.editMessage(user.getUserId(), "you are already " + user.getSNI().get("permission"), user.getLastCallbackData().getMessageId()).request();
            return;
        }
        if (user.getSNI().get("type").startsWith("prof") &&
                user.getLastCallbackData().getCallBackData().get(1).equals("delegate")){
            bot.editMessage(user.getUserId(), "عايز تبقى : ", user.getLastCallbackData().getMessageId())
                    .replyMarkup().inlineKeyboard("ادمن في البوت \uD83E\uDD16").callback("PromoteUserS2", "admin").request();
            return;
        }

        if (user.getSNI().get("type").equals("student"))
            if (!(user.getSNI().containsKey("level") && user.getSNI().get("level") != null)){
                PromoteUserS1.getINSTANCE().goToSpecialFunc(user);
                return;
            }

        bot.editMessage(user.getUserId(), buttonText, user.getLastCallbackData().getMessageId()).replyMarkup()
                .inlineKeyboard("\uD83D\uDE80 Ask to join").callback("AskToJoin"
                        ,user.getLastCallbackData().getCallBackData().get(1)).request();
    }
}
