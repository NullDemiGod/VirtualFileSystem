import java.util.HashMap;
import java.lang.StringBuilder;

public class Directory extends FileSystemNode{
    private HashMap<String, FileSystemNode> children;
    
    public Directory(FileSystemNode parentDirectory, String name) {
        super(parentDirectory, name);
        this.children = new HashMap<String, FileSystemNode>();    
    }

    public FileSystemNode addChild(FileSystemNode child) {
        return this.children.put(child.getName(), child);
    }

    public FileSystemNode removeChild(FileSystemNode child) {
        return this.children.remove(child.getName());        
    } 

    public FileSystemNode getChild(String name) {
        return this.children.get(name);
    }

    @Override
    public String displayNode(int indentAmount, int level) {
        String linkString = "|___";
        StringBuilder result = new StringBuilder();
        int threshold = 0;
        result.append(this.getName());
        result.append('\n');
        
        if (!this.children.isEmpty() && level != 0) {
            indentAmount += linkString.length();
            threshold = indentAmount;
        }

        for (FileSystemNode node : this.children.values()) {
            for (int i = 0; i < threshold; i++) {
                result.append(' ');
            }
            result.append(linkString);
            result.append(node.displayNode(indentAmount, level + 1));
            if (node instanceof TextFile) {
                result.append('\n');
            }

        }
        
        return result.toString();
    }
}
