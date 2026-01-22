package bd.edu.seu.doctors_point.utility;

import bd.edu.seu.doctors_point.model.User;

public class SingletonAuthenticatedUser {
    private static SingletonAuthenticatedUser instance;
    private User authenticatedUser;
    private SingletonAuthenticatedUser() {
    }
    public static SingletonAuthenticatedUser getInstance(){
        if(instance == null){
            instance = new SingletonAuthenticatedUser();
        }
        return instance;
    }
    public User getAuthenticatedUser() {
        return authenticatedUser;
    }

    public void setAuthenticatedUser(User authenticatedUser) {
        this.authenticatedUser = authenticatedUser;
    }
}
