error id: file://<WORKSPACE>/projectAnalyzed/src/test/java/org/springframework/samples/petclinic/owner/OwnerTests.java:java/lang/IllegalArgumentException#
file://<WORKSPACE>/projectAnalyzed/src/test/java/org/springframework/samples/petclinic/owner/OwnerTests.java
empty definition using pc, found symbol in pc: java/lang/IllegalArgumentException#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 2587
uri: file://<WORKSPACE>/projectAnalyzed/src/test/java/org/springframework/samples/petclinic/owner/OwnerTests.java
text:
```scala
package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;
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
		Owner o = new Owner();
		Pet p = new Pet();
		p.setId(12);
		o.addPet(p);
		Visit v = new Visit();
		// null petId
		assertThrows(IllegalArgumentException.class, () -> o.addVisit(null, v));
		// null visit
		assertThrows(IllegalArgumentException.class, () -> o.addVisit(12, null));
		// invalid petId
		assertThrows(IllegalArgumentExcep@@tion.class, () -> o.addVisit(999, v));
		// happy path
		o.addVisit(12, v);
		assertTrue(p.getVisits().contains(v));
	}

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/IllegalArgumentException#