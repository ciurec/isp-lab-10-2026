package isp.lab6.exercise3;

public class Exercise3 {

    public static void main(String[] args) {
        OnlineStore store = new OnlineStore();
        UserInterface userInterface = new UserInterface(store);
        userInterface.loadInterface();
    }
}
