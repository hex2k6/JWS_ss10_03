package re.bai3_ss10.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.bai3_ss10.entity.WarehouseKeeper;

public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {
}