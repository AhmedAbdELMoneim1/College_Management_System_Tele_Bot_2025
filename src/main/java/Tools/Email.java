package Tools;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.Properties;

@Service
public class Email {
    static Dotenv dotenv = Dotenv.load();
    static JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
    private static Email INSTANCE = new Email();
    private Email(){
        Properties props = new Properties();
        props.put("mail.smtp.starttls.enable", "true");
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);
        mailSender.setUsername("edulinkbot@gmail.com");
        mailSender.setPassword(dotenv.get("EmailApplicationPassword"));
        mailSender.setJavaMailProperties(props);
    }

    public static Email getInstance(){return INSTANCE;}

    public boolean sendEmail(String to, int OTP) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("edulinkbot@gmail.com");
        message.setTo(to);
        message.setSubject("Verify your email");
        message.setText("To verify your email please sent this OTP to the bot " + OTP);
        try {
            mailSender.send(message);
        } catch (Exception e){
            return false;
        }
        return true;
    }
}