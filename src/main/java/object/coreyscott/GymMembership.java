package object.coreyscott;

public class GymMembership {

    private String memberName;
    private String membershipId;
    private String membershipType;
    private boolean active;
    private int monthsRemaining;

    public GymMembership(String memberName, String membershipId,
                         String membershipType, boolean active, int monthsRemaining) {

        setMemberName(memberName);
        setMembershipId(membershipId);
        setMembershipType(membershipType);
        setActive(active);
        setMonthsRemaining(monthsRemaining);
    }

    // getters
    public String getMemberName() {
        return memberName;
    }

    public String getMembershipId() {
        return membershipId;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public boolean isActive() {
        return active;
    }

    public int getMonthsRemaining() {
        return monthsRemaining;
    }

    // setters
    public void setMemberName(String memberName) {
        if (memberName == null || memberName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.memberName = memberName;
    }

    public void setMembershipId(String membershipId) {
        if (membershipId == null || membershipId.isBlank()) {
            throw new IllegalArgumentException("Membership ID cannot be blank");
        }
        this.membershipId = membershipId;
    }

    public void setMembershipType(String membershipType) {
        if (membershipType == null || membershipType.isBlank()) {
            throw new IllegalArgumentException("Membership type cannot be blank");
        }
        this.membershipType = membershipType;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setMonthsRemaining(int monthsRemaining) {
        if (monthsRemaining < 0) {
            throw new IllegalArgumentException("Months cannot be negative");
        }
        this.monthsRemaining = monthsRemaining;
    }

    // custom method 1
    public void cancelMembership() {
        active = false;
    }

    // custom method 2
    public void renewMembership(int months) {
        if (months <= 0) {
            throw new IllegalArgumentException("Renew months must be positive");
        }

        monthsRemaining += months;
        active = true;
    }

}
