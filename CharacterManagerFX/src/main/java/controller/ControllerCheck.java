package controller;

import java.lang.reflect.Method;

public class ControllerCheck {
    public static void main(String[] args) {
        try {
            MainController controller = new MainController();
            System.out.println("Instansiasi MainController berhasil: " + controller.getClass().getName());

            Method initMethod = MainController.class.getDeclaredMethod("initialize");
            Method addMethod = MainController.class.getDeclaredMethod("handleAddCharacter");

            System.out.println("Method wajib ditemukan: " + initMethod.getName() + "(), " + addMethod.getName() + "()");
            System.out.println("Status Controller: SIAP DIHUBUNGKAN KE FXML.");
        } catch (Exception e) {
            System.err.println("Gagal memverifikasi MainController: " + e.getMessage());
            e.printStackTrace();
        }
    }
}