package Features.AddUserByAdmin;

import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;

public class AskToJoin implements Actions {
    private StringBuffer askMsg = new StringBuffer();


    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        CallbackDTO callback = user.getLastCallbackData();

        askMsg.setLength(0);

        askMsg.append(user.getName()).append("\nWant to be a ").append(callback.getCallBackData().get(1))
                .append("\nType : ").append(user.getSNI().get("type"));

        if (user.getSNI().get("type").equals("student"))
            askMsg.append("\nDepartment : ").append(user.getSNI().get("department"))
                    .append("\nLevel : ").append(user.getSNI().get("level"));

        bot.editMessage(userId, "تم ارسال الطلب بنجاح سيتم التواصل مع حضرتك في اقرب وقت", callback.getMessageId()).request();
        bot.sendMessage(ADMINS_GROUP_ID,askMsg.toString()).setTopicId("2")
                .replyMarkup().inlineKeyboard("promote user to be a " + callback.getCallBackData().get(1)).
                callback("Accept",user.getSNI().get("type"),callback.getCallBackData().get(1),userId)
                .nextButtonRow("User Link").urlButton("tg://user?id="+ userId)
                .nextButtonRow("Reject").callback("Reject", userId).request();
    }
}
