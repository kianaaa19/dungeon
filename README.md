# Dungeon Pixel (Java OOP)

Game dungeon sederhana berbasis konsol. Tugas 1 OOP Java (Sesi 1-5).

## Cara menjalankan
```
javac *.java
java Main
```

## Kontrol
- W / A / S / D lalu Enter untuk bergerak
- Berjalan ke arah musuh = menyerang
- Q untuk keluar

## Struktur class
- Entity: class induk (atribut private, constructor, getter/setter, overloading)
- Player: extends Entity (override serang, serangan kritis)
- Enemy: extends Entity (AI mengejar player)
- Boss: extends Enemy (inheritance bertingkat, override serang)
- Potion: class mandiri
- GameMap: peta dan penggambar pixel
- Main: loop game
