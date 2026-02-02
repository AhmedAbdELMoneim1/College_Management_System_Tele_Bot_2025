package Features.Login;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.InlineKeyboardMarkup;

public class StudentLoginS2 implements Actions {
    static final String studentLoginText =  "انت في فرقة كام :";
    static final InlineKeyboardMarkup studentLoginButton = new InlineKeyboardMarkup()
    .nextButton("اعدادي \uD83D\uDC76\uD83C\uDFFC").callback("CheckStudent", "0")
    .nextButtonRow("فرقة اولى  \uD83D\uDC66\uD83C\uDFFC").callback("CheckStudent", "1")
    .nextButtonRow("فرقة ثانية \uD83D\uDC71\uD83C\uDFFD\u200D♂\uFE0F").callback("CheckStudent", "2")
    .nextButtonRow("فرقة ثالثة \uD83D\uDC68\u200D\uD83E\uDDB2").callback("CheckStudent", "3")
    .nextButtonRow("فرقة رابعة \uD83C\uDF93").callback("CheckStudent", "4")
    .nextButtonRow("\uD83D\uDD19 Back").callback("StudentLoginS1", 100);

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        CallbackDTO callback = user.getLastCallbackData();

        user.getSNI().put("department", String.valueOf(callback.getCallBackData().get(1)));
        DataOperations.getInstance().saveGuestData(userId, user.getSNI());
        bot.editMessage(userId, studentLoginText, callback.getMessageId())
                .replyMarkup().inlineKeyboard(studentLoginButton).request();
    }
}