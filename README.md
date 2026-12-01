# 🎄 Advent of Code 2026 - Day 1: Dusty Shed

Ez a repository az **Advent of Code 2026 - 1. nap** feladatainak saját, Kotlin nyelven készített megoldásait tartalmazza.

A feladat két részből állt, amelyek során egy azonosítókat tartalmazó listát kellett elemezni.

## ⭐ Első rész

Az első részben meg kellett találni a listában **három leggyakrabban előforduló azonosítót**, majd össze kellett szorozni ezek értékét.

## ⭐⭐ Második rész

A második részben a feladat hasonló volt, azonban ezúttal a **három legritkábban előforduló azonosítót** kellett megtalálni és összeszorozni.

---

## 🛠 Megoldás

A projekt Kotlin nyelven készült.

A teljes forráskód a `src/main/kotlin` mappában található.

A megoldás főbb lépései:

- Beolvassa a bemeneti fájlban található azonosítókat.
- `MutableMap` segítségével megszámolja az egyes azonosítók előfordulásait.
- Az előfordulási gyakoriság alapján rendezi az azonosítókat.
- Kiválasztja a három leggyakoribb vagy legritkább azonosítót.
- Összeszorozza a kiválasztott azonosítókat.

A saját Advent of Code input fájlomat **nem** tartalmazza a repository.

---

## 🚀 Futtatás

A program a `main()` függvényből indítható.

A bemeneti fájl elérési útvonala:

```text
src/main/resources/input.txt
```

A fájlt a saját Advent of Code inputoddal kell feltölteni a program futtatása előtt.

---

## 📝 Megjegyzések

A feladat két része külön commitként került a repository-ba:

- `Advent of Code 2026 - Day1/1`
- `Advent of Code 2026 - Day1/2`

Ez lehetővé teszi a megoldás fejlődésének és a két rész közötti változtatásoknak a nyomon követését.

---

## 🎄 Advent of Code

További információk és a feladatok az Advent of Code hivatalos oldalán:

[Advent of Code - Day 1: Dusty Shed](https://adventofcode.com/2026/day/1)
