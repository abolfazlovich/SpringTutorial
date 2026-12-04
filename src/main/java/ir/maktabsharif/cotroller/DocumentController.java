package ir.maktabsharif.cotroller;

import ir.maktabsharif.model.Document;
import ir.maktabsharif.service.document.DocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    public List<Document> saveDocuments(
            @RequestBody List<Document> documents
    ) {
        return documentService.saveDocuments(documents);
    }

    @GetMapping
    public List<Document> getDocuments() {
        return documentService.findAllDocuments();
    }


    @DeleteMapping
    public ResponseEntity<Void> deleteAllDocuments() {
        documentService.deleteAllDocuments();
        return ResponseEntity.noContent().build();
    }


}

