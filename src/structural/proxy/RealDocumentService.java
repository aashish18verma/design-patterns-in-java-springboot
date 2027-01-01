package structural.proxy;

public class RealDocumentService implements DocumentService{
    @Override
    public void download() {
        System.out.println("Downloading document...");
    }
}
