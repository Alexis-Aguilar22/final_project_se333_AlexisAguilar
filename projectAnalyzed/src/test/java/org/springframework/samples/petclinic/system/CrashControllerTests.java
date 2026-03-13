package org.springframework.samples.petclinic.system;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CrashControllerTests {

	@Test
	void triggerExceptionThrows() {
		CrashController cc = new CrashController();
		assertThrows(RuntimeException.class, cc::triggerException);
	}

}