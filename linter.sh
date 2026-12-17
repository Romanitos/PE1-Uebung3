#!/bin/bash

zeilen=$(wc -l < "$1")
methoden=$(grep -cE '(public|private|protected)( static)? \w+ \w+\(' "$1")
println=$(grep -oF "System.out.println" "$1" | wc -l)
verstoesse=$(sed 's://.*::' "$1" | grep -oE '[^ ][=+*/-]|[=+*/-][^ ]' | wc -l)

echo "Zeilen: $zeilen"
echo "Methoden: $methoden"
echo "System.out.println Vorkommen: $println"
echo "Verstöße gegen Formatierungsrichtlinie (2): $verstoesse"