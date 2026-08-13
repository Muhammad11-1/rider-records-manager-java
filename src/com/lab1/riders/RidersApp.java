// Author: Muhammad Shahzaib
// COMP228 - Lab 1
package com.lab1.riders;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/** Desktop form for saving and viewing food delivery rider details. */
public class RidersApp extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final String FORM_CARD = "form";
    private static final String DETAILS_CARD = "details";
    private static final Color NAVY = new Color(25, 63, 98);
    private static final Color BLUE = new Color(34, 112, 186);
    private static final Path RECORD_FILE = projectFolder().resolve("RiderRecords.xlsx");

    private final java.awt.CardLayout cards = new java.awt.CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JTextField riderIdField = new JTextField(18);
    private final JTextField nameField = new JTextField(18);
    private final JTextField areaField = new JTextField(18);
    private final JTextField vehicleField = new JTextField(18);
    private final JTextField deliveriesField = new JTextField(18);
    private final JLabel detailsLabel = new JLabel();

    public RidersApp() {
        setTitle("RiderHub | Food Delivery Rider Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(610, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        content.add(createFormPanel(), FORM_CARD);
        content.add(createDetailsPanel(), DETAILS_CARD);
        setContentPane(content);
    }

    private JPanel createFormPanel() {
        JPanel panel = basePanel();
        panel.add(createHeader("RiderHub", "Create a food delivery rider profile"), BorderLayout.NORTH);
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 6, 7, 6);
        c.anchor = GridBagConstraints.WEST;
        addField(form, c, 0, "Rider ID *", riderIdField);
        addField(form, c, 1, "Rider Name *", nameField);
        addField(form, c, 2, "Delivery Area *", areaField);
        addField(form, c, 3, "Vehicle Type *", vehicleField);
        addField(form, c, 4, "Total Deliveries *", deliveriesField);

        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.add(createButton("Save & Confirm", e -> confirmDetails(), true));
        actions.add(createButton("View All Riders", e -> showAllRiders(), false));
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        c.insets = new Insets(20, 6, 0, 6);
        form.add(actions, c);
        panel.add(form, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createDetailsPanel() {
        JPanel panel = basePanel();
        panel.add(createHeader("Rider Saved", "The details below were added to RiderRecords.xlsx"), BorderLayout.NORTH);
        detailsLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));
        detailsLabel.setVerticalAlignment(SwingConstants.TOP);
        detailsLabel.setOpaque(true);
        detailsLabel.setBackground(Color.WHITE);
        detailsLabel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(205, 217, 229)),
                BorderFactory.createEmptyBorder(18, 22, 18, 22)));
        panel.add(detailsLabel, BorderLayout.CENTER);
        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.add(createButton("OK — Add Another Rider", e -> returnToForm(), true));
        actions.add(createButton("View All Riders", e -> showAllRiders(), false));
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel basePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 18));
        panel.setBackground(new Color(245, 248, 252));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 46, 28, 46));
        return panel;
    }

    private JPanel createHeader(String title, String subtitle) {
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 3));
        header.setOpaque(false);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 27));
        titleLabel.setForeground(NAVY);
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(85, 98, 112));
        header.add(titleLabel); header.add(subtitleLabel);
        return header;
    }

    private JButton createButton(String text, java.awt.event.ActionListener action, boolean primary) {
        JButton button = new AppButton(text, primary);
        button.setPreferredSize(new Dimension(primary ? 190 : 160, 38));
        button.addActionListener(action);
        return button;
    }

    private void addField(JPanel panel, GridBagConstraints c, int row, String label, JTextField field) {
        JLabel fieldLabel = new JLabel(label + ":");
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        c.gridx = 0; c.gridy = row; c.gridwidth = 1; c.weightx = 0; c.fill = GridBagConstraints.NONE;
        panel.add(fieldLabel, c);
        c.gridx = 1; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, c);
    }

    private void confirmDetails() {
        try {
            List<String> errors = validateForm();
            if (!errors.isEmpty()) {
                JOptionPane.showMessageDialog(this, "<html><b>Please correct the following:</b><br>• " + String.join("<br>• ", errors) + "</html>",
                        "Check Your Details", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = positiveNumber(riderIdField.getText(), "Rider ID");
            int deliveries = positiveNumber(deliveriesField.getText(), "Total Deliveries");
            String name = requiredText(nameField.getText(), "Rider Name");
            String area = requiredText(areaField.getText(), "Delivery Area");
            String vehicle = requiredText(vehicleField.getText(), "Vehicle Type");
            Riders rider = new Riders(id, name, area, vehicle, deliveries);
            RiderWorkbook.add(new RiderRecord(rider));
            detailsLabel.setText("<html><b>Rider ID:</b> " + rider.getRiderId() + "<br><br><b>Rider Name:</b> "
                    + escapeHtml(rider.getRiderName()) + "<br><br><b>Delivery Area:</b> " + escapeHtml(rider.getDeliveryArea())
                    + "<br><br><b>Vehicle Type:</b> " + escapeHtml(rider.getVehicleType())
                    + "<br><br><b>Total Deliveries:</b> " + rider.getTotalDeliveries() + "</html>");
            cards.show(content, DETAILS_CARD);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Check Your Details", JOptionPane.WARNING_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "The Excel file could not be saved:\n" + e.getMessage(), "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private List<String> validateForm() {
        List<String> errors = new ArrayList<>();
        if (riderIdField.getText().trim().isEmpty()) errors.add("Rider ID is required.");
        else if (!isNonNegativeWholeNumber(riderIdField.getText())) errors.add("Rider ID must be a whole number (0 or greater).");
        if (nameField.getText().trim().isEmpty()) errors.add("Rider Name is required.");
        if (areaField.getText().trim().isEmpty()) errors.add("Delivery Area is required.");
        if (vehicleField.getText().trim().isEmpty()) errors.add("Vehicle Type is required.");
        if (deliveriesField.getText().trim().isEmpty()) errors.add("Total Deliveries is required.");
        else if (!isNonNegativeWholeNumber(deliveriesField.getText())) errors.add("Total Deliveries must be a whole number (0 or greater).");
        return errors;
    }

    private boolean isNonNegativeWholeNumber(String value) {
        try { return Integer.parseInt(value.trim()) >= 0; } catch (NumberFormatException e) { return false; }
    }

    private int positiveNumber(String value, String fieldName) {
        try {
            int number = Integer.parseInt(value.trim());
            if (number < 0) throw new NumberFormatException();
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " is required and must be a whole number (0 or greater).");
        }
    }

    private String requiredText(String value, String fieldName) {
        String trimmed = value.trim();
        if (trimmed.isEmpty()) throw new IllegalArgumentException(fieldName + " is required.");
        return trimmed;
    }

    private void returnToForm() {
        riderIdField.setText(""); nameField.setText(""); areaField.setText(""); vehicleField.setText(""); deliveriesField.setText("");
        cards.show(content, FORM_CARD);
        riderIdField.requestFocusInWindow();
    }

    private void showAllRiders() {
        try {
            List<RiderRecord> records = new ArrayList<>(RiderWorkbook.read());
            String[] columns = { "Rider ID", "Rider Name", "Delivery Area", "Vehicle Type", "Total Deliveries", "Edit", "Delete" };
            DefaultTableModel model = new DefaultTableModel(columns, 0) { private static final long serialVersionUID = 1L;
                @Override public boolean isCellEditable(int row, int column) { return false; } };
            for (RiderRecord record : records) {
                Object[] values = record.values();
                model.addRow(new Object[] { values[0], values[1], values[2], values[3], values[4], "Edit", "Delete" });
            }
            JTable table = new JTable(model);
            table.setRowHeight(34);
            table.setFont(new Font("SansSerif", Font.PLAIN, 13));
            table.getTableHeader().setDefaultRenderer(new HeaderRenderer());
            JFrame viewer = new JFrame("All Saved Riders (" + records.size() + ")");
            table.getColumnModel().getColumn(5).setCellRenderer(new ActionRenderer("Edit", false));
            table.getColumnModel().getColumn(6).setCellRenderer(new ActionRenderer("Delete", true));
            table.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseClicked(java.awt.event.MouseEvent event) {
                    int row = table.rowAtPoint(event.getPoint());
                    int column = table.columnAtPoint(event.getPoint());
                    if (row >= 0 && column == 5) editRecord(row, model, records);
                    if (row >= 0 && column == 6) deleteRecord(row, model, records, viewer);
                }
            });
            viewer.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            viewer.setLayout(new BorderLayout(10, 10));
            viewer.add(new JScrollPane(table), BorderLayout.CENTER);
            viewer.setSize(900, 390);
            viewer.setLocationRelativeTo(this);
            viewer.setVisible(true);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "The Excel file could not be opened:\n" + e.getMessage(), "Open Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editRecord(int row, DefaultTableModel model, List<RiderRecord> records) {
        RiderRecord old = records.get(row);
        JTextField id = new JTextField(old.id), name = new JTextField(old.name), area = new JTextField(old.area);
        JTextField vehicle = new JTextField(old.vehicle), deliveries = new JTextField(old.deliveries);
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        addEditField(form, "Rider ID *", id); addEditField(form, "Rider Name *", name); addEditField(form, "Delivery Area *", area);
        addEditField(form, "Vehicle Type *", vehicle); addEditField(form, "Total Deliveries *", deliveries);
        if (JOptionPane.showConfirmDialog(this, form, "Edit Rider", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;
        try {
            String newId = String.valueOf(positiveNumber(id.getText(), "Rider ID"));
            if (RiderWorkbook.idExists(records, newId, row)) throw new IllegalArgumentException("Rider ID " + newId + " already exists. Please use a unique ID.");
            RiderRecord updated = new RiderRecord(newId, requiredText(name.getText(), "Rider Name"), requiredText(area.getText(), "Delivery Area"),
                    requiredText(vehicle.getText(), "Vehicle Type"), String.valueOf(positiveNumber(deliveries.getText(), "Total Deliveries")));
            records.set(row, updated); RiderWorkbook.write(records);
            Object[] values = updated.values(); for (int column = 0; column < values.length; column++) model.setValueAt(values[column], row, column);
        } catch (IllegalArgumentException e) { JOptionPane.showMessageDialog(this, e.getMessage(), "Check Your Details", JOptionPane.WARNING_MESSAGE); }
        catch (IOException e) { JOptionPane.showMessageDialog(this, "The Excel file could not be updated:\n" + e.getMessage(), "Save Error", JOptionPane.ERROR_MESSAGE); }
    }

    private void deleteRecord(int row, DefaultTableModel model, List<RiderRecord> records, JFrame viewer) {
        if (JOptionPane.showConfirmDialog(this, "Delete rider ID " + records.get(row).id + "?", "Delete Rider", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION) return;
        try {
            records.remove(row); RiderWorkbook.write(records); model.removeRow(row);
            viewer.setTitle("All Saved Riders (" + records.size() + ")");
        } catch (IOException e) { JOptionPane.showMessageDialog(this, "The Excel file could not be updated:\n" + e.getMessage(), "Save Error", JOptionPane.ERROR_MESSAGE); }
    }

    private void addEditField(JPanel panel, String label, JTextField field) { panel.add(new JLabel(label + ":")); panel.add(field); }

    private static String escapeHtml(String value) { return escapeXml(value); }
    private static String escapeXml(String value) { return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;"); }

    /* Eclipse runs compiled classes from this project's bin folder, so its parent is the project folder. */
    private static Path projectFolder() {
        try {
            Path classFolder = Paths.get(RidersApp.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            if (Files.isDirectory(classFolder) && classFolder.getFileName() != null && "bin".equals(classFolder.getFileName().toString())) {
                return classFolder.getParent();
            }
        } catch (Exception ignored) {
            // Fall back to the current working directory if the code location is not available.
        }
        return Paths.get(System.getProperty("user.dir"));
    }

    /** Paints its own text and background so Windows themes cannot hide button labels. */
    private static class AppButton extends JButton {
        private static final long serialVersionUID = 1L;
        private final boolean primary;
        AppButton(String text, boolean primary) {
            super(text); this.primary = primary; setFont(new Font("SansSerif", Font.BOLD, 14));
            setFocusPainted(false); setBorderPainted(false); setContentAreaFilled(false); setOpaque(false); setRolloverEnabled(true);
        }
        @Override protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(primary ? (getModel().isRollover() ? new Color(25, 94, 160) : BLUE) : Color.WHITE);
            g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
            g.setColor(primary ? BLUE : NAVY); g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
            g.setColor(primary ? Color.WHITE : NAVY); g.setFont(getFont());
            int x = (getWidth() - g.getFontMetrics().stringWidth(getText())) / 2;
            int y = (getHeight() - g.getFontMetrics().getHeight()) / 2 + g.getFontMetrics().getAscent();
            g.drawString(getText(), x, y); g.dispose();
        }
    }

    /** Shows a real, readable button in every action cell. Click handling is on the table. */
    private static final class ActionRenderer extends AppButton implements javax.swing.table.TableCellRenderer {
        private static final long serialVersionUID = 1L;
        ActionRenderer(String text, boolean primary) { super(text, primary); setPreferredSize(null); }
        @Override public java.awt.Component getTableCellRendererComponent(JTable table, Object value, boolean selected, boolean focused, int row, int column) {
            setText(String.valueOf(value)); return this;
        }
    }

    /** Draws table headings itself so their text is always visible. */
    private static final class HeaderRenderer extends DefaultTableCellRenderer {
        private static final long serialVersionUID = 1L;
        HeaderRenderer() { setOpaque(true); setHorizontalAlignment(SwingConstants.CENTER); setFont(new Font("SansSerif", Font.BOLD, 13)); }
        @Override public java.awt.Component getTableCellRendererComponent(JTable table, Object value, boolean selected, boolean focused, int row, int column) {
            super.getTableCellRendererComponent(table, value, selected, focused, row, column);
            setText(String.valueOf(value)); setForeground(Color.WHITE); setBackground(NAVY); setBorder(BorderFactory.createEmptyBorder(7, 6, 7, 6)); return this;
        }
    }

    private static final class RiderRecord {
        private final String id, name, area, vehicle, deliveries;
        RiderRecord(Riders rider) { this(String.valueOf(rider.getRiderId()), rider.getRiderName(), rider.getDeliveryArea(), rider.getVehicleType(), String.valueOf(rider.getTotalDeliveries())); }
        RiderRecord(String id, String name, String area, String vehicle, String deliveries) { this.id = id; this.name = name; this.area = area; this.vehicle = vehicle; this.deliveries = deliveries; }
        Object[] values() { return new Object[] { id, name, area, vehicle, deliveries }; }
    }

    /** Creates a standard .xlsx workbook without requiring an external library. */
    private static final class RiderWorkbook {
        private static final String[] HEADERS = { "Rider ID", "Rider Name", "Delivery Area", "Vehicle Type", "Total Deliveries" };
        static void add(RiderRecord record) throws IOException {
            List<RiderRecord> records = read();
            if (idExists(records, record.id, -1)) throw new IllegalArgumentException("Rider ID " + record.id + " already exists. Please use a unique ID.");
            records.add(record); write(records);
        }
        static boolean idExists(List<RiderRecord> records, String id, int ignoredRow) {
            for (int i = 0; i < records.size(); i++) if (i != ignoredRow && records.get(i).id.equals(id)) return true;
            return false;
        }
        static List<RiderRecord> read() throws IOException {
            List<RiderRecord> records = new ArrayList<>();
            if (!Files.exists(RECORD_FILE)) return records;
            try (ZipFile zip = new ZipFile(RECORD_FILE.toFile()); InputStream input = zip.getInputStream(zip.getEntry("xl/worksheets/sheet1.xml"))) {
                if (input == null) return records;
                Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(input);
                NodeList rows = document.getElementsByTagName("row");
                for (int i = 1; i < rows.getLength(); i++) {
                    NodeList cells = ((Element) rows.item(i)).getElementsByTagName("c");
                    if (cells.getLength() >= 5) records.add(new RiderRecord(cellText(cells.item(0)), cellText(cells.item(1)), cellText(cells.item(2)), cellText(cells.item(3)), cellText(cells.item(4))));
                }
            } catch (Exception e) { throw new IOException("RiderRecords.xlsx is not a readable rider workbook.", e); }
            return records;
        }
        private static String cellText(Node cell) { NodeList texts = ((Element) cell).getElementsByTagName("t"); return texts.getLength() == 0 ? "" : texts.item(0).getTextContent(); }
        static void write(List<RiderRecord> records) throws IOException {
            try (OutputStream out = Files.newOutputStream(RECORD_FILE); ZipOutputStream zip = new ZipOutputStream(out)) {
                entry(zip, "[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/><Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/></Types>");
                entry(zip, "_rels/.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/></Relationships>");
                entry(zip, "xl/workbook.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\"><sheets><sheet name=\"Riders\" sheetId=\"1\" r:id=\"rId1\"/></sheets></workbook>");
                entry(zip, "xl/_rels/workbook.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/></Relationships>");
                StringBuilder sheet = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?><worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\"><sheetData>");
                row(sheet, 1, HEADERS);
                for (int i = 0; i < records.size(); i++) { RiderRecord r = records.get(i); row(sheet, i + 2, new String[] { r.id, r.name, r.area, r.vehicle, r.deliveries }); }
                sheet.append("</sheetData></worksheet>");
                entry(zip, "xl/worksheets/sheet1.xml", sheet.toString());
            }
        }
        private static void row(StringBuilder sheet, int rowNumber, String[] values) { sheet.append("<row r=\"").append(rowNumber).append("\">"); for (String value : values) sheet.append("<c t=\"inlineStr\"><is><t>").append(escapeXml(value)).append("</t></is></c>"); sheet.append("</row>"); }
        private static void entry(ZipOutputStream zip, String name, String data) throws IOException { zip.putNextEntry(new ZipEntry(name)); zip.write(data.getBytes(StandardCharsets.UTF_8)); zip.closeEntry(); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) { }
            new RidersApp().setVisible(true);
        });
    }
}
