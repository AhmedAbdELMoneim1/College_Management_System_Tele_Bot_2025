package Features.Login.Email;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.MessageDTO;
import DataManage.User.USER;
import Features.Actions;
import Tools.Email;
import Tools.OTPMaker;

public class EmailS2 implements Actions {

    @Override
    public void run(USER user){
        MessageDTO message = user.getLastMessageData();

        if (data.getEmails().containsKey(message.getText()) ) {
            int OTP = OTPMaker.make();
            Email.getInstance().sendEmail(message.getText(), OTP);
            bot.sendMessage(user.getUserId(), "تم ارسال OTP على الايميل").request();
            user.getSNI().put("funcData", String.valueOf(OTP));
            user.getSNI().put("currentFunc", "EmailS3");
        }else bot.replyToMessage(user.getUserId(), "الايميل ده غير صحيح او مش عندنا في الداتا \n او /cancel", message.getMessageId()).request();
        DataOperations.getInstance().saveGuestData(user.getUserId(), user.getSNI());
    }
}
