package learning.AutowiredComponent;


import org.springframework.stereotype.Component;


/*
This tells Spring, "Please create an instance of EmailTool and keep it in your container."
Without this annotation,
 Spring wouldn't know this class exists as a 'Bean', and the next step would fail
 */

@Component
public class EmailTool {


    public void send( String message ){
        System.out.println("Sending email : " + message );
    }



}
