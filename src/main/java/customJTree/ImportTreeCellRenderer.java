package customJTree;

import nodeExperiments.ImportTreeNode;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.tree.TreeCellRenderer;
import java.awt.*;

public class ImportTreeCellRenderer extends JPanel implements TreeCellRenderer {

    private final JLabel iconLabel = new JLabel();
    private final JLabel textLabel = new JLabel();

    private final Icon objectIcon =
            new CircleIcon(34, new Color(80, 220, 235), Color.BLACK);

    private final Border emptyBorder =
            BorderFactory.createEmptyBorder(4, 8, 4, 8);

    private final Border dividerBorder =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                    BorderFactory.createEmptyBorder(10, 8, 4, 8));

    public ImportTreeCellRenderer() {
        setLayout(new BorderLayout(8, 0));
        setOpaque(true);

        textLabel.setOpaque(false);
        iconLabel.setOpaque(false);

        add(iconLabel, BorderLayout.WEST);
        add(textLabel, BorderLayout.CENTER);
    }

    @Override
    public Component getTreeCellRendererComponent(
            JTree tree,
            Object value,
            boolean selected,
            boolean expanded,
            boolean leaf,
            int row,
            boolean hasFocus) {

        ImportTreeNode node = (ImportTreeNode) value;

        setBorder(emptyBorder);
        setBackground(selected ? UIManager.getColor("Tree.selectionBackground") : tree.getBackground());

        iconLabel.setIcon(null);
        textLabel.setText(node.getDisplayName());
        textLabel.setFont(tree.getFont());
        textLabel.setForeground(selected ? UIManager.getColor("Tree.selectionForeground") : tree.getForeground());

        if (node.isHeaderNode()) {
            renderHeaderNode(tree, node, selected);
        } else if (node.isObjectNode()) {
            renderObjectNode(tree, node, selected);
        }

        return this;
    }

    private void renderHeaderNode(
            JTree tree,
            ImportTreeNode node,
            boolean selected) {

        textLabel.setFont(tree.getFont().deriveFont(Font.BOLD, 15f));

        if ("Existing Objects".equals(node.getDisplayName())) {
            setBorder(dividerBorder);
        }

        iconLabel.setIcon(null);
    }

    private void renderObjectNode(
            JTree tree,
            ImportTreeNode node,
            boolean selected) {

        MyObject object = node.getObject();

        iconLabel.setIcon(objectIcon);
        textLabel.setFont(tree.getFont().deriveFont(Font.PLAIN, 14f));

        if (object != null && !object.isRemovable() && !selected) {
            textLabel.setForeground(Color.GRAY);
        }
    }
}