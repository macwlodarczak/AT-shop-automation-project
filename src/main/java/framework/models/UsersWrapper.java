package framework.models;

import java.util.List;

public class UsersWrapper {

    private List<UserEntry> users;

    public List<UserEntry> getUsers() {
        return users;
    }

    public void setUsers(List<UserEntry> users) {
        this.users = users;
    }
}