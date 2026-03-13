package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

class VisitTests {

	@Test
	void defaultDateIsTodayAndDescription() {
		Visit visit = new Visit();
		LocalDate today = LocalDate.now();
		// the default constructor sets the date to now
		assertEquals(today, visit.getDate());

		visit.setDescription("Routine check");
		assertEquals("Routine check", visit.getDescription());
	}

}
