package framework.utils;
import com.github.javafaker.Faker;
import com.github.javafaker.Name;
import com.github.javafaker.service.FakeValuesService;
import com.github.javafaker.service.RandomService;
import framework.models.UserDto;
import framework.models.UserEntry;
import framework.models.UsersWrapper;
import tools.jackson.databind.ObjectMapper;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;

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
                .filter(user -> username != null && username.equals(user.getUsername()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Username not found: " + username));
    }

    public String createFakeUser() {
        Faker faker = new Faker();
        return faker.name().username();
    }
    public String createFakePassword() {
        FakeValuesService fvs = new FakeValuesService(new Locale("pl-PL"), new RandomService());
        String fakePassword = fvs.bothify("?##??#?#?#?#?#?#?");
        return fakePassword;
    }
}
