package re.bai3_ss10.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bai3_ss10.entity.WarehouseKeeper;
import re.bai3_ss10.repository.WarehouseKeeperRepository;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class KeeperController {

    private final WarehouseKeeperRepository keeperRepository;

    @PostMapping
    public WarehouseKeeper create(
            @RequestBody WarehouseKeeper keeper
    ) {

        return keeperRepository.save(keeper);
    }
}