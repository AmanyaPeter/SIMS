package service;

import model.Certificate;
import repository.CertificateRepository;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class CertificateService {
    private final CertificateRepository certificateRepository;
    
    public CertificateService() {
        this.certificateRepository = new CertificateRepository();
    }
    
    public Certificate generateCertificate(int studentId, String studentName, String courseName, String issuerName) {
        Certificate certificate = new Certificate();
        certificate.setStudentId(studentId);
        certificate.setStudentName(studentName);
        certificate.setCourseName(courseName);
        certificate.setIssueDate(new Date());
        certificate.setCertificateNumber(generateCertificateNumber());
        certificate.setIssuerName(issuerName);
        
        // Save to database
        return certificateRepository.save(certificate);
    }
    
    public List<Certificate> getStudentCertificates(int studentId) {
        return certificateRepository.findByStudentId(studentId);
    }
    
    public Certificate getCertificateById(int certificateId) {
        return certificateRepository.findById(certificateId);
    }
    
    private String generateCertificateNumber() {
        // Generate a unique certificate number
        return "CERT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
