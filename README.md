# Memory Game

Lojë e thjeshtë e kujtesës me karta, e zhvilluar në Java duke përdorur
Swing. Tabela është 4x4 dhe përmban 8 çifte simbolesh.

## Organizimi

- `Card` - përfaqëson një kartë dhe gjendjen e saj.
- `Board` - krijon dhe përzien kartat.
- `GameController` - menaxhon zgjedhjet, çiftet, lëvizjet dhe kohëmatësin.
- `MemoryGameFrame` - ndërfaqja grafike dhe eventet e mausit/tastierës.
- `Main` - pika hyrëse e programit.

## Ekzekutimi

Kërkohet JDK 8 ose më i ri. Nga direktoria kryesore ekzekutoni:

```text
javac -d out src\memorygame\*.java
java -cp out memorygame.Main
```

Mund të hapni gjithashtu projektin në IntelliJ IDEA dhe të ekzekutoni klasën
`memorygame.Main`. Çdo buton mund të aktivizohet me maus ose me tastierë.
