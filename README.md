# Course Notes

Android приложение за водене и управление на учебни бележки и задачи по курсове, разработено на Kotlin по архитектурата **MVVM + Repository** с локална база данни **Room**.

## Основни функционалности
- Преглед на всички бележки в списък (`RecyclerView`) и празно състояние при липса на бележки.
- Създаване на нова бележка (заглавие, курс/предмет, съдържание) и редакция на съществуваща бележка в отделен екран (`NoteEditorActivity`).
- Отбелязване на бележка като изпълнена (`CheckBox`) и изтриване на бележка.
- Споделяне на съдържанието на бележка към други приложения чрез `Intent.ACTION_SEND`.
- Постоянно локално съхранение чрез Room база данни.

## Архитектура и технологии
- **Език:** Kotlin
- **Архитектура:** MVVM + Repository (`Note`, `NoteDao`, `AppDatabase`, `NoteRepository`, `NoteViewModel`)
- **UI:** `ViewBinding`, `RecyclerView`, `MaterialCardView`, `FloatingActionButton`, `TextInputLayout`
- **Локална база:** Android Room (`2.7.0`) с KSP
- **Конфигурация:** `minSdk = 24`, `compileSdk = 37`, `targetSdk = 37`

## Тестове
- **Unit тестове (`src/test`):** проверка на модела `Note` и промяната на състоянието (`NoteSummaryTest`).
- **Инструментални / UI тестове (`src/androidTest`):** проверка на началния екран и отварянето на редактора при натискане на бутона за добавяне (`MainActivityUiTest`).

## Стартиране и изграждане
1. Отворете проекта в **Android Studio**.
2. Изчакайте Gradle синхронизацията да приключи.
3. Стартирайте приложението върху Android емулатор или физическо устройство (`Run`).
4. За изграждане на APK: **Build -> Build Bundle(s) / APK(s) -> Build APK(s)** (`app/build/outputs/apk/debug/app-debug.apk`).
