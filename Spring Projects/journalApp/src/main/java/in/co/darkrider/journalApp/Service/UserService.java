package in.co.darkrider.journalApp.Service;

import in.co.darkrider.journalApp.Entity.User;
import in.co.darkrider.journalApp.Repository.UserEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    private static final PasswordEncoder PasswordEncoder = new BCryptPasswordEncoder();


    @Autowired
    private UserEntryRepository UserEntryRepository;




    public User saveNewEntry(User user) {
        user.setPassword(PasswordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER"));
        return UserEntryRepository.save(user);
    }

    public User saveAdmin(User user) {
        user.setPassword(PasswordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER","ADMIN"));
        return UserEntryRepository.save(user);
    }

    public User saveEntry(User user) {

        return UserEntryRepository.save(user);
    }

    public List<User> getAll() {
        return UserEntryRepository.findAll();
    }

    public Optional<User> FindbyID(ObjectId ID) {
        return UserEntryRepository.findById(ID);
    }
    public void Delete(ObjectId ID){
        UserEntryRepository.deleteById(ID);
    }

    public User FindByName(String username) {
        return UserEntryRepository.findByuserName(username);
    }
    public User DeleteByName(String username){

        return UserEntryRepository.deleteByuserName(username);
    }
}
