package Features.Login;

import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.InlineKeyboardMarkup;
import TelegramBotAPI.TelegramBotApiFactory;

public class StudentLoginS1 extends LoginS1 implements Actions {
    private static final String studentLoginText =  "انت في قسم ايه :";
    private static final InlineKeyboardMarkup studentLoginButton = TelegramBotApiFactory.getInlineKeyboard()
            .nextButton("حاسبات \uD83D\uDCBB").callback("StudentLoginS2", "CSE")
            .nextButtonRow("اتصالات \uD83D\uDCE1").callback("StudentLoginS2", "CE")
            .nextButtonRow("باور ⚡").callback("StudentLoginS2", "POWER")
            .nextButtonRow("\uD83D\uDD19 Back").callback("/login");

    public static InlineKeyboardMarkup getStudentLoginButton() {return studentLoginButton;}
    public static String getStudentLoginText() {return studentLoginText;}

    private static final StudentLoginS1 INSTANCE = new StudentLoginS1();
    private StudentLoginS1(){}
    public static StudentLoginS1 getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        CallbackDTO callback = user.getLastCallbackData();
        if (!(callback.getCallBackData().get(1) instanceof Integer)) super.run(user);
        bot.editMessage(user.getUserId(),studentLoginText, user.getLastCallbackData().getMessageId())
                .replyMarkup().inlineKeyboard(studentLoginButton).request();
    }
}
