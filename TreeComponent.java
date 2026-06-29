/*
 * TreeComponent is the parent class for both User and UserGroup.
 * This is the base of the Composite design pattern because the tree can store both single users and groups in the same structure.
 */
public abstract class TreeComponent implements Visitable {
    private final String id;

    protected TreeComponent(String id) {
        this.id = id;
    }

    // Every user and group has a unique ID.
    public String getId() {
        return id;
    }

    // JTree uses this to decide what text to display in the tree.
    @Override
    public String toString() {
        return id;
    }
}
