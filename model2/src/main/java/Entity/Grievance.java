package Entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Grievance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long grievanceId;
    private String title;
    private String category;
    private Date raisedDate;
    private String description;
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private LnTEmployee employee;
    public Grievance() {
    }
    public Grievance(String title, String category, Date raisedDate, String description, LnTEmployee employee) {
        this.title = title;
        this.category = category;
        this.raisedDate = raisedDate;
        this.description = description;
        this.employee = employee;
    }
    public Long getGrievanceId() {
        return grievanceId;
    }
    public void setGrievanceId(Long grievanceId) {
        this.grievanceId = grievanceId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public Date getRaisedDate() {
        return raisedDate;
    }
    public void setRaisedDate(Date raisedDate) {
        this.raisedDate = raisedDate;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LnTEmployee getEmployee() {
        return employee;
    }
    public void setEmployee(LnTEmployee employee) {
        this.employee = employee;
    }
    

    
}
