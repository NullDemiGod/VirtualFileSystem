
public abstract class FileSystemNode {
    private FileSystemNode parentDirectory;
    private String name;

    public FileSystemNode(FileSystemNode parentDirectory, String name) {
        this.parentDirectory = parentDirectory;
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public FileSystemNode getParentDirectory() {
        return this.parentDirectory;
    }

    // We might need this in case we implement move operations
    public void setParentDirectory(FileSystemNode parentDirectory) {
        this.parentDirectory = parentDirectory;
    }

    public abstract String displayNode(int indentAmount, int level);
}
