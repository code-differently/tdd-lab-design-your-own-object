package object.example.bobbymoney;

public class AiSoftware {
    private String aiName;
    private String coachType;
    private String teachingStyle;
    private double minimumTimeSpent;
    private String timeFrame;

    public AiSoftware(String aiName, String coachType, String teachingStyle,
                      double minimumTimeSpent, String timeFrame) {
        if (minimumTimeSpent < 0.5) {
            throw new IllegalArgumentException("Minimum time spent must be at least 0.5 hours (30 minutes).");
        }
        this.aiName = aiName;
        this.coachType = coachType;
        this.teachingStyle = teachingStyle;
        this.minimumTimeSpent = minimumTimeSpent;
        this.timeFrame = timeFrame;
    }

    public String getAiName()
    {
        return aiName; }


    public String getCoachType()
    {
        return coachType; }


    public String getTeachingStyle()
    {
        return teachingStyle; }


    public double getMinimumTimeSpent()
    {
        return minimumTimeSpent; }


    public String getTimeFrame()
    {
        return timeFrame; }

    public void setAiName(String aiName)
    { this.aiName = aiName; }


    public void setCoachType(String coachType)
    {
        this.coachType = coachType;
    }


    public void setTeachingStyle(String teachingStyle)
    {
        this.teachingStyle = teachingStyle;
    }


    public void setTimeFrame(String timeFrame)
    {
        this.timeFrame = timeFrame;
    }


    public void setMinimumTimeSpent(double minimumTimeSpent) {
        if (minimumTimeSpent < 0.5) {
            throw new IllegalArgumentException("Minimum time spent must be at least 0.5 hours (30 minutes).");
        }
        this.minimumTimeSpent = minimumTimeSpent;
    }

    public String getSummary() {
        return aiName + " is a " + coachType + " coach using the "
                + teachingStyle + " method for " + timeFrame + ".";
    }

    public double calculateTotalHours(int sessions) {
        if (sessions <= 0) {
            throw new IllegalArgumentException("Sessions must be greater than zero.");
        }
        return minimumTimeSpent * sessions;
    }
}