package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Collections;

class OwnerTests {

	@Test
	void baseEntityAndNamedEntity() {
		Owner o = new Owner();
		assertTrue(o.isNew());
		o.setId(42);
		assertFalse(o.isNew());
		o.setFirstName("Alice");
		o.setLastName("Smith");
		assertEquals("Alice", o.getFirstName());
		assertEquals("Smith", o.getLastName());
	}

	@Test
	void addressCityTelephone() {
		Owner o = new Owner();
		o.setAddress("123 Main St");
		o.setCity("Metroville");
		o.setTelephone("1234567890");
		assertEquals("123 Main St", o.getAddress());
		assertEquals("Metroville", o.getCity());
		assertEquals("1234567890", o.getTelephone());
	}

	@Test
	void addPetOnlyIfNew() {
		Owner o = new Owner();
		Pet pet1 = new Pet();
		pet1.setName("Buddy");
		// pet1 is new -> should be added
		assertTrue(pet1.isNew());
		o.addPet(pet1);
		assertEquals(1, o.getPets().size());

		// mark pet saved
		pet1.setId(1);
		Pet pet2 = new Pet();
		pet2.setId(2); // not new
		pet2.setName("Rex");
		o.addPet(pet2);
		// should not add second since isNew false
		assertEquals(1, o.getPets().size());
	}

	@Test
	void getPetByNameAndId() {
		Owner o = new Owner();
		Pet p1 = new Pet();
		p1.setName("Fluffy");
		// new pet -> id null
		o.addPet(p1);
		assertSame(p1, o.getPet("Fluffy"));
		assertSame(p1, o.getPet("fluffy")); // ignore case
		assertSame(p1, o.getPet("Fluffy", false));
		assertNull(o.getPet("Fluffy", true)); // ignoreNew true excludes new pets

		p1.setId(5);
		assertSame(p1, o.getPet(5));
		assertNull(o.getPet(99));

		// ask by name again with ignoreNew true should now return because not new
		assertSame(p1, o.getPet("Fluffy", true));
	}

	@Test
	void toStringContainsFields() {
		Owner o = new Owner();
		o.setId(7);
		o.setFirstName("John");
		o.setLastName("Doe");
		o.setAddress("1 Elm");
		o.setCity("Town");
		o.setTelephone("0000000000");
		String s = o.toString();
		assertTrue(s.contains("John"));
		assertTrue(s.contains("Doe"));
		assertTrue(s.contains("1 Elm"));
		assertTrue(s.contains("Town"));
		assertTrue(s.contains("0000000000"));
	}

	@Test
	void addVisitValidatesInput() {
		Owner owner = new Owner();
		Visit visit = new Visit();

		assertThrows(IllegalArgumentException.class, () -> owner.addVisit(null, visit));
		assertThrows(IllegalArgumentException.class, () -> owner.addVisit(1, null));
	}

	@Test
	void addVisitThrowsWhenPetNotFound() {
		Owner owner = new Owner();
		Visit visit = new Visit();
		visit.setDescription("Checkup");

		assertThrows(IllegalArgumentException.class, () -> owner.addVisit(999, visit));
	}

	@Test
	void addVisitSuccessfullyAddsToPet() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet); // add while new
		pet.setId(1); // now not new

		Visit visit = new Visit();
		visit.setDescription("Annual checkup");

		owner.addVisit(1, visit);

		assertEquals(1, pet.getVisits().size());
		assertTrue(pet.getVisits().contains(visit));
	}

}
