package Features.Login;

import DataManage.User.USER;
import Features.Actions;

import java.util.HashMap;

public class ProfLoginS1 extends LoginS1 implements Actions {
    private static final String profLoginText = "حضرتك عندك 3 طرق لتسجيل الدخول :";
    static HashMap<String, Actions> specialActions = new HashMap<>();

    public static void setSpecialAction(String actionName, Actions action) {
        specialActions.put(actionName,action);
    }

    private static final ProfLoginS1 INSTANCE = new ProfLoginS1();
    public static ProfLoginS1 getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        super.run(user);
        String specialAction = user.getSNI().get("specialAction");
        if (specialAction != null && specialActions.containsKey(specialAction)){
            specialActions.get(specialAction).run(user);
            return;
        }
        bot.editMessage(user.getUserId(),profLoginText,user.getLastCallbackData().getMessageId())
                .replyMarkup().inlineKeyboard("عن طريق الايميل الجامعي الخاص 📩").callback("EmailS1")
                .nextButtonRow("ممكن حد يسجل حضرتك").callback("AskToJoin",user.getSNI().get("type"))
                .nextButtonRow("\uD83D\uDD19 Back").callback("/login").request();
    }
}

