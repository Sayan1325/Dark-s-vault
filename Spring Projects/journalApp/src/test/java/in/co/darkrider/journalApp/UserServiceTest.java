package in.co.darkrider.journalApp;

import in.co.darkrider.journalApp.Entity.User;
import in.co.darkrider.journalApp.Repository.UserEntryRepository;
import in.co.darkrider.journalApp.Service.UserService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest
public class UserServiceTest {
    @Autowired
    private UserEntryRepository UserEntryRepository;


//    @BeforeEach
//    @BeforeAll
//    @AfterEach


    @ParameterizedTest
//    @CsvSource
    @ValueSource(strings = {
            "Dark",
            "Goru"
    })
    public void testfindbyname(String name){
        assertNotNull( UserEntryRepository.findByuserName(name),"failed for"+name);


    }
}
