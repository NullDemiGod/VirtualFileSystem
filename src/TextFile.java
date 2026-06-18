public class TextFile extends FileSystemNode {

    private int fileSize;
    private boolean isReadOnly;
    private String content;

    public TextFile(FileSystemNode parentDirectory, String name, boolean isReadOnly, String content) {
        super(parentDirectory, name);
        this.isReadOnly = isReadOnly;
        this.content = content;
        this.fileSize = content.length();
    }


    public int getFileSize() {
        return this.fileSize;
    }

    public boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    public String getContent() {
        return this.content;
    }

    public void setIsReadOnly(boolean isReadOnly) {
        this.isReadOnly = isReadOnly;
    } 

    public void setContent(String content) {
        this.content = content;
        this.fileSize = content.length();
    }

    @Override
    public String displayNode(int indentAmount, int level) {
        return this.getName();
    }
}
