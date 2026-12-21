
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;
import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ArrayList<Character> characters = new ArrayList<>();

            // 8 DATA KARAKTER
            characters.add(
                new Character("Arjuna", CharacterType.WARRIOR, 5)
            );

            characters.add(
                new Character("Merlin", CharacterType.MAGE, 6)
            );

            characters.add(
                new Character("Athena", CharacterType.ARCHER, 4)
            );

            characters.add(
                new Character("Gatotkaca", CharacterType.WARRIOR, 8)
            );

            characters.add(
                new Character("Morgana", CharacterType.MAGE, 5)
            );

            characters.add(
                new Character("Robin", CharacterType.ARCHER, 8)
            );

            characters.add(
                new Character("Aurora", CharacterType.HEALER, 3)
            );

            characters.add(
                new Character("Leonidas", CharacterType.WARRIOR, 7)
            );

            // MENAMPILKAN MAIN WINDOW
            MainWindow window = new MainWindow(characters);

            window.setVisible(true);
        });
    }
}
