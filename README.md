# AppAndroid

Aplicație Android simplă, scrisă în **Java**, cu exact două Activity-uri.

## Ce demonstrează

1. `MainActivity` (activitatea părinte) primește un mesaj de la utilizator.
2. Mesajul este transmis către `ChildActivity` printr-un `Intent` și `putExtra()`.
3. `ChildActivity` afișează mesajul, permite introducerea unui răspuns și îl trimite înapoi cu `setResult()`.
4. `MainActivity` primește răspunsul în `onActivityResult()`.

## Rulare

1. Instalează Android Studio.
2. Deschide Android Studio și selectează **Open**.
3. Alege folderul clonat al proiectului `AppAndroid`.
4. Așteaptă sincronizarea Gradle.
5. Instalează Android SDK Platform 35 dacă Android Studio o solicită.
6. Pornește un emulator sau conectează un telefon cu USB debugging activat.
7. Apasă **Run**.

Proiectul folosește Java și layout-uri XML. Nu are dependențe externe.
