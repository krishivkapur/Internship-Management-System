public enum ApplicationStatus {
    APPLIED,        // Student submitted
    UNDER_REVIEW,   // Company/Staff screening
    OFFERED,        // Company offered (student may accept)
    SUCCESSFUL,     // Company finalized selection (slot consumed)
    REJECTED,       // Rejected by company or staff
    WITHDRAWN,      // Student withdrawal (approved)
    AUTO_WITHDRAWN, // Auto when another application is accepted
    CANCELLED       // Admin cancelled
}