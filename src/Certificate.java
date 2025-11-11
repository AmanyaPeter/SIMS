import java.sql.Timestamp;

/**
 * Certificate model class for SIMS2
 */
public class Certificate {
    private int certificateId;
    private int studentId;
    private String certificateName;
    private CertificateType certificateType;
    private Timestamp issuedDate;
    private String filePath;
    private boolean isDownloaded;
    
    public enum CertificateType {
        COMPLETION("completion"),
        ACHIEVEMENT("achievement"),
        PARTICIPATION("participation");
        
        private final String value;
        
        CertificateType(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
        
        public static CertificateType fromString(String value) {
            for (CertificateType type : CertificateType.values()) {
                if (type.value.equalsIgnoreCase(value)) {
                    return type;
                }
            }
            return COMPLETION; // Default
        }
    }
    
    // Constructors
    public Certificate() {}
    
    public Certificate(int studentId, String certificateName, CertificateType certificateType) {
        this.studentId = studentId;
        this.certificateName = certificateName;
        this.certificateType = certificateType;
        this.issuedDate = new Timestamp(System.currentTimeMillis());
        this.isDownloaded = false;
    }
    
    // Getters and Setters
    public int getCertificateId() {
        return certificateId;
    }
    
    public void setCertificateId(int certificateId) {
        this.certificateId = certificateId;
    }
    
    public int getStudentId() {
        return studentId;
    }
    
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    public String getCertificateName() {
        return certificateName;
    }
    
    public void setCertificateName(String certificateName) {
        this.certificateName = certificateName;
    }
    
    public CertificateType getCertificateType() {
        return certificateType;
    }
    
    public void setCertificateType(CertificateType certificateType) {
        this.certificateType = certificateType;
    }
    
    public Timestamp getIssuedDate() {
        return issuedDate;
    }
    
    public void setIssuedDate(Timestamp issuedDate) {
        this.issuedDate = issuedDate;
    }
    
    public String getFilePath() {
        return filePath;
    }
    
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    
    public boolean isDownloaded() {
        return isDownloaded;
    }
    
    public void setDownloaded(boolean downloaded) {
        isDownloaded = downloaded;
    }
    
    @Override
    public String toString() {
        return "Certificate{" +
                "certificateId=" + certificateId +
                ", studentId=" + studentId +
                ", certificateName='" + certificateName + '\'' +
                ", certificateType=" + certificateType +
                ", issuedDate=" + issuedDate +
                ", isDownloaded=" + isDownloaded +
                '}';
    }
}
