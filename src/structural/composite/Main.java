package structural.composite;

public class Main {
    public static void main(String[] args) {
        FileComponent file1 = new FileItem("File 1");
        FileComponent file2 = new FileItem("File 2");

        // Create a folder and add files to it
       Folder directory1 = new Folder();
        directory1.addComponent(file1);
        directory1.addComponent(file2);

        FileComponent file3 = new FileItem("File 3");
        Folder directory2 = new Folder();
        directory2.addComponent(file3);

        directory2.addComponent(directory1);

        directory2.show();
    }
}
