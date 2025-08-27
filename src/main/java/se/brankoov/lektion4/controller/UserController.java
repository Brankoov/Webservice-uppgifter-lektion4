package se.brankoov.lektion4.controller;


import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import se.brankoov.lektion4.model.CustomUser;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//@ResponseBody //Sends a result (JSON/HTML)
//@Component // Enables naming of stereotype annotations (service, repository, rescontroller) Activation of class pathscanning
//@Controller // Is a specialized @Component for classpath scanning and mapping
@RestController //Contains @ResponseBody & Controller
public class UserController {

    List<CustomUser> userList = new ArrayList<>(

            List.of(
                    new CustomUser("Benny","456",true),
                    new CustomUser("Frida","123",true),
                    new CustomUser("Olle","rty",true),
                    new CustomUser("Arvid","qwe",true)
            )

    );

    @GetMapping("/v1/userList")
    public List<CustomUser> getUserList() {

        return userList;
    }

    //Requestparam Vs PathVaraiable
    //RequestParam when the value is optional
    // Example: localhost:8080/products/shirts?color=blue

    //Pathvariable when the value is required to proceed
    //Example: localhost:8080/auth/userId/13231/processPayment/
    @DeleteMapping("/v1/{username}")
    public CustomUser deleteUser(@PathVariable("username") String username) {

        CustomUser customUserToBeDeleted;

        for (int i = 0; i < userList.size(); i++) {
            if (Objects.equals(userList.get(i).username(), username)) {
                customUserToBeDeleted = userList.get(i);
                userList.remove(customUserToBeDeleted);

                return customUserToBeDeleted;
            }
        }
        return null;
    }
}
