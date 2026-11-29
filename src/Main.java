import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.io.*;
import java.awt.color.*;
/*
Main class

This holds all of the UI elements, and the save/load features.

I tried to group together all actions done to similar style
components (all labels in one place, all text fields in one
place, etc.) to increase readability.

Commit 2: I added the save button, which uses PrintWriter
to save to data file, data.txt

Commit 3: Added the load button, which uses BufferedReader to
clear the current list and populate it with content from
the data file, data.txt

Commit 4: Made the app load up the content in the data.txt
file on app startup.

Commit 5: added display model sorting based on: None, Name, and Damage
includes implementation of sortingComboBox, and a method
at the bottom which sorts the display model. Also added notifyUserOfProblems
functionality - this notifies the user if they entered something
incorrectly, or something is not functioning as intended.
This is implemented as a standard label, and positioned after
any area of confusion/correction.
 */
static String sortBy = "";
static ArrayList<Card> container = new ArrayList<>();
public static void main(String[] args) {
    //Use an EDT to handle UI stuff. This
    //helps future-proof this by adding room for threading
    //if implemented in the future
    SwingUtilities.invokeLater(() -> {
        //basic initialization and component creation

        //create colors
        //this pallet was created using coolors.co
        Color thistle = new Color(226, 207,234);
        Color lavenderPurple = new Color(160,108,213);
        Color deepLilac = new Color(98,71,170);
        Color deepSpaceBlue = new Color(16,43,63);
        Color evergreen = new Color(6,6,38);
        //create colors - end

       Components.frame = new JFrame("Pokemon Database");
        Components.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Components.frame.setLayout(new BorderLayout());
        Components.frame.setSize(700,800);


        Components.panel = new JPanel(new FlowLayout());
        Components.panel.setBackground(deepSpaceBlue);
        Components.lowerPanel = new JPanel(new FlowLayout());
        Components.lowerPanel.setBackground(deepSpaceBlue);

        Components.nameLabel = new JLabel("Name: ");
        Components.nameLabel.setForeground(thistle);
        Components.typeLabel = new JLabel("Type: ");
        Components.typeLabel.setForeground(thistle);
        Components.damageLabel = new JLabel("Damage: ");
        Components.damageLabel.setForeground(thistle);
        Components.setLabel = new JLabel("Set: ");
        Components.setLabel.setForeground(thistle);
        Components.variantLabel = new JLabel("Variant: ");
        Components.variantLabel.setForeground(thistle);

        Components.notifyUserOfProblems = new JLabel("Any errors will appear here!");
        Components.notifyUserOfProblems.setForeground(Color.CYAN);

        Components.sortingComboLabel = new JLabel("Sort by:");
        Components.sortingComboLabel.setForeground(thistle);

        Components.nameField = new JTextField();
        Components.nameField.setColumns(5);
        Components.nameField.setBackground(deepSpaceBlue);
        Components.nameField.setForeground(thistle);
        Components.typeField = new JTextField();
        Components.typeField.setColumns(5);
        Components.typeField.setBackground(deepSpaceBlue);
        Components.typeField.setForeground(thistle);
        Components.damageField = new JTextField();
        Components.damageField.setColumns(5);
        Components.damageField.setBackground(deepSpaceBlue);
        Components.damageField.setForeground(thistle);
        Components.setField = new JTextField();
        Components.setField.setColumns(5);
        Components.setField.setBackground(deepSpaceBlue);
        Components.setField.setForeground(thistle);
        Components.variantField = new JTextField();
        Components.variantField.setColumns(5);
        Components.variantField.setBackground(deepSpaceBlue);
        Components.variantField.setForeground(thistle);


        String[] sortableOptions = {"None", "Name", "Damage"};
        Components.sortingComboBox = new JComboBox<>(sortableOptions);



        DefaultListModel<String> model = new DefaultListModel<>();
        Components.cardsList = new JList<>(model);
        JScrollPane scrollPane = new JScrollPane(Components.cardsList);
        Components.cardsList.setBackground(evergreen);
        Components.cardsList.setForeground(thistle);
        Components.cardsList.setSelectionBackground(thistle);
        Components.cardsList.setSelectionForeground(evergreen);



        //basic initialization and component creation - end

        //load at start
        ArrayList<String> presentWhileStart = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new FileReader("src/data.txt"))) {
            String input = in.readLine();
            while (input != null) {
                presentWhileStart.add(input);
                input = in.readLine();
            }
        } catch (IOException e) {
            //this only fires at the start if data.txt isn't present, which should resolve during a save
        }
        for (int i = 0; i < presentWhileStart.size(); i++) {
            String[] currentItem = presentWhileStart.get(i).split(",");
            container.add(new Card(currentItem[0], currentItem[1], currentItem[2], currentItem[3], currentItem[4]));
        }
        fillModelWithToString(container, model);
        //load at start - end

        //buttons and listeners
        Components.addButton = new JButton("Add");
        Components.addButton.setBackground(deepLilac);
        Components.addButton.setForeground(thistle);
        Components.addButton.addActionListener(e -> {
            Components.notifyUserOfProblems.setText("");
            String name = Components.nameField.getText();
            String type = Components.typeField.getText();
            String damage = Components.damageField.getText();
            /*
            I decided here that name, type, and damage are the
            most important facets of a Pokemon card, at least
            in my experience. This is where I addressed the concerns
            talked about in the card class. Variant and set are
            optional.

            This is error-handling - errors in input
            are "caught" and not allowed to manifest
            in the actual database.

             */
            if (!name.equals("") && !type.equals("") && !damage.equals("")){
                String set = Components.setField.getText();
                if (set.equals("")){
                    set = "Unknown";
                    Components.notifyUserOfProblems.setText("Set or Variant Empty - set to Unknown");
                }
                String variant = Components.variantField.getText();
                if (variant.equals("")) {
                    variant = "Unknown";
                    Components.notifyUserOfProblems.setText("Set or Variant Empty - set to Unknown");
                }

                int convertDamageToInt = 0;
                try {
                    convertDamageToInt = Integer.parseInt(damage);
                } catch (NumberFormatException ex) {
                    Components.notifyUserOfProblems.setText("Damage isn't an integer - set to 0");
                }
                damage = "" + Math.abs(convertDamageToInt); //prevent negative damage values here

                /*
                We add a diagnostic here to make sure none of the
                entries have commas in them - this could lead to the app
                breaking when loading. I chose to truncate the input at
                the comma, (or if the user enters the comma first, set it
                to be unknown). This allows load to correctly create the
                card objects based on what the string contains, and will
                not interfere with the comma system that denotes
                different parameters of the object. This is done for
                simplicity's sake. The code loops over the inputs,
                checks for problematic scenarios, and fixes them
                accordingly.
                 */
                String[] inputs = {name, type, damage, set, variant};
                for (int i = 0; i < inputs.length; i++) {
                    if (inputs[i].contains(",")) {
                        if (inputs[i].indexOf(",") == 0) {
                            inputs[i] = "Unknown";
                        }
                        else {
                            inputs[i] = inputs[i].substring(0,inputs[i].indexOf(","));
                        }
                        Components.notifyUserOfProblems.setText("Entries cannot contain commas! Fixed Appropriately");
                    }
                }

                Card cardToAdd = new Card(inputs[0], inputs[1], inputs[2], inputs[3], inputs[4]);
                /*
                This is why I chose to give Card a toString. Having a string
                representation of the card allows me to skip dealing with
                DefaultListModels with non-string types, something I was unfamiliar
                with. This workaround allows me to have a way to display
                the card using the knowledge I already had.
                 */
                container.add(cardToAdd);
                model.addElement(cardToAdd.toString());

                Components.nameField.setText("");
                Components.typeField.setText("");
                Components.damageField.setText("");
                Components.setField.setText("");
                Components.variantField.setText("");

            }
            else {
                Components.notifyUserOfProblems.setText("Empty Critical Input (Name, Type, or Damage)");
            }
        });


        Components.removeButton = new JButton("Del");
        Components.removeButton.setBackground(deepLilac);
        Components.removeButton.setForeground(thistle);
        Components.removeButton.addActionListener(e -> {
            int selectedIndex = Components.cardsList.getSelectedIndex();
            if (selectedIndex != -1){
                container.remove(selectedIndex);
                model.remove(selectedIndex);
            }
        });

        Components.sortingComboBox.addActionListener(e -> {
            sortBy = (String) Components.sortingComboBox.getSelectedItem();
            /*
            This may seem like a slightly strange addition, but you
            cannot add or delete anything when the list is sorted.
            This is just for safety, as there can be hiccups with indexes
            where stuff is put into the wrong place when it is sorted,
            or incorrect items being removed from the item lists.
            While it is possible to mitigate this, I chose to just
            use a simpler method, and instruct the user about said method.
            To prevent this, I chose to lock the buttons, and unlock
            them when it is no longer sorted.
             */
            if (!sortBy.equals("None")){
                Components.removeButton.setEnabled(false);
                Components.addButton.setEnabled(false);
            }
            else {
                Components.removeButton.setEnabled(true);
                Components.addButton.setEnabled(true);
            }
            sortDefaultModelBySelectedType(model);

        });

        /*
        This controls the save feature. I chose, instead
        of making the card object serializable, to convert
        the contents of each card into a string format,
        then reconstruct the cards by reading the
        data file line by line. I did
        this because I feel it is easier to do, and if need
        be the user can go into the data.txt file and edit
        what they need to themselves
         */
        Components.saveButton = new JButton("Save");
        Components.saveButton.setBackground(deepLilac);
        Components.saveButton.setForeground(thistle);
        Components.saveButton.addActionListener(e -> {
            try (PrintWriter out = new PrintWriter(new FileOutputStream("src/data.txt"))) {
                for (int i = 0; i < container.size(); i++) {
                    out.println(container.get(i).toData());
                }
            } catch (FileNotFoundException ex) {
                /*
                we print an error message to log instead of throwing
                an exception. since saving isn't integral to the
                actual visual structure of the app, and the app
                can still run if the file for saving is not found,
                we don't need to stop the entire program as this
                can be ignored up to a certain point (though, saving
                IS still a very important feature)
                 */
                Components.notifyUserOfProblems.setText("Save Failed!");
            }
        });


        Components.loadButton = new JButton("Load");
        Components.loadButton.setBackground(deepLilac);
        Components.loadButton.setForeground(thistle);
        Components.loadButton.addActionListener(e -> {
            ArrayList<String> blueprintOfCards = new ArrayList<>();
            try (BufferedReader in = new BufferedReader(new FileReader("src/data.txt"))) {
                String input = in.readLine();
                while (input != null) {
                    blueprintOfCards.add(input);
                    input = in.readLine();
                }
                /*
                I chose to keep the same method of reading/writing
                taught in CS180. Here, I clear the two lists that
                hold the cards, container for the card objects and
                model for the card display. I chose to do this because
                it overall looks cleaner when the items loaded in
                are the only ones populating the display, as opposed
                to populating on top of unsaved cards that the user has
                added. If the user wishes to add cards, they can just
                load, add their cards, then save.
                 */
                container.clear();
                model.clear();
            } catch (Exception ex) {
                Components.notifyUserOfProblems.setText("Load Failed!");
            }

            /*
            I chose to create a new object each time, as it is
            easy to re-sync an object whose instance fields
            are merely strings. This allows me to avoid
            dealing with complex readers, and just use the
            simple BufferedReader
             */
            for (int i = 0; i < blueprintOfCards.size(); i++) {
                String[] splitData = blueprintOfCards.get(i).split(",");
                container.add(new Card(splitData[0], splitData[1], splitData[2], splitData[3], splitData[4]));
            }

            fillModelWithToString(container, model);

            /*
            Here, I did this because if we load while a sort is already selected,
            the dropdown will display the wrong sort, as the contents in the
            list are currently unsorted, and if damage was selected, for instance,
            it would be showing incorrect information. To fix this, we will hard
            set the index back to 0 any time the user calls load
             */
            Components.sortingComboBox.setSelectedIndex(0);
        });


        //buttons and listeners - end

        //adding components to panel/frame
        Components.panel.add(Components.nameLabel);
        Components.panel.add(Components.nameField);
        Components.panel.add(Components.typeLabel);
        Components.panel.add(Components.typeField);
        Components.panel.add(Components.damageLabel);
        Components.panel.add(Components.damageField);
        Components.panel.add(Components.setLabel);
        Components.panel.add(Components.setField);
        Components.panel.add(Components.variantLabel);
        Components.panel.add(Components.variantField);
        Components.panel.add(Components.addButton);
        Components.panel.add(Components.removeButton);

        Components.lowerPanel.add(Components.saveButton);
        Components.lowerPanel.add(Components.loadButton);
        Components.lowerPanel.add(Components.sortingComboLabel);
        Components.lowerPanel.add(Components.sortingComboBox);
        Components.lowerPanel.add(Components.notifyUserOfProblems);

        /*
        Here, I could have used any layout in order
        to structure the page. The specific layout I chose
        was BorderLayout, and the reasoning lies in the fact
        that this layout type allows for a simple way
        to create a "heading" kind of feel for the
        panel with the buttons and the text fields.
        The user's eye should naturally be drawn to
        where all of the information is, thus why I used
        the center for the card display.
         */
        Components.frame.add(Components.panel, BorderLayout.NORTH);
        Components.frame.add(scrollPane, BorderLayout.CENTER);
        Components.frame.add(Components.lowerPanel, BorderLayout.SOUTH);
        //adding components to panel/frame - end

        Components.frame.setVisible(true);

    });
}

/*
This helper determines what the correct sort to be used
is, and populates the model with the string output
that is necessary for display after sorting.
 */
public static void sortDefaultModelBySelectedType (DefaultListModel<String> m) {
    if (sortBy.equals("None")) {
        fillModelWithToString(container, m);
    }
    /*
    Here is a bit of a convoluted process. I needed to figure out a way to
    sort Card objects, and preferably simply to reduce complexity. I knew
    ArrayLists had a sort method, so I found a method that would work
    with objects of ArrayLists as opposed to primitives. Using a clone of
    container, I use the sort method with a comparator to compare the
    names (or damage below), and re-order the clone based on this. This
    allows me to keep the original list intact, and perform operations
    on the clone. This allows me to have a way to display the ordered
    form that the user requested.
     */
    else if (sortBy.equals("Name")){
        ArrayList<Card> containerDuplicateNameSort = (ArrayList<Card>) container.clone();
        containerDuplicateNameSort.sort(Comparator.comparing(Card::getCardName));
        fillModelWithToString(containerDuplicateNameSort, m);
    }
    else if (sortBy.equals("Damage")) {
        ArrayList<Card> containerDuplicateDmgSort = (ArrayList<Card>) container.clone();
        containerDuplicateDmgSort.sort(Comparator.comparingInt(Card::getCardDamage));
        fillModelWithToString(containerDuplicateDmgSort, m);
    }
}

/*
This helper loops through the container of Card objects, and fills the model
with the toString of all the cards.
 */
public static void fillModelWithToString (ArrayList<Card> listToConvert, DefaultListModel<String> m) {
    m.clear();
    for (int i = 0; i < listToConvert.size(); i++) {
        m.addElement(listToConvert.get(i).toString());
    }
}



