

public class SongLyric {
    private int lyricID;
    private String name;
    private String currentStep;
    private String status;
    private LinkedList<String> auditors;
    private LinkedList<String> auditorStatuses;
    private LinkedList<String> auditingHistory;
    private boolean formalAuditingFlag;

    /**
     * Constructor for the initialization
     */
    public SongLyric(int lyricID, String name, boolean formalAuditingFlag) {
        this.lyricID = lyricID;
        this.name = name;
        this.formalAuditingFlag = formalAuditingFlag;
        this.currentStep = "Drafting";
        this.status = "Awaiting Auditing";
        this.auditors = new LinkedList<>();
        this.auditorStatuses = new LinkedList<>();
        this.auditingHistory = new LinkedList<>();
    }

    /**
     * Add an auditor to the song lyric and initialize auditor status as "Awaiting Auditing"
     */
    public void addAuditor(String auditor) {
        auditors.add(auditor);
        auditorStatuses.add("Awaiting Auditing");
    }

    /**
     * Check if all auditors approved the song lyric by checking all its auditor statuses for approval
     */
    public boolean allAuditorsApproved() {
        if (auditors.isEmpty()) {
            return false;
        }
        
        for (int i = 0; i < auditorStatuses.size(); i++) {
            if (!auditorStatuses.get(i).equals("Approved")) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Check if any auditor has rejected the song lyric
     */
    public boolean anyAuditorRejected() {
        for (int i = 0; i < auditorStatuses.size(); i++) {
            if (auditorStatuses.get(i).equals("Rejected")) {
                return true;
            }
        }
        return false;
    }

    /**
     * Add auditing (feedback) to the song lyrics' auditing history.
     * Set the auditor statuses due to their feedback as "Approved" or "Rejected".
     */
    public void addAuditing(String auditor, String auditing) {
        auditingHistory.add(auditing);
        
        // Extract auditor name and status from the auditing string
        String[] parts = auditing.split(":");
        String auditorName = parts[0].trim();
        String auditorFeedback = parts[1].trim();
        
        // Update auditor status
        for (int i = 0; i < auditors.size(); i++) {
            if (auditors.get(i).equals(auditorName)) {
                if (auditorFeedback.equals("Approved")) {
                    auditorStatuses.set(i, "Approved");
                } else if (auditorFeedback.equals("Rejected")) {
                    auditorStatuses.set(i, "Rejected");
                }
                break;
            }
        }
    }

    /**
     * Update the song lyrics' status
     */
    public void updateStatus(String status) {
        this.status = status;
    }

    // Getters
    public int getLyricID() {
        return lyricID;
    }

    public String getName() {
        return name;
    }

    public String getCurrentStep() {
        return currentStep;
    }

    public String getStatus() {
        return status;
    }

    public boolean getFormalAuditingFlag() {
        return formalAuditingFlag;
    }

    public String getLatestAuditing() {
        if (auditingHistory.isEmpty()) {
            return "None";
        }
        return auditingHistory.get(auditingHistory.size() - 1);
    }

    // Setters
    public void setCurrentStep(String currentStep) {
        this.currentStep = currentStep;
    }
}