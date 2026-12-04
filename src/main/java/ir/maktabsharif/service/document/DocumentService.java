package ir.maktabsharif.service.document;

import ir.maktabsharif.model.Document;
import ir.maktabsharif.repository.DocumentRepository;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    @PreFilter(
            value = "filterObject.ownerUsername == authentication.name",
            filterTarget = "documents"
    )
    public List<Document> saveDocuments(List<Document> documents) {
        return documentRepository.saveAll(documents);
    }

    @PostFilter("filterObject.ownerUsername == authentication.name")
    public List<Document> findAllDocuments() {
        return documentRepository.findAll();
    }

    @Secured("ROLE_ADMIN")
    public void deleteAllDocuments() {
        documentRepository.deleteAll();
    }
}

