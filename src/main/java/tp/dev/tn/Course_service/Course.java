package tp.dev.tn.Course_service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class Course {
    private String id;
    private String title;
    private int hours;

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getHours() {
        return hours;
    }
}
