package  com.example.HelloWorld.services;

import com.example.HelloWorld.model.UserDTO; // Fix import !
// import org.springframework.context.annotation.Bean;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.HelloWorld.repository.UserRepository;
import java.util.List;
// @Bean   Elle s'utilise au niveau d'une méthode (souvent dans une classe marquée par @Configuration)
@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public static List<UserDTO> ListOfUsers() {
        return UserRepository.getAllUsers();
    }

}
