package entities;

public class penalbonuses {
    private int id;
    private String employee_id;
    private String type;
    private String penalBonusDescription;
    private String finalDecision;

    public penalbonuses() {
    }

    public penalbonuses(int id, String employee_id, String type, String penalBonusDescription, String finalDecision) {
        this.id = id;
        this.employee_id = employee_id;
        this.type = type;
        this.penalBonusDescription = penalBonusDescription;
        this.finalDecision = finalDecision;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(String employee_id) {
        this.employee_id = employee_id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPenalBonusDescription() {
        return penalBonusDescription;
    }

    public void setPenalBonusDescription(String penalBonusDescription) {
        this.penalBonusDescription = penalBonusDescription;
    }

    public String getFinalDecision() {
        return finalDecision;
    }

    public void setFinalDecision(String finalDecision) {
        this.finalDecision = finalDecision;
    }
}
