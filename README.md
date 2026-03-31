# Star Wars App

Мобильное приложение для просмотра персонажей вселенной Звёздных Войн на основе [SWAPI](https://swapi.dev/).

## Функциональность

- Список персонажей с бесконечной пагинацией
- Поиск персонажей по имени с подсветкой совпадений
- Детальная информация о персонаже: характеристики, родная планета, количество фильмов и видов
- Работа офлайн — данные кэшируются в локальной БД, приложение работает без интернета
- Тема приложения синхронизируется с системной (светлая/тёмная)
- Splash Screen с адаптивным фоном под системную тему

## Архитектура

Проект построен по принципам **Clean Architecture** и разделён на три слоя:

**Data** — работа с данными:
- `api/` — сетевые запросы через Retrofit (SWAPI)
- `local/` — локальная база данных Room: сущности (`CharacterEntity`, `PlanetEntity`), DAO, ключи пагинации (`CharacterRemoteKeys`)
- `repository/` — `CharacterRepositoryImpl` реализует стратегию Offline-first через `CharacterRemoteMediator`
- `models/` — DTO модели (`CharacterDto`, `PlanetDto`) для парсинга ответов API

**Domain** — бизнес-логика:
- `models/` — чистые доменные модели (`CharacterDomain`, `PlanetDomain`)
- `repository/` — интерфейс `CharacterRepository`
- `usecases/` — `GetCharactersUseCase`, `GetCharacterDetailUseCase`

**Presentation** — UI:
- `screens/` — `CharactersScreen` (список + поиск), `DetailScreen` (детали персонажа)
- `components/` — переиспользуемые компоненты: `CharacterCard`, `InfoCard`
- `theme/` — цвета, типографика, размеры (`Dimens`)

## Технологии

| Категория | Библиотека |
|---|---|
| UI | Jetpack Compose, Material 3 |
| Навигация | Navigation Compose |
| DI | Hilt |
| Сеть | Retrofit 2, OkHttp, Gson |
| БД | Room |
| Пагинация | Paging 3 + RemoteMediator |
| Асинхронность | Kotlin Coroutines, Flow |
| Изображения | Coil |

- **minSdk**: 23 (Android 6.0)
- **targetSdk**: 36
- **Язык**: Kotlin

## Нестандартные решения

**Offline-first с умным кэшем** — `CharacterRemoteMediator` проверяет возраст кэша: если данные свежее 1 часа, сетевой запрос при старте пропускается. Это предотвращает визуальный прыжок списка при каждом запуске приложения.

**Стабилизация скролла при пагинации** — при подгрузке новых страниц `LazyColumn` фиксирует позицию скролла через `LaunchedEffect`, чтобы список не смещался пока пользователь его читает.

**Поиск только по кэшу** — при активном поиске `RemoteMediator` отключается, данные берутся исключительно из локальной БД. Это убирает лишний индикатор загрузки и делает поиск мгновенным.

**Подсветка результатов поиска** — совпадения в именах персонажей выделяются через `AnnotatedString` с `SpanStyle`, без дополнительных библиотек.
