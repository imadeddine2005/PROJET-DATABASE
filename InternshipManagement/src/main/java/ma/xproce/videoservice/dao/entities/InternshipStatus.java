package ma.xproce.videoservice.dao.entities;

public enum InternshipStatus {
    EN_ATTENTE("En attente d'approbation", "warning"),
    
    APPROUVE("Approuvé", "success"),
    
    DESAPPROUVE("Désapprouvé", "danger");

    private final String displayName;
    private final String badgeType;

    InternshipStatus(String displayName, String badgeType) {
        this.displayName = displayName;
        this.badgeType = badgeType;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getBadgeType() {
        return badgeType;
    }
}
