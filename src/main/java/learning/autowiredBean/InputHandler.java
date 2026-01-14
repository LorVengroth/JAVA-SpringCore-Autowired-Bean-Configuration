package learning.autowiredBean;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class InputHandler {

    @Autowired // Spring give you one thing from the @configuration that match that type " Scanner "
    private Scanner myScanner ;

    @Autowired // Spring give you one thing from the @configuration that match that type " String "
    private String wecomeMessage ;

    public void start(){
        System.out.println(wecomeMessage);
        System.out.println("Enter your name : ");
        String name = myScanner.nextLine() ;
        System.out.println("Hello , " + name );
    }




}
