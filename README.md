# 👩‍💻 Java project - Cestovná kancelária

---

Tento projekt bol vytvorený ako súčasť semestrálnej práce predmetu **"Objektové programovacie jazyky"** na Fakulte elektrotechniky a informačných technológií, Žilinská univerzita v Žiline.

---

## ✒️ Popis projektu
Projekt implementuje **systém cestovnej kancelárie**, ktorý umožňuje pracovať s informáciami o destináciách, zájazdoch, delegátoch a rezervaciách.
Pri spustení aplikácie si použivateľ vyberie svoju rolu:

**- Cestovateľ**
- zobraziť zoznam destinácií a zájazdov
- filtrovať podľa typu alebo ceny
- urobiť rezerváciu a pozrieť svoje rezervácie

**- Pracovník**
- pridať, upraviť alebo vymazať destináciu, zájazd alebo delegáta
- uložiť alebo načítať údaje zo súboru

---

Projekt slúži na praktické overenie a precvičenie princípov objektovo orientovaného programovania:
- **triedy a objekty**
- **dedičnosť**
- **polymorfizmus**
- **práca so súbormi (uloženie/načítanie dát**

---

## 🔧 Použité technológie:
- **JAVA 21.0.4**

---

## 📂 Štruktúra projektu
├── `Main` _- Vstupný bod programu - obsahuje main() metódu pre spustenie aplikácie_<br/>
├── `CestovnaKancelaria` _- Reprezentuje cestovnú kanceláriu, ktorá spravuje zoznam zájazdov, destinácií a rezervácií_<br/>
├── `Destinacia` _- Trieda uchováva informácie o konkrétnej cestovnej destinácii_<br/>
├── `Zajazd` _- Abstraktná trieda. Spoločná nadtrieda pre všetky typy zájazdov: `PoznavaciZajazd`, `DetskyZajazd`,`RelaxacnyZajazd`. Obsahuje základné atribúty a metódy pre prácu so zájazdom_<br/>
├── `DelegatAble` _- Rozhranie, ktoré definuje funkcie poskytované zájazdmi s delegátom_<br/>
├── `Osoba` _- Abstraktná trieda. Základná trieda pre všetky osoby v systéme: `Delegat`,`Cestovatel`_<br/>
├── `Rezervacia` _- Spravuje informacie o používateľských rezerváciách_<br/>

---

## 📫 Kontakt

V prípade záujmu o spoluprácu alebo doplňujúce informácie ma môžete kontaktovať:

- **Meno:** Olesia Batalova
- **E-mail:** [batalovaolesia523@gmail.com](mailto:batalovaolesia523@gmail.com)
- **LinkedIn:** [linkedin.com/in/olesia-batalova](https://www.linkedin.com/in/olesia-batalova)
- **GitHub:** [github.com/lefixi1](https://github.com/lefixi1)

---
