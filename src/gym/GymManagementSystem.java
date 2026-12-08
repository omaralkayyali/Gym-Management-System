package gym;

import gym.ui.LoginFrame;
import gym.ui.Theme;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point of the Gym Management System.
 */
public class GymManagementSystem {

    public static void main(String[] args) {
        setupLookAndFeel();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    // Nimbus is the look and feel NetBeans uses by default.
    private static void setupLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
            UIManager.getLookAndFeelDefaults().put("defaultFont", Theme.NORMAL);
        } catch (Exception ex) {
            // Nimbus is not available: keep the default look and feel.
        }
    }
}
