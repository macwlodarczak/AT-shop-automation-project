package framework.utils;
import framework.models.UserDto;
import framework.models.UserEntry;
import framework.models.UsersWrapper;
import tools.jackson.databind.ObjectMapper;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class TestDataFactory {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<UserDto> getUsers() throws IOException {

        InputStream input = TestDataFactory.class
                .getClassLoader()
                .getResourceAsStream("users.json");

        if (input == null) {
            throw new FileNotFoundException("users.json not found");
        }

        try (input) {
            UsersWrapper usersWrapper =
                    mapper.readValue(input, UsersWrapper.class);

            return usersWrapper.getUsers().stream()
                    .map(UserEntry::getClient)
                    .toList();
        }
    }

    public UserDto getUserByUsername(String username) throws IOException {
        return getUsers().stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

}
