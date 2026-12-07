import javax.smartcardio.Card;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import com.google.gson.*;
import java.io.FileReader;
import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;

public class Main {

    Gson gson = new GsonBuilder()
            .registerTypeAdapter(Combatant.class, new CombatantDeserializer())
            .setPrettyPrinting()
            .create();


    private final ArrayList<Combatant> orks = new ArrayList<>();
    private final ArrayList<Combatant> spaceMarines = new ArrayList<>();
    private final ArrayList<Combatant> guards = new ArrayList<>();
    public Main() {
        createRosterSublists();
    }
    private String selectedFaction;

    private final JTextArea loreDisplay = new JTextArea(10,30);

    private final JLabel selectionLabel =
            new JLabel("No faction selected");

    private final JTextArea rosterDisplay =
            new JTextArea(7, 28);

    private void createRosterSublists() {

        try {
            JsonObject data = JsonParser.parseReader(
                    new FileReader("units.json")
            ).getAsJsonObject();

            Type combatantListType =
                    new TypeToken<ArrayList<Combatant>>() {}.getType();

            // Orks
            orks.addAll(gson.fromJson(
                    data.getAsJsonArray("orks"),
                    combatantListType
            ));

            // Space Marines
            spaceMarines.addAll(gson.fromJson(
                    data.getAsJsonArray("spaceMarines"),
                    combatantListType
            ));

            // Imperial Guard
            guards.addAll(gson.fromJson(
                    data.getAsJsonArray("guards"),
                    combatantListType
            ));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    private void showGui() {

        JFrame frame = new JFrame("Faction Selection");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 380);
        frame.setLocationRelativeTo(null);

        CardLayout cardLayout = new CardLayout();
        JPanel containerPanel = new JPanel(cardLayout);

        JPanel selectionPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;

        JLabel prompt = new JLabel("Choose your faction:");

        String[] factions = {
                "Orks",
                "SpaceMarines",
                "Guards"
        };

        JComboBox<String> factionPicker = new JComboBox<>(factions);

        JButton selectButton = new JButton("Select Faction");

       selectionPanel.add(prompt, gridBagConstraints);
       gridBagConstraints.gridy = 1;
       selectionPanel.add(factionPicker, gridBagConstraints);
       gridBagConstraints.gridx =2;
       selectionPanel.add(selectButton, gridBagConstraints);

        JPanel lorePanel = new JPanel(new BorderLayout(10,10));
        lorePanel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        loreDisplay.setEditable(false);
        loreDisplay.setLineWrap(true);
        loreDisplay.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(loreDisplay);

        JButton backButton = new JButton("Back/Repick");
        JButton confirmButton = new JButton("Confirm");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(backButton);
        buttonPanel.add(confirmButton);

        lorePanel.add(new JLabel("Faction Overview and roster:"),BorderLayout.NORTH);
        lorePanel.add(scrollPane, BorderLayout.CENTER);
        lorePanel.add(buttonPanel, BorderLayout.SOUTH);

        containerPanel.add(selectionPanel, "SELECTION");
        containerPanel.add(lorePanel, "FACTION LORE");

        selectButton.addActionListener(event -> {
            selectedFaction = (String) factionPicker.getSelectedItem();
            ArrayList<Combatant> chosenRoster = getFactionRoster(selectedFaction);



        });
    }

    private ArrayList<Combatant> getFactionRoster(String faction) {

        switch (faction) {

            case "Orks":
                return orks;

            case "SpaceMarines":
                return spaceMarines;

            case "Guards":
                return guards;

            default:
                return new ArrayList<>();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new Main().showGui()

        );
    }
}