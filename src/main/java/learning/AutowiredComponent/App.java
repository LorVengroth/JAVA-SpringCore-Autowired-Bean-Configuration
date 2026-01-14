package learning.AutowiredComponent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class App {
    public static void main(String[] args) {

        /*
        context.getBean(NotificationService.class): Since you labeled
        the class with @Component, you can ask the Spring context to give
         you the fully prepared object.
         */



        ApplicationContext context = SpringApplication.run(App.class , args);

        /*
        When you call notificationService.alertUser(),
        it works because Spring already successfully "wired" the emailTool into it.
         */



        NotificationService notificationService = context.getBean(NotificationService.class) ;
        notificationService.alertUser();

    }
}
