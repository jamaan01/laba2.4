package ad241.pinyazenko.laba24.model;
import jakarta.persistence.*;


@Entity
public class TaxRate {
    @Id
    @GeneratedValue
    private Long id;
    private Double rate;
    private String description;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}