package Features.AddUserByAdmin;

import DataManage.JsonManage.DataOperations;
import DataManage.JsonManage.JSON;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import Features.Login.CheckStudent;
import Features.Login.Login;
import Features.Login.LoginS1;
import Features.Login.ProfLoginS1;
import TelegramBotAPI.InlineKeyboardMarkup;

public class PromoteUserS1 implements Actions {
    private static final PromoteUserS1 INSTANCE;
    static {
        INSTANCE = new PromoteUserS1();
        menuButtons.installNewCommand("promote","promote as delegate or bot admin", "prof","profA","delegate");
        CheckStudent.setSpecialAction("PromoteUserS1", INSTANCE);
        ProfLoginS1.setSpecialAction("PromoteUserS1", INSTANCE);
    }

    private static final JSON json = DataOperations.getInstance();
    private static final String buttonText = "عايز تبقى : ";
    private static final InlineKeyboardMarkup promoteButtonStudents = new InlineKeyboardMarkup()
            .nextButton("مندوب \uD83E\uDD78").callback("PromoteUserS2", "delegate")
            .nextButtonRow("ادمن في البوت \uD83E\uDD16").callback("PromoteUserS2", "admin");

    private static final InlineKeyboardMarkup promoteButtonProfs = new InlineKeyboardMarkup()
            .nextButtonRow("ادمن في البوت \uD83E\uDD16").callback("PromoteUserS2", "admin");

    private PromoteUserS1(){}
    public static PromoteUserS1 getINSTANCE() {return INSTANCE;}

    void goToSpecialFunc(USER user){
        MessageDTO message = user.getLastMessageData();
        LoginS1.guestSNICreation(user,"student");
        user.getSNI().put("specialAction", "PromoteUserS1");
        json.saveGuestData(message.getUserId(), user.getSNI());
        bot.sendMessage(message.getUserId(), Login.getLoginMassageText()).replyMarkup()
                .inlineKeyboard(Login.getLoginButton()).request();

    }

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        Boolean isMsg = user.lastUpdateIsMsg();

//        System.out.println("in promote class !");
        if(!isMsg) {
            user.getSNI().put("specialAction", "");
            json.saveGuestData(userId, user.getSNI());
            if (user.getSNI().get("type").equals("student"))
                bot.editMessage(userId, buttonText, user.getLastCallbackData().getMessageId()).replyMarkup().inlineKeyboard(promoteButtonStudents).request();
            else bot.editMessage(userId, buttonText, user.getLastCallbackData().getMessageId()).replyMarkup().inlineKeyboard("ادمن في البوت \uD83E\uDD16")
                    .callback("PromoteUserS2", "admin").request();
        } else if(!user.isNewerUser()) {
            if (user.getSNI().get("type").equals("student"))
                if (user.getSNI().containsKey("level") && user.getSNI().get("level") != null)
                    bot.sendMessage(userId, buttonText).replyMarkup().inlineKeyboard(promoteButtonStudents).request();
                else goToSpecialFunc(user);
            else bot.sendMessage(userId, buttonText).replyMarkup().inlineKeyboard("ادمن في البوت \uD83E\uDD16")
                    .callback("PromoteUserS2", "admin").request();
        } else goToSpecialFunc(user);
    }
}
