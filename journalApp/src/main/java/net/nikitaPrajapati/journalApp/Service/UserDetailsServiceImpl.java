package net.nikitaPrajapati.journalApp.Service;

import net.nikitaPrajapati.journalApp.entity.User;  // apna custom entity User
import net.nikitaPrajapati.journalApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // apne database se user nikal rahe ho
        User user = userRepository.findByUserName(username);

        if (user != null) {

            return org.springframework.security.core.userdetails.User.builder()
                    .username(user.getUserName())
                    .password(user.getPassword())
                    .roles(user.getRoles().toArray(new String[0]))
                    .build();
        } else {

            throw new UsernameNotFoundException("User not found with username: " + username);
        }
    }
}
