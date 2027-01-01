package structural.proxy;

public class Main {
    public static void main(String[] args) {
        DocumentService documentService = new ProxyDocumentService(true);
        documentService.download();
    }
}
