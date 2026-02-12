package entities;

public class demandes {
    private int id;
    private String employee_id;
    private String sujet;
    private String body;
    private String type;
    private String attachments;

    public demandes() {
    }

    public demandes(int id, String employee_id, String sujet, String body, String type, String attachments) {
        this.id = id;
        this.employee_id = employee_id;
        this.sujet = sujet;
        this.body = body;
        this.type = type;
        this.attachments = attachments;
    }

    public demandes(String employee_id, String sujet, String body, String type, String attachments) {
        this.employee_id = employee_id;
        this.sujet = sujet;
        this.body = body;
        this.type = type;
        this.attachments = attachments;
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

    public String getSujet() {
        return sujet;
    }

    public void setSujet(String sujet) {
        this.sujet = sujet;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAttachments() {
        return attachments;
    }

    public void setAttachments(String attachments) {
        this.attachments = attachments;
    }
}
