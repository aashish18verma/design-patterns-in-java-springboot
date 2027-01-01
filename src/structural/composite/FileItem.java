package structural.composite;

public class FileItem implements FileComponent{

    private String name;

    public FileItem(String name) {
        this.name = name;
    }

    @Override
    public void show() {
        System.out.println("File: " + name);
    }
}
