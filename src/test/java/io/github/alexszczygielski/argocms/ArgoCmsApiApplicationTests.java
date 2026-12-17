package io.github.alexszczygielski.argocms;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class ArgoCmsApiApplicationTests {

  @Test
  void contextLoads() {}
}
