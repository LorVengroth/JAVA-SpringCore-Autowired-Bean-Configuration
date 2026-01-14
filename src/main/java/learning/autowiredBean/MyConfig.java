package learning.autowiredBean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;

@Configuration // let talk it the kickten
public class MyConfig {

    @Bean //  it once thing in the kicten , and this method tell spring execute me and save the result !
    public Scanner myScanner(){
        return new Scanner(System.in);
    }

    @Bean // it also once thing in the kicten
    public String welcomeMessage(){
        return "Welcome to my Spring Application" ;
    }
}
