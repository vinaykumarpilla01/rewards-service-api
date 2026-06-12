package com.rewards;

import com.rewards.services.RewardsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
class RewardsServiceApiApplicationTests {

    @Autowired
    RewardsService rewardsService;

    @Test
    void contextLoads() {
        assert (rewardsService != null);
    }

}
