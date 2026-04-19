package isp.lab7.safehome;

public class SafeHome {

    public static void main(String[] args) {
        DoorLockController doorLockController = new DoorLockController();
        doorLockController.addTenant("1234", "Ciurean");
        doorLockController.addTenant("1235", "Ciurean");
        try {
            System.out.println(doorLockController.enterPin("123"));
        } catch (InvalidPin e) {
        }

        try {
            System.out.println(doorLockController.enterPin("123"));
        } catch (InvalidPin e) {
        }

        try {
            System.out.println(doorLockController.enterPin("123"));
        } catch (InvalidPin e) {
        }
        try {
            System.out.println(doorLockController.enterPin("0000"));
        } catch (InvalidPin e) {
        }
    }
}
