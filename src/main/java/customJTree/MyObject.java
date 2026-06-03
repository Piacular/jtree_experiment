package customJTree;


public class MyObject {

    private final String name;
    private final boolean removable;

    public MyObject(String name, boolean removable) {
        this.name = name;
        this.removable = removable;
    }

    public String getName() {
        return name;
    }

    public boolean isRemovable() {
        return removable;
    }

    @Override
    public String toString() {
        return name;
    }
}
