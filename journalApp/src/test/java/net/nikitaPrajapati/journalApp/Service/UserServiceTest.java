package net.nikitaPrajapati.journalApp.Service;

import net.nikitaPrajapati.journalApp.entity.User;
import net.nikitaPrajapati.journalApp.repository.UserRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.SQLTransactionRollbackException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {
    @Autowired
    private UserRepository userRepository;


    @BeforeEach
    @BeforeAll
    @AfterAll

    @Disabled
    @Test
    public void testFindByUserName(){
        User user = userRepository.findByUserName("ram");
        assertTrue(!user.getJournalEntries().isEmpty());
    }
    @ParameterizedTest
    @ValueSource/*@EnumSource@ArgumentsSource*/(strings = {
           "ram",
           "shyam",
           "nikita"
    })
    public void testFindByName(String name){
        assertNotNull(userRepository.findByUserName(name));
    }



    @ParameterizedTest
    @CsvSource({
           "1,1,2",
           "2,10,12",
           "3,3,9  "
    })
    public  void test(int a,int b, int expected){
        assertEquals(expected, a+b);
    }
}
