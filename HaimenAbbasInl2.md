Github: https://github.com/xzutv/ts_library

##### 1. Vad upplevde du som mest utmanande med att skriva tester med Selenium?

Det mest utmanande var att hitta rätt element-selektorer.
Om man har en sida med dåliga definieringar av selektorer blir det
ganska grötigt att hitta omvägar.
Man måste även tänka på att elementen måste hinnas renderas när tester körs.
Jag försökte initialt använda By.linkText("Find a book") men Vue-applikationen
behövde tid att ladda och rendera DOM:en.

Lösningen blev att använda explicit-waits med WebDriverWait för att vänta
på att element ska bli klickbara.
Använda komplicerade CSS-selektorer istället för linkText.

Det blev också väldigt rörigt innan refaktoriseringen med POS
även om det också är ganska straight-forward stegvis så blev det
ganska överväldigande när man försökte förstå din tidigare
exempel-kod.

##### 2. Vad tror du är största utmaningen med att få till bra acceptanstester med Cucumber?

Största utmaningen är nog att hitta rätt nivå i Gherkin-scenariorna.
Det kan snabbt bli för tekniskt om man inte tänker till.
Det kanske inte är ett problem för oss programmerare/testare men
för någon från b-sidan är det totalt ointressant och överväldigande.

```gherkin
When the user clicks on element with CSS selector "a.btn.btn-primary"
And the user fills in input field with id "title" with "Pippi"
```

Underhållsaspekten är även viktig här, det blir också känsligt mot förändringar
som kan göras i ex UI, då lär vi också ändra i stegdefinitioner.

Att hålla testdata i gherkin synkroniserad med faktiskt testdata i databasen
kan också vara svårt.

```gherkin
When the user searches for title "Pippi"
```

Kan vara ett bra test generellt, men om en bok med titeln Pippi
tas bort från databasen så slutar det fungera.


##### 3. Berätta om och motivera dina val av tester för uppgift två i workshopen om Selenium och Cucumber i biblioteksappen.

Jag valde att implementera två scenarier som testar olika aspekter av
sökfunktionaliteten för enkelhetens skull:

**Scenario 1: Sök efter en bok efter titel**

```gherkin
Given the user is on the search page
When the user searches for title "Pippi"
Then they should see "Här kommer Pippi Långstrump" in the results
```

**Motivering:**
Testar titel-sökning vilket är den vanligaste sökmetoden för användare.
Använder mig utav existerande testdata från Flyway-migreringen.
Det förväntade resultatet är tydligt och vi vet att det existerar.

**Scenario 2: Sök efter böcker tillhörande en författare.**

```gherkin
Given the user is on the search page
When the user searches for author "Dean Koontz"
Then they should see at least 2 books in the results
And they should see "The eyes of darkness" in the results
And they should see "Prodigal son" in the results
```

**Motivering:**
Testar en annan vanlig sökmetod nämligen författarsökningar
och som kompletterar den tidigare sökmetoden.
Verifierar att vi kan hantera flera träffar genom validering av
antal böcker samt validering av de specifika böckerna
i listan.

Båda scenarion använder sig utav **Given the user is on the search page**
som låter oss återanvända tidigare definierad kod.
Page object model håller testerna rena och underhållbara
Test-scenarion är tydliga och läsbara för b-sidan.
Vi använder riktig testdata.


4. I uppgift tre för workshopen om Selenium och Cucumber i biblioteksappen ställs frågan om lämplig detaljnivå på testerna. Om du hann med att göra den uppgiften, vilken detaljnivå landade du på och varför? Om du inte har gjort uppgiften, skriv in Gherkin för uppgiften ("Lending out a book") på lämplig nivå här och motivera ditt val.

```gherkin
Scenario: Administrator lends out a book to a user
	Given an administrator "admin" is logged in
	And the book "Här kommer Pippi Långstrum" is available
	When the administrator lends "Här kommer Pippi Långstrum" to user "test"
	Then the book should appear in user "test" loan list
	And there should be one less copy of "Här kommer Pippi Långstrum" available
```

Jag använder mig utav konkreta användarnamn samt specifika boknamn
som är faktisk testdata.
Jag ser till att ha med att faktiskt b-logik som att boken hamnar
i användarens loan-list och att en mindre kopia finns tillgänglig.
Jag tar inte med några UI-detaljer eller steg-för-steg sekvenser.

Jag fokuserar på vad som händer istället för hur det görs.
Jag gör det på ett sätt som specificerar vilken bok och användare
som möjliggör verifiering mot faktiskt testdata.