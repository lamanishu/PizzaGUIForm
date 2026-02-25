import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;

public class PizzaGUIFrame extends JFrame
{
    private JRadioButton thinBtn, regularBtn, deepDishBtn;
    private ButtonGroup crustGroup;

    private JComboBox<String> sizeBox;

    private JCheckBox pepperoni, mushrooms, olives, pineapple, bacon, chocolate;

    private JTextArea orderArea;

    public PizzaGUIFrame() {
        super("Pizza Order");

        JPanel crustPanel = new JPanel();
        crustPanel.setBorder(BorderFactory.createTitledBorder("Choose Crust"));
        thinBtn = new JRadioButton("Thin");
        regularBtn = new JRadioButton("Regular");
        deepDishBtn = new JRadioButton("Deep-dish");

        crustGroup = new ButtonGroup();
        crustGroup.add(thinBtn);
        crustGroup.add(regularBtn);
        crustGroup.add(deepDishBtn);

        crustPanel.add(thinBtn);
        crustPanel.add(regularBtn);
        crustPanel.add(deepDishBtn);

        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(BorderFactory.createTitledBorder("Select Size"));
        String[] sizes = {"Small", "Medium", "Large", "Super"};
        sizeBox = new JComboBox<>(sizes);
        sizePanel.add(sizeBox);

        JPanel toppingPanel = new JPanel();
        toppingPanel.setBorder(BorderFactory.createTitledBorder("Toppings"));
        pepperoni = new JCheckBox("Pepperoni");
        mushrooms = new JCheckBox("Mushrooms");
        olives = new JCheckBox("Olives");
        pineapple = new JCheckBox("Pineapple");
        bacon = new JCheckBox("Bacon");
        chocolate = new JCheckBox("Chocolate");

        toppingPanel.add(pepperoni);
        toppingPanel.add(mushrooms);
        toppingPanel.add(olives);
        toppingPanel.add(pineapple);
        toppingPanel.add(bacon);
        toppingPanel.add(chocolate);

        JPanel orderPanel = new JPanel();
        orderPanel.setBorder(BorderFactory.createTitledBorder("Your Order"));
        orderArea = new JTextArea(12, 40);
        orderArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(orderArea);
        orderPanel.add(scrollPane);

        JPanel buttonPanel = new JPanel();
        JButton orderBtn = new JButton("Order");
        JButton clearBtn = new JButton("Clear");
        JButton quitBtn = new JButton("Quit");

        buttonPanel.add(orderBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(quitBtn);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        topPanel.add(crustPanel);
        topPanel.add(sizePanel);
        topPanel.add(toppingPanel);

        this.setLayout(new BorderLayout(10, 10));
        this.add(topPanel, BorderLayout.NORTH);
        this.add(orderPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);

        orderBtn.addActionListener(e -> generateOrder());
        clearBtn.addActionListener(e -> clearForm());
        quitBtn.addActionListener(e -> quitProgram());

        this.pack();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    private void generateOrder() {
        String crust = "";
        if (thinBtn.isSelected()) crust = "Thin";
        else if (regularBtn.isSelected()) crust = "Regular";
        else if (deepDishBtn.isSelected()) crust = "Deep-dish";

        String size = (String) sizeBox.getSelectedItem();
        double baseCost = switch (size) {
            case "Small" -> 8;
            case "Medium" -> 12;
            case "Large" -> 16;
            case "Super" -> 20;
            default -> 0;
        };

        ArrayList<String> selectedToppings = new ArrayList<>();
        if (pepperoni.isSelected()) selectedToppings.add("Pepperoni");
        if (mushrooms.isSelected()) selectedToppings.add("Mushrooms");
        if (olives.isSelected()) selectedToppings.add("Olives");
        if (pineapple.isSelected()) selectedToppings.add("Pineapple");
        if (bacon.isSelected()) selectedToppings.add("Bacon");
        if (chocolate.isSelected()) selectedToppings.add("Chocolate");

        if (crust.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a crust!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (selectedToppings.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one topping!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double toppingCost = selectedToppings.size() * 1.0;
        double subtotal = baseCost + toppingCost;
        double tax = subtotal * 0.07;
        double total = subtotal + tax;

        StringBuilder receipt = new StringBuilder();
        receipt.append("=========================================\n");
        receipt.append("Type of Crust & Size\tPrice\n");
        receipt.append(crust + " & " + size + "\t$" + baseCost + "\n");
        for (String t : selectedToppings) {
            receipt.append(t + "\t$1.00\n");
        }
        receipt.append("Sub-total:\t$" + String.format("%.2f", subtotal) + "\n");
        receipt.append("Tax:\t$" + String.format("%.2f", tax) + "\n");
        receipt.append("---------------------------------------------------------------------\n");
        receipt.append("Total:\t$" + String.format("%.2f", total) + "\n");
        receipt.append("=========================================\n");

        orderArea.setText(receipt.toString());
    }

    private void clearForm() {
        crustGroup.clearSelection();
        sizeBox.setSelectedIndex(0);
        pepperoni.setSelected(false);
        mushrooms.setSelected(false);
        olives.setSelected(false);
        pineapple.setSelected(false);
        bacon.setSelected(false);
        chocolate.setSelected(false);
        orderArea.setText("");
    }

    private void quitProgram() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to quit?", "Confirm Quit",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}