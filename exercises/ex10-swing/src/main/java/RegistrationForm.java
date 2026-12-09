import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. Right now every component is
 * crammed into a single row. Rearrange the components in {@link #buildForm()} —
 * using nested panels and layout managers (see 4.2) — so the window matches the
 * target screenshot in the notes: the two labelled text fields stacked
 * vertically, with the "Submit" and "Cancel" buttons centred in a row beneath
 * them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel. Change the layout here — the components you need are
   * all present, but they are arranged in a single row rather than stacked.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel form = new JPanel(new GridLayout(3, 1));
    JTextField firstName = new JTextField(12);
    JTextField lastName = new JTextField(12);
    form.add(fieldRow("First name:", firstName));
    form.add(fieldRow("Last name:", lastName));

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
    buttons.add(new JButton("Submit"));
    JButton cancel = new JButton("Cancel");
    cancel.addActionListener(event -> {
      firstName.setText("");
      lastName.setText("");
    });
    buttons.add(cancel);
    form.add(buttons);
    return form;
  }

  private static JPanel fieldRow(String caption, JTextField field) {
    JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER));
    JLabel label = new JLabel(caption);
    label.setLabelFor(field);
    row.add(label);
    row.add(field);
    return row;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
