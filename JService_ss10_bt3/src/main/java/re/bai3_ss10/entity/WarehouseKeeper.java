package re.bai3_ss10.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "warehouse_keepers")
public class WarehouseKeeper {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String staffCode;

    public WarehouseKeeper() {
    }

    public WarehouseKeeper(Long id, String fullName, String staffCode) {
        this.id = id;
        this.fullName = fullName;
        this.staffCode = staffCode;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getStaffCode() {
        return staffCode;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setStaffCode(String staffCode) {
        this.staffCode = staffCode;
    }
}
