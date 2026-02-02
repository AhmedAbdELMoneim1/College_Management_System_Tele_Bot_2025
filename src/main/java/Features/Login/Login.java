package Features.Login;

import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.InlineKeyboardMarkup;

/**
 * this is command /Login
 * Back from another button
 * function that send first button ask user for his job type
 */

public class Login implements Actions {
    private final static String loginMassageText =
                    "ازيك عامل ايه واضح انك جديد هنا  \uD83D\uDC4B\uD83C\uDFFC\n" +
                    "ينفع تختار انت مين من دول \n" +
                    "عشان نوفرلك ال features المناسبة ليك \uD83D\uDE05";

    private final static InlineKeyboardMarkup loginButton = new InlineKeyboardMarkup()
                .nextButton("دكتور").callback("ProfLoginS1", "prof")
                .nextButtonRow("معيد").callback("ProfLoginS1", "profA")
                .nextButtonRow("طالب").callback("StudentLoginS1", "student");

    static Login INSTANCE = new Login();

    public static String getLoginMassageText() {
        return loginMassageText;
    }

    public static InlineKeyboardMarkup getLoginButton() {
        return loginButton;
    }

    private Login(){
        menuButtons.installNewCommand("login","login to our bot", "default");
    }

    public static Login getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        Boolean isMsg = user.lastUpdateIsMsg();
        String userId = user.getUserId();
        MessageDTO message = user.getLastMessageData();
        CallbackDTO callback = user.getLastCallbackData();

        if (data.getUsersIds().containsKey(userId))
            if (data.getUsersIds().get(userId)) {
                bot.sendMessage(userId, "You are logged in").request();
                return;
            }

        if (!isMsg && callback.getChat().get("type").equals("private"))
            bot.editMessage(userId, loginMassageText, callback.getMessageId()).replyMarkup()
                    .inlineKeyboard(loginButton).request(); // by default no callbacks come to loginClass only back button
        else if (isMsg && message.getChat().get("type").equals("private"))
            bot.sendMessage(userId, loginMassageText).replyMarkup().inlineKeyboard(loginButton).request();
    }
}
