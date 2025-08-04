package in.co.darkrider.journalApp.JournalController;

import in.co.darkrider.journalApp.Entity.User;
import in.co.darkrider.journalApp.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService UserService;


    @GetMapping("/health-check")
    public String health() {

        return "OK";
    }

//    @GetMapping
//    public List<?> GetAllUser(@RequestBody String userName) {
//        return UserService.getAll();

//    }


    @PostMapping("/create-user")
    public void CreateUser(@RequestBody User User) {

        UserService.saveNewEntry(User);
    }
}
