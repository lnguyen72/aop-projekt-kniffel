# Kniffel Spiel - Java Projekt

Dieses Projekt implementiert ein Kniffel-Spiel basierend auf einem Klassendiagramm.

## Projektstruktur

### Klassen

- **Spiel**: Hauptklasse, verwaltet das Spiel, Spieler und Runden
- **Spieler**: Repräsentiert einen Spieler mit Name, Spielzettel und Würfelbecher
- **Spielzettel**: Verwaltet die Punkte für verschiedene Kategorien
- **Kategorie**: Enum mit allen möglichen Kategorien (Einser, Zweier, etc.)
- **Wuerfel**: Einzelner Würfel mit Zufallswerten
- **Wuerfelbecher**: Verwaltet 5 Würfel und deren Würfe
- **KniffelSpiel**: Hauptklasse mit main-Methode

### Beziehungen

- Ein Spiel hat mehrere Spieler (1 zu n)
- Jeder Spieler hat einen Spielzettel und einen Würfelbecher (1 zu 1)
- Ein Spielzettel hat mehrere Kategorien (1 zu n)
- Ein Würfelbecher hat 5 Würfel (1 zu 5)

## Kompilierung und Ausführung

```bash
# Kompilieren
javac *.java

# Ausführen
java KniffelSpiel
```

Hinweis: Build-Outputs und IDE-Metadaten werden über `.gitignore` ausgeschlossen (z. B. `*.class`, `target/`, `build/`, `.idea/`, `.vscode/`).

## Status

Das Projekt ist aktuell nur als Grundgerüst implementiert. Die Methoden enthalten TODO-Kommentare und müssen noch implementiert werden.

## Nächste Schritte

1. Implementierung der Spiel-Logik
2. Benutzeroberfläche (Console oder GUI)
3. Regeln für die verschiedenen Kategorien
4. Punkteberechnung
5. Spielablauf und Rundenmanagement
