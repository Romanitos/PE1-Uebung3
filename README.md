Name: Roman Dorman;
st-nummer: st202779;
Matrikelnummer: 3909218

## Aufgabe 3.3 – Bash Linter

`linter.sh` prüft eine `.java`-Datei und gibt aus:
- Anzahl der Zeilen (fehlt am Dateiende ein Zeilenumbruch, wird die letzte Zeile nicht mitgezählt)
- Anzahl der Methoden
- Anzahl der Vorkommen von `System.out.println`
- Anzahl der Verstöße gegen Formatierungsrichtlinie (2) (Leerzeichen um `=`, `+`, `-`, `*`, `/`)

### Ausführung
chmod +x linter.sh
./linter.sh NumberCalculator.java