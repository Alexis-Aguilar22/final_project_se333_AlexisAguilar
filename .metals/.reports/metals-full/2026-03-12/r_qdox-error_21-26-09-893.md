error id: file://<WORKSPACE>/projectAnalyzed/src/test/java/org/springframework/samples/petclinic/model/ModelTests.java
file://<WORKSPACE>/projectAnalyzed/src/test/java/org/springframework/samples/petclinic/model/ModelTests.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[90,1]

error in qdox parser
file content:
```java
offset: 2650
uri: file://<WORKSPACE>/projectAnalyzed/src/test/java/org/springframework/samples/petclinic/model/ModelTests.java
text:
```scala
package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Collections;
import org.springframework.samples.petclinic.owner.Visit;
import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.samples.petclinic.vet.Vet;
import org.springframework.samples.petclinic.vet.Vets;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.samples.petclinic.owner.PetTypeFormatter;
import org.springframework.samples.petclinic.owner.PetType;
import org.springframework.samples.petclinic.owner.PetTypeRepository;
import java.util.Locale;
import java.util.Optional;
import static org.mockito.Mockito.*;

class ModelTests {

	@Test
	void baseAndNamedEntityBehavior() {
		BaseEntity b = new BaseEntity();
		assertTrue(b.isNew());
		b.setId(100);
		assertFalse(b.isNew());
		NamedEntity n = new NamedEntity();
		n.setName("foo");
		assertEquals("foo", n.getName());
	}

	@Test
	void petProperties() {
		Pet pet = new Pet();
		pet.setBirthDate(LocalDate.of(2020, 1, 1));
		assertEquals(LocalDate.of(2020, 1, 1), pet.getBirthDate());
		PetType type = new PetType();
		type.setName("Dog");
		pet.setType(type);
		assertEquals("Dog", pet.getType().getName());
		assertTrue(pet.getVisits().isEmpty());
		Visit v = new Visit();
		pet.addVisit(v);
		assertTrue(pet.getVisits().contains(v));
	}

	@Test
	void vetSpecialties() {
		Vet vet = new Vet();
		// initially empty
		assertTrue(vet.getSpecialties().isEmpty());
		Specialty s1 = new Specialty();
		s1.setName("s1");
		vet.addSpecialty(s1);
		assertEquals(1, vet.getSpecialties().size());
		assertEquals(1, vet.getNrOfSpecialties());
	}

	@Test
	void vetsList() {
		Vets vets = new Vets();
		assertTrue(vets.getVetList().isEmpty());
		Vet v1 = new Vet();
		vets.getVetList().add(v1);
		assertEquals(1, vets.getVetList().size());
	}

	@Test
	void petTypeFormatter_ParsePrint() {
		PetTypeRepository repo = new PetTypeRepository() {
			@Test
			void petTypeFormatter_ParsePrint() throws Exception {
				PetTypeRepository repo = mock(PetTypeRepository.class);
				PetType cat = new PetType();
				cat.setId(42);
				cat.setName("Cat");
				when(repo.findById(42)).thenReturn(Optional.of(cat));
				PetTypeFormatter fmt = new PetTypeFormatter(repo);
				String printed = fmt.print(new PetType() {{ setName("Bird"); }}, Locale.ENGLISH);
				assertEquals("Bird", printed);
				PetType parsed = fmt.parse("42", Locale.ENGLISH);
				assertNotNull(parsed);
				assertEquals(42, parsed.getId());
				assertEquals("Cat", parsed.getName());
			}
	}

}
@@
```

```



#### Error stacktrace:

```
com.thoughtworks.qdox.parser.impl.Parser.yyerror(Parser.java:2025)
	com.thoughtworks.qdox.parser.impl.Parser.yyparse(Parser.java:2147)
	com.thoughtworks.qdox.parser.impl.Parser.parse(Parser.java:2006)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:232)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:190)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:94)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:89)
	com.thoughtworks.qdox.library.SortedClassLibraryBuilder.addSource(SortedClassLibraryBuilder.java:162)
	com.thoughtworks.qdox.JavaProjectBuilder.addSource(JavaProjectBuilder.java:174)
	scala.meta.internal.mtags.JavaMtags.indexRoot(JavaMtags.scala:49)
	scala.meta.internal.metals.SemanticdbDefinition$.foreachWithReturnMtags(SemanticdbDefinition.scala:99)
	scala.meta.internal.metals.Indexer.indexSourceFile(Indexer.scala:560)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3(Indexer.scala:691)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3$adapted(Indexer.scala:688)
	scala.collection.IterableOnceOps.foreach(IterableOnce.scala:630)
	scala.collection.IterableOnceOps.foreach$(IterableOnce.scala:628)
	scala.collection.AbstractIterator.foreach(Iterator.scala:1313)
	scala.meta.internal.metals.Indexer.reindexWorkspaceSources(Indexer.scala:688)
	scala.meta.internal.metals.MetalsLspService.$anonfun$onChange$2(MetalsLspService.scala:940)
	scala.runtime.java8.JFunction0$mcV$sp.apply(JFunction0$mcV$sp.scala:18)
	scala.concurrent.Future$.$anonfun$apply$1(Future.scala:691)
	scala.concurrent.impl.Promise$Transformation.run(Promise.scala:500)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1090)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:614)
	java.base/java.lang.Thread.run(Thread.java:1474)
```
#### Short summary: 

QDox parse error in file://<WORKSPACE>/projectAnalyzed/src/test/java/org/springframework/samples/petclinic/model/ModelTests.java