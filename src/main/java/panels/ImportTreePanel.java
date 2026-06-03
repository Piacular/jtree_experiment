package panels;

import customJTree.ImportTreeCellRenderer;
import customJTree.MyObject;
import nodeExperiments.ImportTreeNode;
import nodeExperiments.ImportTreeNodeType;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ImportTreePanel extends JPanel {

    private final ImportTreeNode rootNode =
            new ImportTreeNode(ImportTreeNodeType.ROOT, "Root");

    private final ImportTreeNode pendingAdditionsNode =
            new ImportTreeNode(ImportTreeNodeType.HEADER, "Pending Additions");

    private final ImportTreeNode existingObjectsNode =
            new ImportTreeNode(ImportTreeNodeType.HEADER, "Existing Objects");

    private final DefaultTreeModel treeModel =
            new DefaultTreeModel(rootNode);

    private final JTree tree =
            new JTree(treeModel);

    public ImportTreePanel() {
        setLayout(new BorderLayout());

        buildTreeStructure();
        configureTree();
        loadExampleData();
        expandAll();

        add(new JScrollPane(tree), BorderLayout.CENTER);
    }

    private void buildTreeStructure() {
        rootNode.add(pendingAdditionsNode);
        rootNode.add(existingObjectsNode);
    }

    private void configureTree() {
        tree.setRootVisible(false);
        tree.setShowsRootHandles(false);
        tree.setCellRenderer(new ImportTreeCellRenderer());

        tree.setRowHeight(0);

        tree.setBackground(Color.WHITE);
        tree.setFont(new Font("SansSerif", Font.PLAIN, 14));
    }

    private void loadExampleData() {
        List<MyObject> pendingObjects = new ArrayList<>();
        pendingObjects.add(new MyObject("Alpha", true));
        pendingObjects.add(new MyObject("Bravo", true));
        pendingObjects.add(new MyObject("Charlie", true));

        List<MyObject> existingObjects = new ArrayList<>();
        existingObjects.add(new MyObject("Delta", false));
        existingObjects.add(new MyObject("Echo", false));
        existingObjects.add(new MyObject("Zulu", false));

        setPendingObjects(pendingObjects);
        setExistingObjects(existingObjects);
    }

    public void setPendingObjects(List<MyObject> objects) {
        replaceChildren(pendingAdditionsNode, objects);
    }

    public void setExistingObjects(List<MyObject> objects) {
        replaceChildren(existingObjectsNode, objects);
    }

    private void replaceChildren(
            ImportTreeNode parentNode,
            List<MyObject> objects) {

        parentNode.removeAllChildren();

        objects.sort((first, second) -> first.getName().compareToIgnoreCase(second.getName()));

        for (MyObject object : objects) {
            parentNode.add(new ImportTreeNode(object));
        }

        treeModel.reload(parentNode);
        expandAll();
    }

    private void expandAll() {
        tree.expandPath(new TreePath(rootNode.getPath()));

        for (int row = 0; row < tree.getRowCount(); row++) {
            tree.expandRow(row);
        }
    }

    public MyObject getSelectedObject() {
        Object selectedNode = tree.getLastSelectedPathComponent();

        if (selectedNode instanceof ImportTreeNode) {
            return ((ImportTreeNode) selectedNode).getObject();
        }

        return null;
    }

    public boolean selectedObjectCanBeRemoved() {
        MyObject selectedObject = getSelectedObject();
        return selectedObject != null && selectedObject.isRemovable();
    }
}