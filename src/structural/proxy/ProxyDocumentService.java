package structural.proxy;

public class ProxyDocumentService implements DocumentService{
    private final boolean Authorized;
    private final DocumentService documentService = new RealDocumentService();

    public ProxyDocumentService(boolean authorized) {
        Authorized = authorized;
    }

    @Override
    public void download() {
        if (Authorized) {
            documentService.download();
        } else {
            System.out.println("Access denied.");
        }
    }
}
