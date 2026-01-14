package learning.AutowiredComponent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
@Component This makes NotificationService a Bean managed by Spring.
 */

@Component
public class NotificationService {

  /*
  @Autowired

  is a component, Spring finds the instance it created in Step 1
  and "injects" (plugs) it into this variable.

  You don't see new EmailTool() anywhere. Spring handles the initialization for you.
   */


  @Autowired
  private EmailTool emailTool ;

  public void alertUser() {
    emailTool.send(" Hello from spring");
  }
}
