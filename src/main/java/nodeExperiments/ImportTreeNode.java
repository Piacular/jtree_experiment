package nodeExperiments;

import customJTree.MyObject;

import javax.swing.tree.DefaultMutableTreeNode;

public class ImportTreeNode extends DefaultMutableTreeNode {

    private final ImportTreeNodeType nodeType;
    private final String displayName;

    public ImportTreeNode(ImportTreeNodeType nodeType, String displayName) {
        super(displayName);
        this.nodeType = nodeType;
        this.displayName = displayName;
    }

    public ImportTreeNode(MyObject object) {
        super(object);
        this.nodeType = ImportTreeNodeType.OBJECT;
        this.displayName = object.getName();
    }

    public ImportTreeNodeType getNodeType() {
        return nodeType;
    }

    public String getDisplayName() {
        return displayName;
    }

    public MyObject getObject() {
        Object userObject = getUserObject();

        if (userObject instanceof MyObject) {
            return (MyObject) userObject;
        }

        return null;
    }

    public boolean isObjectNode() {
        return nodeType == ImportTreeNodeType.OBJECT;
    }

    public boolean isHeaderNode() {
        return nodeType == ImportTreeNodeType.HEADER;
    }

    @Override
    public String toString() {
        return displayName;
    }
}