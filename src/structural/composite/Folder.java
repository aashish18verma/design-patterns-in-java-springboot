package structural.composite;

import java.util.ArrayList;
import java.util.List;

// Composite class representing a folder that can contain files and other folders
public class Folder implements FileComponent{

    private final List<FileComponent> components = new ArrayList<>();

    public void addComponent(FileComponent component){
        components.add(component);
    }

    @Override
    public void show() {
        for (FileComponent component : components) {
            component.show();
        }
    }
}
