# Java Programming Portfolio

## Data Structures and Algorithms

This repository contains my implementations and exercises from the Data Structures and Algorithms (TIRA) course at the University of Oulu.

The project demonstrates my practical experience with Java programming, data structures, algorithms, problem-solving, and performance analysis.

## Source Code, Launching the App and User Manual

My implementations are located primarily in:

https://github.com/JasonIAtG/java-algorithms-portfolio/tree/main/src/main/java/oy/interact/tira

The repository contains the course assignments and their implementations.

The main application file can be found in the following directory:

https://github.com/JasonIAtG/java-algorithms-portfolio/tree/main/src/main/java/oy/interact/tira

The main application file is **`TIRACodersApp.java`**.

The course assignment report, including descriptions of the implemented tasks, solutions, and performance analysis, can be found here:

https://github.com/JasonIAtG/java-algorithms-portfolio/blob/main/RAPORTTI.markdown

User manual can be found in: https://github.com/JasonIAtG/java-algorithms-portfolio/blob/main/USER-MANUAL.markdown



## Technical Skills

- Java programming
- Object-oriented programming
- Data structures and algorithms
- Generics and interfaces
- Algorithm complexity analysis (Big-O)
- Performance testing and benchmarking
- Git and GitHub

## Implemented Data Structures and Algorithms

### Sorting Algorithms

Implemented and tested several sorting algorithms:

- Insertion Sort
- QuickSort
- MergeSort
- HeapSort
- Sorting of selected array ranges

I compared the performance of different sorting algorithms using test data of varying sizes.

### Searching Algorithms

Implemented different searching methods:

- Linear Search
- Binary Search
- Iterative Binary Search

### Stack and Queue

Implemented fundamental data structures:

- Array-based Stack
- Circular Array Queue
- Linked-List Queue

### Binary Search Tree

Implemented a Binary Search Tree with operations including:

- Adding elements
- Removing elements
- Searching for elements
- Tree traversal
- Converting tree contents into sorted arrays
- Searching by index
- Analysing tree performance

I also compared performance with larger datasets, including tests with up to one million records.

### Hash Table

Worked with hash table implementations and related concepts:

- Collision handling
- Hash table probing
- Word-frequency analysis
- Set implementation
- Deletion markers

### Graph Algorithms

Implemented graph-related algorithms:

- Breadth-First Search (BFS)
- Depth-First Search (DFS)
- Dijkstra's shortest-path algorithm

I also explored different approaches to storing and finding graph vertices, including comparisons between `HashMap` and `Hashtable`.

## Performance Analysis

An important part of the course was evaluating algorithm efficiency.

I tested implementations with different input sizes and compared their performance. This helped me understand how algorithm complexity affects execution time and how the choice of data structure can influence performance.

## What I Learned

Through these assignments, I gained practical experience in:

- Implementing common data structures from scratch
- Understanding and applying fundamental algorithms
- Analysing algorithm time complexity
- Comparing alternative implementations
- Improving performance through more efficient data structures
- Writing and testing Java code
- Solving programming problems independently


## Project Information

- **Course:** Data Structures and Algorithms (TIRA)
- **Institution:** University of Oulu
- **Programming language:** Java
- **Main focus:** Data structures, algorithms, and performance analysis

# Below is the original info on the repo created by Antti Juustila

# TIRA-2024

Tämä repository (koodiarkisto tai tietovarasto), lyhyesti "repo", sisältää tehtävämateriaalin kurssille Tietorakenteet ja algoritmit (lyhyesti TIRA).


**TÄRKEÄ huomautus**: tehtävissä **ei saa käyttää** Javan Collection (tietosäiliö) luokkia eikä niihin liittyviä algoritmeja (esimerkiksi `Collections`, `Arrays`, `System`, `Set`, `ArrayList`, `LinkedList`, `Stack`, `Vector`, `Queue`, mikään `Map` -rajapinnan toteutus (esim. `HashMap`, `Hashtable`), `Arrays.sort`, `Collections.sort`. jne.) ellei *erityisesti* sanota että se on sallittua jossain *tietyssä* tehtävässä. 

On **sallittua** käyttää `String` -luokkaa ja kaikkia primitiivisiä (alkeis-)tietotyyppejä kuten int, long, short, double, float, char, näiden luokkaversiot (`Integer`, `Double`, jne.) ja "tavalliset" taulukot (esim. `String [] arrayOfStrings`). Niissä tehtävissä joissa pitää toteuttaa **hajautusfunktio** (tiivistefunktio, hash), **ei saa käyttää** Javan luokkien valmista `hashCode()` -metodia (esim. `String.hashCode()`), ellei taas erikseen toisin mainita, vaan tiivistefunktiot toteutetaan *itse*. Omia apuluokkia ja -algoritmeja on luonnollisesti hyväkin tehdä, tehtävästä riippuen.


## Työkalut

Kurssilla tarvittavien työkalut ja niiden asennusohjeet on kerrottu [TOOLS.markdown](TOOLS.markdown) ohjeessa. 

**Asenna työkalut** ja jatka sitten ohjeiden lukemista eteenpäin. Katso myös Moodlesta löytyvät demovideot aiheesta.


## Miten pystytän työtilani

Ohjeessa [SETUP.markdown](SETUP.markdown) kerrotaan miten voit forkata ja kloonata kurssin alkuperäisen repon omaa työskentelyäasi varten. Tämän tehtyäsi työskentelet omalla koneellasi *paikallisen* (local) reposi kanssa, ja kun olet saanut tehtävää eteenpäin, työntää työsi omaan etärepositoryysi.

Käytät git:iä kurssilla siihen että:

1. lisäät uusia kooditiedostoja ja muutoksia olemassa olevaan koodiin omalla koneella olevaan paikalliseen git-repositoryysi,
1. työnnät (push) paikallisessa repossa olevaa koodia omaan etärepositooryysi,
1. josta opettajat voivat tarkastella edistymisetäsi, auttaa sinua ongelmien kanssa ja lopuksi hakea koodisi testattavaksi ja arvioitavaksi arvosanan antamista varten.

Seuraa siis ohjeita [SETUP.markdown](SETUP.markdown) -tiedostossa. Tämä pitää tehdä *vain kerran* kurssin alkaessa.


## Tietoja

* Kurssimateriaalia Tietorakenteet ja algoritmit -kurssille | Data structures and algorithms 2021-2024.
* Tietojenkäsittelytieteet, Tieto- ja sähkötekniikan tiedekunta, Oulun yliopisto.
* (c) Antti Juustila 2021-2024.
