# Raportit tehtävistä

Kirjaa tähän tiedostoon **jokaiseen** tehtävään liittyvät omat raporttisi ja analyysisi. Muista että raportti on myös kurssilla **arvosteltava tehtävä**.

Voit sisällyttää raporttiin tekstimuotoisia taulukoita (tasaukset välilyönnein):

```
n     Fill     Search   Total
500   7        700      707
1000  9        288      297
```

Ja näihin liittyviä kuvatiedostoja:

![Esimerkkikuva](report-sample-image.png)

Nämä näkyvät sitten VS Coden Preview -näkymässä (tai oman repositorysi webbisivulla) oikein muotoiltuna. Käytä tässä dokumentissa olevia muotoiluja esimerkkinä kun kirjoitat raporttiasi. 

Huomaa että jos laitat kuvatiedostot vaikka omaan alihakemistoonsa, Markdown -muotoilussa on oltava suhteellinen polku tiedostoon, esimerkiksi `images/report-sample-image.png`. **Älä** käytä absoluuttisia polkuja `C:\Users\tippaleipa\kurssit\TIRA\kuva.png`, koska nämä eivät tietenkään toimi opettajan koneella. Ei kannata laittaa linkkiä etärepoosikaan, vaan nimenomaan paikalliseen tiedostoon.

Voit myös sisällyttää *lyhyitä* koodinpätkiä vaikkapa Java -formaatilla:

```Java
	@Override
	public int hashCode() {
		// Oma nerokas hajautufunktioni!
	}
```
Tarvittaessa käytä myös paremmin muotoiltuja taulukoita:

| n	| Fill	| Search	| Total |
|-----|--------|--------|-------|
| 500	 | 7	| 700	| 707 |
| 1000 |	9	| 288	| 297 | 

Alaluvut jokaisen tehtävän raportille löydät alta.


## 01-TASK
Tässä tehtävässä oli hankalinta itse ohjelmaan tutustuminen ja sen logiikan ymmärtäminen. Itse algoritmit olivat "helppoja", mutta tosiaan yhteyksien ymmärtäminen vei aikaa. 

Lajittelualgoritmin aikakompleksisuusluokka on **O(n2)**, sillä siinä on silmukan sisällä silmukka.
Reverse -algoritmin aikakompleksisuusluokka on **O(n)**, sillä siinä ei ole silmukoita toistensa sisällä.

Eli tämän perusteella kannattaisi mielummin kääntää (reverse) taulukon järjestys, jos haluaa vaihtaa sen laskevasta nousevaan järjestykseen.

## 02-TASK

Tässä tehtävässä ohjelman toimintoja saatiin vietyä jo huomattavasti eteenpäin ja oli mukava nähdä käytännössä, kuinka totetuttamani algoritmit toimivat sovellusta käytettäessä.

**SimpleContainer.add** suorituskyky on tehokas pienillä datamäärillä, mutta se kärsii suurilla datamäärillä johtuen taulukon jatkuvasta kopioinnista, kun tilaa ei ole riittävästi taulukossa jäljellä. Excelillä tuottamani käyrä taulukon täyttöajasta kasvaa pääosin lineaarisesti lisättävien elementtien määrän mukana, mutta kasvu jyrkkenee suurilla arvoilla. Tämä viittaa aikakompleksisuusluokkaan **O(n)**.

![TAULUKON TÄYTTÖ](images/TASK_02_KÄYRÄ_TÄYTTÖAIKA.png)

Tässä tehtävässä toteutettuja hakualgoritmeja, kuten get() ja indexOf(), kutsutaan lineaarisiksi, koska niiden suorituskyky ja toimintaperiaate riippuvat suoraan aineiston koosta. 

Toteuttamissani lineaarisissa hakualgoritmeissa käytetään yksinkertaista lineaarista iteraatiota (for-silmukka), joka käy läpi taulukon elementit indekseistä 0–(count - 1). Näiden aikakompleksisuusluokka on **O(n)**. Alla oleva hakuaikaa kuvaava käyrä kertoo, että hakuaika kasvaa osin lineaarisesti taulukon koon kasvun mukana, mutta vaihteulua on paljon, sillä hyvällä tuurilla haettava elementti saattaa olla joskus taulukon alkupäässä, joten hakuaika voi olla lyhyt, vaikka taulukon koko olisi kuinka suuri tahansa.

![HAKUAIKA](images/TASK_02_KÄYRÄ_HAKUAIKA.png)

**TiRA CODERS APP** lajittelu vaihtelee lajitteluperusteen mukaan. Nopeinta lajittelu on koodarinimen perusteella ja hitainta kokonimen perusteella.

**Ote Log view:stä**  
PhoneBookArray: Reading JSON with  10000 items took 328 ms  
PhoneBookArray: JSON to Coders took 34 ms  
PhoneBookArray: Sorting took 3353 ms **KOKONIMI**  
PhoneBookArray: Added to container & Sorted took 4584 ms  
PhoneBookArray: Reversing took 0 ms  
PhoneBookArray: Sorting took 797 ms **KOODARINIMI**  
PhoneBookArray: Reversing took 0 ms  
PhoneBookArray: Sorting took 3608 ms

Tämä johtuu siitä, että koodarinimet ovat lyhyempiä kuin kokonimet, jonka vuoksi isoilla datamäärillä lajitteluun menee huomattavasti pidempi aika.

TASK_01:ssä vastattiin jo tähän viimeiseen kysymykseen, siitä miksi kannattaa käyttää taulukon kääntämisessä reverse algoritmia lajittelun sijaan --> Reverse -algoritmin aikakompleksisuusluokka on **O(n)**, sillä siinä ei ole silmukoita toistensa sisällä. **Yllä** nähtiin tästä esimerkki, sillä taulukon kääntäminen vei 10 000 koodarin aineistossa 0 ms (käytännössä siis joitain us).




## 03-TASK

Tässä tehtävässä eksyin kohtuullisen syvälle kaninkoloon... Positiivista on, että nyt ohjelman toiminnan ymmärrys on jälleen syvempää. 

### **Lyhyesti:** 
Itse algoritmien sunnittelu ja koodin kirjoittaminen sujui todella ripeästi, mutta kun pääsin **Askel 3** -kohtaan niin aloin sekoilla **Exact (last first)** rastin kohdalla, sillä mikään hakusana ei löytänyt oikeaa koodaria. Yritin ensin löytää edes yhden nimen, jolla haku toimii, mutta pian huomasin, että **Fast search** -tulostuksena oli aina 0 ms eikä ohjelma tosiaan löytänytkään vastaavuuksia hakusanoille. Lähdin sitten etsimään bugia ja purin **PhoneBookArrayn** indexOf metodin toimintaa pienen pieniin osiin - lisäsin jopa tulostuksia terminaaliin (jonka kanssa pitää olla varovainen, että ei jää koodin sekaan niitä turhia tulostuksia **tarkistan vielä pariin otteeseen...**)
Kaikki tuntui toimivan hyvin ja oikein, mutta edelleenkään ei vastaavuuksia löytynyt koodareista millään hakusanalla. Pienen kahvitauon jälkeen palasin tuoreilla silmillä ja aivoilla katsomaan koodia ja sittenhän se "bugi" löytyi ---> Piti etsiä sukunimi etunimi -yhdistelmällä ei etunimi sukunimi...   
  
**Muistiin itselleni -> lue aina ohjeet huolella, ennen kuin etsit koodista vikaa...**

### Tässä alla itse testausvaiheen havaintoja ja analyysiä, jossa testiaineistona oli **50 000** koodarin tiedot:

**PERÄPÄÄ**  
PhoneBookArray: Search took 78 ms **ÖVERSTI nimellä**  
PhoneBookArray: Search took 47 ms **ÖVERMARK nimellä**  
PhoneBookArray: Fast search took 0 ms **Övermark Colum Kieran nimellä**

**ALKUPÄÄ**  
PhoneBookArray: Search took 0 ms **AALI nimellä**  
PhoneBookArray: Fast search took 0 ms **Aali Kajally Ardeshir nimellä**

Tästä voisi suoraan sanoa, että Fast search on aina nopeaa, en saanut kertaakaan tulokseksi muuta kuin **0 ms**. Tuo "perushaku" toimii nopeasti alkupään nimille, mutta loppupäässä se hidastuu huomattavasti verrattuna Fast searchiin, koska se etenee lineaarisesti ja peräpään nimet ovat kaukana listan loppupäässä. 

### SEURAAVAKSI binääristen hakualgoritmien analyysi:

![TAULUKON TÄYTTÖ](images/TASK_03_KÄYRÄ_TÄYTTÖAIKA.png)

Tässäpä ei mitään muutosta TASK_02 suorittettuihin testeihin, koska tässä tehtävässä ei tehty uusia taulukontäyttöalgoritmeja.

![TAULUKON TÄYTTÖ](images/TASK_03_KÄYRÄ_LAJITTELUAIKA.png)

Tätä ei suoritettu TASK_02 testeissä, mutta lajitteluaika kasvaa lineaarisesti eli aikakompleksisuusluokka on **O(n)**.

![TAULUKON TÄYTTÖ](images/TASK_03_KÄYRÄ_HAKUAIKA.png)

Tässä tuli iso muutos TASK_02 suorittettuihin testeihin verrattuna, koska nyt käytettiin binääristä hakua, jonka aikakompleksisuusluokka on selvästi parempi **O(log n)**. Binäärinen haku tarkoittaa, että joka kerta kun vertailet etsittävää arvoa keskimmäiseen alkioon, puolet hakuvälistä voidaan poistaa käytöstä, joten isoillakaan datamäärillä vertailuja ei tule montaa. 

**Toteutin tässä samalla kertaa arvosanaan 2 oikeuttavan kohdan iteratiivisesta binäärihausta ja sain kaikki testit läpi myös sillä.**

## 04-TASK

Tässä tehtävässä siirryttiin tietorankenteisiin ja ensimmäisenä tehtävänä oli luoda oma pinotietorakenne **StackImplementation** -luokkaan, joka toteuttaa **StackIntefrace** -rajapinnan.

### Seuraavassa hieman analyysia pinotietorakenteen aikakompleksisuusvaatimuksista ja niiden toteutumisesta omassa toteutuksessani.

**Ohjeena tehtävään oli:**
Pinon sisäisenä tietorakenteena käytetään taulukkoa. Toteutuksen on täytettävä seuraavat aikakompleksisuusluokkavaatimukset:

**capacity(): O(1)** ---> Oma toteutus palauttaa vain **itemArray.length** joten, O(1) **toteutuu**  
**push(): O(1) paitsi kun joudutaan reallokoimaan: O(n)** -----> Lisäys on aina O(1) ja reallokointi O(n), joten **toteutuu**  
**pop(): O(1)** ---> Tässä ei silmukkaa, joten O(1) **toteutuu**  
**peek(): O(1)** ---> Tässäkään ei silmukkaa, joten O(1) **toteutuu**   
**size(): O(1)** ---> Oma toteutus palauttaa vain **count** -laskurin joten, O(1) **toteutuu**   
**isEmpty(): O(1)** ---> Oma toteutus palauttaa boolean -arvon **count/size == 0** joten, O(1) **toteutuu**   
**clear(): O(1)** ---> Tässä luodaan vain uusi vakiokokoinen taulukko aiemman taulukon tilalle, joten O(1) **toteutuu**   
**toString(): O(n)** ---> Tässä käydään taulukko läpi kokonaan silmukassa, joten O(n) **toteutuu**  

Tein ensin arvosanaan 1 oikeuttavat osat tehtävästä ja kun testit menivät läpi toteutin arvosanoihin 2 ja 3 oikeuttavat osat. Käytännössä lisäsin aiempaan koodiin yhden uuden boolean muuttujan **insideQuotationMarks**, joka kertoo siitä ollaanko menossa lainausmerkkien sisällä (**true**) vai ei (**false**). Kun kaikki merkit on käsitelty lisäsin vielä tarkistuksen siitä, onko **insideQuotationMarks** vielä true, jolloin ohjelma heittää virheilmoituksen **QUOTATION_ERROR**, sillä sulkevaa lainausmerkkiä ei merkkijonossa tällöin ollut.



## 05-TASK

Tässä tehtävässä toteutettiin jonotietorakenne kahdella eri tavalla, ensin taulukon avulla ja toiseksi sitten linkitetyn listan avulla. Ei ilmennyt suurempia ongelmia tehtävän kanssa paitsi taulukon läpikäymisessä tulostusta varten. Pitkään piti googlen avulla etsiä sopivaa toteutusta, joka tulosti taulukon sisällön oikein, jos esim. tail oli taulukossa pienemmässä indeksissä kuin head. Käytin sitten lopulta jakojäännösoperattoria (%) apuna, jotta sain tulostuksen toimivaan halutulla tavalla. 

### SEURAAVASSA VAATIMUKSET TEHTÄVÄLLE

Jonon toteutuksen on täytettävä seuraavat aikakompleksisuusvaatimukset:

**capacity(): O(1)** ---> Oma toteutus palauttaa vain **capacity/taulukon koon** joten, O(1) **toteutuu**  
**enqueue(): O(1) paitsi kun/jos joudutaan reallokoimaan taulukkoratkaisussa: O(n)** -----> LinkedList on aina O(1) ja taulukossa reallokoinnissa O(n), joten **toteutuu**  
**dequeue(): O(1)** ---> Molemmissa toteutuksissa aina O(1), joten **toteutuu**  
**element(): O(1)** ---> Palauttaa molemmissa head elementin eli o(1), joten **toteutuu**  
**size(): O(1)**  ---> Molemmissa toteutuksissa aina O(1) sillä palauttaa taulukon elementtien määrän, joten **toteutuu**  
**isEmpty(): O(1)** ---> Oma toteutus palauttaa boolean -arvon **count == 0** joten, O(1) **toteutuu**  
**clear(): O(1)** ---> Tässä tyhjennetään nykyinen taulukko/linkitetty lista, joten O(1) **toteutuu**  
**toString(): O(n)** ---> Tässä käydään taulukko läpi kokonaan yhdessä silmukassa, joten O(n) **toteutuu**

### Taulukkopohjaisen ratkaisun erot linkitettyyn listaan

Linkitetty lista on parempi ratkaisu tilanteissa, joissa tietorakenteen kokoa ei tiedetä etukäteen, sillä jos taulukon kapasiteetti ylittyy, taulukko täytyy kopioida suurempaan, mikä voi olla kallista sekä ajallisesti että muistinkäytön kannalta. Linkitetty lista ei kuitenkaan ole muistinkäytön näkökulmasta kovin tehokas, sillä jokainen solmu pitää datan lisäksi muistissa viittaukset sekä edelliseen, että seuraavaan solmuun. Eli jos tietorankenteen koko tiedetään etukäteen, niin taulukkoratkaisu olisi silloin parempi ja tehokkaamåpi, mutta koon vaihdellessa linkitetty lista on parempi ratkaisu. Myös lisäykset alkuun, loppuun ja keskelle onnistuvat aina O(1) ajassa linkitetyissä listoissa, eli jos lisäyksiä tulee paljon, silloin linkitetty lista on parempi vaihtoehto taulukon sijaan. 

## 06-TASK

Tässä tehtävässä toteutettiin nopeita lajittelualgoritmeja (quicksort, mergesort ja heapsort) ja toteutin niistä kaikki onnistuneesti (läpäisivät testit). Arvosanaan 4 tarvitsi toteuttaa kaikki algoritmit siten, että ne lajittelevat myös annetun alueen taulukosta (range), jonka sain myös tehtyä ja testit läpäistyä. Käytin algoritmien pohjana **GeeksforGeeks** sivuston esimerkkejä, joita sitten muokkailin tähän ohjelmaan sopiviksi. 

### Alla analyysiä tehtävässä toteutetuista algoritmeista

### insertionSort -testit

Lajittelunopeus (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/insertionSort.png)

Lajittelunopeus/elementti (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/insertionSort2.png)

InsertionSort -metodi on melko tehoton, sillä sen aikakomleksisuusluokka on O(n2). Tämä lajittelu toimii hyväksyttävällä nopeudella, kun taulukon koko on pieni(hyväksyttävyyden raja on varmaankin jossain n < 1500).

### quickSort -testit

Lajittelunopeus (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/quickSort.png)

Lajittelunopeus/elementti (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/quickSort2.png)
QuickSort -metodi toimii nopeimmin (verrattuna näihin muihin lajittelualgoritmeihin) taulukon koon ollessa > 50 000. Algoritmi lajittelee taulukon lähes vakionopeudella (31-37ms) taulukon koon ollessa alle 10 000.

### mergeSort -testit

Lajittelunopeus (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/mergeSort.png)

Lajittelunopeus/elementti (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/mergeSort2.png)
MergeSort -metodi toimii nopeimmin (kaikista) taulukon koon ollessa alle 5 000. Tämä johtuu siitä, että quickSort jakaa taulukon kahteen osaan, mutta ne voivat olla epäsymmetrisiä, jonka vuoksi toisen puolen lajitteluun menee enemmän aikaa; kun taas mergeSort jakaa taulukon kahteen symmetriseen osaan, jolloin pienillä datamäärillä lajittelu on vakaampaa ja nopeampaa.  Taulukon koon kasvaessa tämä algoritmi kuitenkin jää hieman quickSortin tehokkuudesta.

### heapSort -testit

Lajittelunopeus (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/heapSort.png)

Lajittelunopeus/elementti (ms) taulukon kokoon suhteutettuna
![TAULUKON LAJITTELU](images/heapSort2.png)
HeapSort -metodi toimii tasaisen nopeasti taulukon koon ollessa alle 10 000. Lajitteluaika on muita nopeita lajittelualgoritmeja (quicksort, mergesort) hitaampaa.

## 07-TASK

Tätä tehtävää tein pitkään, sillä halusin implementoida kaikki vaatimukset 1, 4, 5 arvosanaa varten ja lisäksi kokeilin luoda ylimääräistä visitor oliota, jotta esim. BSTAnalyzer toimisi sovelluksessa (onnistuin, mutta hieman "huijaamalla" --> tästä myöhemmin lisää). Tehtävän aiheena oli siis **BST** eli **BinarySearchTree**, josta piti tehdä oma toteutus luokkaan **BinarySearchTreeContainer**, jota TiRACoders sovellus hyödyntää sitten koodarien tehokkaammassa lajittelussa ja hakemisessa. Kaikkien arvosanojen testit menivät lopulta läpi. 

### Analyysiä **BinarySearchTreeContainer** ja **SimpleContainer** luokkien tehokkuuksien eroista

### Alla käyriä ja lyhyt selitys eroista aina ensin **SimpleContainer** ja sitten **BinarySearchTreeContainer** ajat ovat ms ja x-akseli on elementtien määrä


![TASK_07](images/1SimpleContainerAddTimes.png)
![TASK_07](images/1BSTAddTimes.png)

Näissä käsittelynopeuden ero on eri luokkien välillä valtava. Jouduin keskeyttämään **SimpleContainer** testin, sillä koneeni ei suostunut käsittelemään miljoonaa koodaria Global_Coders tiedostosta. Sovellusta voi vielä jotenkuten käyttää 50 000 koodarin aineistolla, mutta sen jälkeen lataaminen kestää jo niin kauan, että käyttö ei ole järkevää. **BinarySearchTreeContainer** taas toisaalta jaksaa ladata jopa miljoona koodaria n. 3,6 sekunnissa, joka on vielä tämän kaltaisessa sovelluksessa hyväksyttävää.

![TASK_07](images/2SimpleContainerAddTimesItem.png)
![TASK_07](images/2BSTAddTimeItem.png)

Tässä nähdään, että lisäysaika/elementti kasvaa **SimpleContainer**issa sitä suuremmaksi mitä suuremmaksi tiedoston koko kasvaa, jonak vuoksi esim. suuremalla miljoonan koodarin aineistolla ohjelma ei pysty siihen missään järkevässä ajassa. **BinarySearchTreeContainer**issa lisäysaika/elementti kasvaa hieman mitä suuremmaksi aineisto kasvaa, mutta ei mitenkään dramaattisesti.

![TASK_07](images/3SimpleContainerToArray.png)
![TASK_07](images/3BSTToSortedArray.png)

Järjestettyyn taulukkoon lajittelu on selvästi nopeampaa **BinarySearchTreeContainer**issa, kuten pitääkin.

![TASK_07](images/4SimpleContainerSearchTime.png)
![TASK_07](images/4BSTSearchTime.png)

Hakuaika toteutuksilla on käytännössä sama. Tähän en käyttänyt juuri ylimääräistä aikaa, enkä lähtenyt tutkimaan olisiko tätä algoritmia voinut toteutaa tehokkaammaksi **BinarySearchTreeContainer**issa.

![TASK_07](images/5SimpleContainerSearchTimeItem.png)
![TASK_07](images/5BSTSearchTimeItem.png)

Kuten yllä jo huomattiin hakuaika toteutuksilla on käytännössä sama, siispä myös hakuaika/elementti.

![TASK_07](images/6SimpleContainerGetIndex.png)
![TASK_07](images/6BSTGetIndex.png)

Tässä oli mielenkiintoista, mutta ei yllätyksellistä, että taulukkopohjaisessa **SimpleContainer**issa indexin haku oli nopeampaa kuin **BinarySearchTreeContainer**issa. Tämä johtuu siitä, että **BinarySearchTreeContainer**issa getIndex joutuu tekemään monta vaihetta etsiäkseen elementin indexin, vaikka toteutinkin sen D -tavan tästä algoritmista. **SimpleContainer**issa taas palautetaan vain taulukon arvo kohdassa index eli array[index] eli mitään hakua tai muita vaiheita ei ole.

![TASK_07](images/7SimpleContainerGetIndexItem.png)
![TASK_07](images/7BSTGetIndexItem.png)


### Lopuksi analyysia luodun puun syvyydestä TiRACoders -sovelluksessa

Toteutin tosiaan BSTAnalyzerVisitor luokan, jonka kutsun kävin lisäämässä BST tehdasluokkaan, jotta käyttöliittymä saa sillä luotua analyysiä BSTContainerin luomasta puusta. En saanut milään syvyyslaskuria toimimaan, niin kävin sen lisäämässä sitten TreeNode luokkaan muuttujaksi, jota sitten päiviteltiin aina lisätessä (ja poistaessa **pitäisi**, mitä en itse asiassa muistanut tehdä, mutta eipä sovelluksessa sitä metodia kutsutakaan missään) puuhun. Sielläpä se nyt sitten on toteutettuna ja antoi esim seuraavan laisia tulostuksia:

**5000** koodarin town-coders.json aineistolla  
**Tree analytics:**  
-Tree has 5003 elements  
-and 1671 leaf nodes  
-min depth is 4  
-max depth is 25  
-average depth is 14,42  
-Ideal depth for balanced BST would be 12

**10 000** large-city-coders.json aineistolla  
**Tree analytics:**  
-Tree has 10003 elements  
-and 3370 leaf nodes  
-min depth is 5  
-max depth is 28  
-average depth is 15,30  
-Ideal depth for balanced BST would be 13

Tästä nähdään, että puun korkeus **BinarySearchTreeContainer**issa ei ole ideaali, mutta ei keskimäärin kovinkaan huono kuitenkaan. Pitäisi lisätä algoritmi puun tasapainottamiseksi. **Voisin** myöhemmin tämänkin yrittää toteuttaa, jos aikaa jää, mutta teen kuitenkin kaksi viimeistä tehtävää ensin alta pois, ennenkuin alan sitä työstämään.

## 08-TASK

Tehtävän aiheena oli **hashtable**, josta piti tehdä oma toteutus luokkaan **HashTableContainer**, jota voidaan sitten käyttää TIRA Coder -sovelluksen valikosta "Count Code Words (hashtable)". Toiminnon avulla voidaan laskea lähdekooditiedostoista eniten käytettyjä sanoja ja tulostaa 100 käytetyintä sanaa. Tein tässä tehtävässä kaikki vaaditut tehtävät aina arvosanaan 5 saakka, jossa piti toetuttaa uusi tietojoukko -luokka **SetImplementation**. Tässä tosin on vielä ratkaisematta viimeisen testin läpäisemättömyys.. (opettajalta vastatusta odotellessa kirjottelen tätä raporttia). 

### Aluksi hieman hajautusfunktiosta hash()

```Java
	int hash(K key, int i, int capacity) { // HASH to calculate index in the hashArray
        // Compute base hash value (f(k))
        int baseHash = key.hashCode();
        int c1 = 41; // Prime number
        int c2 = 5; // Prime number

        // Apply quadratic probing formula
        int hashValue = baseHash + c1 * i + c2 * i * i;

        // To ensure positive index use 0x7fffffff and modulo operation with capacity
        return (hashValue & 0x7fffffff) % capacity;
    }
```
Haeskelin kaikkein toimivinta hajautusfunktiota eri sivustoilta ja päädyin sitten lopulta tällaiseen kurssin luennoillakin mainittuun kahden alkuluvun avulla toteutettuun versioon. Tuo int i:n lisäsin sinne, jotta eri metodit voivat kutsua tätä hash() funktiota sitten uudelleen eri i:n arvolla (yleensä +1), mikäli törmäyksiä tapahtuu. 


### Analyysiä **HashTableContainer** ja **SimpleKeyedContainer** luokkien tehokkuuksien eroista

### Alla käyriä ja lyhyt selitys eroista aina ensin **HashTableContainer** ja sitten **SimpleKeyedContainer** ajat ovat ms ja x-akseli on elementtien määrä taulukossa

![TASK_08](images/1lisäysaikaHT.png)
![TASK_08](images/1lisäysaikaSC.png)

Lisäysaika on hashTable toteutuksessa hieman hitaampi kuin SimpleKeydContainerissa, sillä hash() funktio ja törmäykset lisätessä HashTableen vievät hieman ylimääräistä aikaa. Lisäksi SimpleKeydContainerissa on tehty sinänsä fiksu ratkaisu, sillä add() metodi pitää kirjaa edellisen elementin indexistä joten siinä lisäys on aina todella nopeaa. Tästä tulikin mieleeni käydä virkistämässä muistia, että mitenkäs se add olikaan toteutettu SimpleContainer luokassa. Siellä jouduttiin vertailemaan, että lisätty elementti ei jo ole taulukossa, jonka vuoksi kyseinen toteutus lastElementIndexin avulla ei oikein toimi. **Mietin, että saadaksemme vertailukelpoista dataa, eikö SimpleKeydContainerissa pitäisi myös tarkistaa onko lisättävä elementti sama?** Kun sehän hidastaa huomattavasti kaikkien muiden toteutusten add metodia? Ehkä missasin tässä jotain, mitä en heti hoksaa? 

![TASK_08](images/2lisäysaikaEHT.png)
![TASK_08](images/2lisäysaikaESC.png)

Ja tässä nähdään tämä sama kuin yllä jo mainitsin, että **SimpleKeyedContainerissa** add on naurettavan nopea, mutta tämä on tosiaankin varmaan vertailukelvotonta dataa, koska add() metodissa ei tarkisteta onko samaa elementtiä jo lisätty...

![TASK_08](images/3järjestäHT.png)
![TASK_08](images/3järjestäSC.png)

Tässä ei suurta eroa eri toteutuksien välillä taulukoksi muuntamisessa ja järjestämisessä. 

![TASK_08](images/4etsiHT.png)
![TASK_08](images/4etsiSC.png)

Tässä tulee esille hashtable -toteutuksen parhaat puolet. Etsiminen on huomattavan nopeaa verrattuna **SimpleKeyedConatineriin**, jossa haku aika kasvaa exponentiaalisesti.

![TASK_08](images/5etsiEHT.png)
![TASK_08](images/5etsiESC.png)

Tässä nähdään myös, että hakuaika/elementti **HashTableContainerissa** itseasiassa laskee, mitä suurempi aneiston koko on ja vastaavasti kasvaa **SimpleKeyedContainerissa**.


### HashTableContainer käytännössä eli TiRACoders -appissa

Tätä omaa hastable toteutusta käytetään siis TiRA -coders sovelluksessa laskemaan lähkooditiedostoissa käytettyjä sanoja. Oma toteutukseni toimi suhteellisen nopeasti, enkä saanut isoa viivettä aikaan vaikka testasin sitä koko TiRA aineistolla (joka siis sisältää isot .json tiedostot).

### Vastaus tuli opettajalta ongelmaa TASK_08 Grade 5 tietojoukkorakennetta koskien
Tässä pitää alkaa nyt muuttamaan molempien **HashTableContainer**in ja **SetImplementation** luokkien toteutusta, sillä oma logiikkani remove() metodissa tuottaa ongelmia poistaessa useita elementtejä.

**Muutan toteutukset** siten, että mitään ei oikeasti poisteta, vaan ne merkitään poistetuksi.

Ja nyt n. 3 tuntia myöhemmin kaikki testit menivät läpi molemmissa sekä **HashTableContainerissa**, että **SetImplementationissa**. Hieman säätöä oli, kun piti se oma sisäinen Element<T> luokka luoda ja sitten käydä muuttelemassa joka paikkaan oikeanlainen kutsu esim. element.value ja element.isRemoved(). 



## 09-TASK

Ja tässä sitten viimeisen tehtävän raportti. Tehtävänä oli luoda verkkotietorakenne valmiina annettuun Graph -luokkaan ja toteuttaa/täydentää siellä olevat metodit. Poikkeuksena aiempiin tehtäviin oli se, että tällä kertaa sai käyttää javan valmiita tietosäiliöluokkia, joita ei aimmein saanut käyttää. 

Apuluokkia tähän Graph luokkaan annettiin valmiina Visit<T>, Edge<T> ja Vertex<T>. 

### Alla Taulukossa Graph aikatehokkuusmittauksia HashMapia ja Hashtablea käyttäen

Ensin **HashMap**

```
Vertice count Edge count Fill time(ms) Fill time/V+E(ms) BFS time(ms) DFS time(ms) Dijkstra time(ms)	
10	          40	     0	           0.0000	         0	          0	           16	
100	          532	     14	           0.0222	         0	          11	       5	
1000	      5613	     201	       0.0304	         16	          15	       84	
5000	      27602	     5497	       0.1686	         398	      507	       310	
10000	      56551	     42992	       0.6460	         2262	      1589	       1134	
```
Sitten **Hashtable**
```
Vertice count Edge count Fill time(ms) Fill time/V+E(ms) BFS time(ms) DFS time(ms) Dijkstra time(ms)	
10	          40	      0	           0.0000	         0	          0	           0	
100	          532	      13	       0.0206	         3	          0	           15	
1000	      5613	      398	       0.0602	         16	          31	       92	
5000	      27602	      6706	       0.2057	         401	      495	       355	
10000	      56551	      54158	       0.8138	         3566	      3177	       1895	
```
Tässä nähdään, että hashtale on hieman hitaampi tietosäiliö tämän Graph toteutuksen kanssa.
Lisäksi tuossa **Fill time** kohdassa oli aiemmin vielä hitaampia lukuja mutta, kun toteutin nopeamman tavan getVertexFor(T element) metodista, niin  aika yli puoleentui aiemmasta.

Kuten yllä mainitsin toteutin lisätoiminnon omaan Graph luokkaani, jossa lisäsin uuden jäsenmuuttujan (hajautustaulun), jonne sitten tallensin nopeampaa hakua varten avaimeksi elementin hashcoden ja arvoksi sen lisätyn elementin. Tässäkin kokeilin HashMappia ja Hashtablea, mutta tähän tarkoitukseen Hashtable oli nopeampi vaihtoehto.

Yllä olevissa taulukoissa näkyy myös toteuttamani BFS ja DFS haut, joiden nopeuksissa, ainakaan noiden mittausten perusteella, ei suurta eroa ole. 

Myös arvosanaan viisi toteuttamani Dijkstran lyhimmän polun algoritmin aikatehokkuus on kohtuulllinen käytettävyyttä ajatellen. Ainakin 5 000 koodarin aineistolla TiRA coders -sovellus toimi tehokkaasti ilman näkyvää lagittamista.


### Mikä oli hankalinta?
Kyllä se viimeinen Dijkstran algoritmin toteuttaminen oli hankalin osuus tässä tehtävässä. Seurasin suurilta osin luentomateriaalina ollutta C++ toteutusta aiheesta ja sitten muuttelin koodia Javaan sopivaksi, esim. C++ vectorista tuli Javan ArrayList ja myös PriorityQueuen kanssa oli hieman eri metodien kutsuja.


## Raportin loppu


## Kiitos kurssista ja hyvää alkanutta vuotta 2025!

## -Juhana



