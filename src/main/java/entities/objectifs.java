package entities;

import java.time.LocalDate;

public class objectifs {
    private int id;
    private String listeTaches;
    private String objectifDescription;
    private String priority;
    private LocalDate dateDebut;
    private LocalDate deadline;

    public objectifs() {
    }

    public objectifs(int id, String listeTaches, String objectifDescription, String priority, LocalDate dateDebut, LocalDate deadline) {
        this.id = id;
        this.listeTaches = listeTaches;
        this.objectifDescription = objectifDescription;
        this.priority = priority;
        this.dateDebut = dateDebut;
        this.deadline = deadline;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getListeTaches() {
        return listeTaches;
    }

    public void setListeTaches(String listeTaches) {
        this.listeTaches = listeTaches;
    }

    public String getObjectifDescription() {
        return objectifDescription;
    }

    public void setObjectifDescription(String objectifDescription) {
        this.objectifDescription = objectifDescription;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
}
