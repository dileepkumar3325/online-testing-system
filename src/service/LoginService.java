package service;

public class LoginService {

    public boolean login(String username, String password) {

        if(username.equals("dileep")
                && password.equals("3325kd")) {

            return true;
        }

        return false;
    }
}
