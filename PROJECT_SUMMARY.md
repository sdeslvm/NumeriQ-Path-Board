# 2048 Mini-Game - Проектная документация

## Требования

### Функциональные требования
- **Игровой процесс**: Реализована классическая механика 2048 (свайп в 4 направлениях, объединение плиток, цель достичь 2048)
- **Визуализация**: Все игровые элементы представлены растровыми PNG картинками (растеризация вместо Canvas)
- **Звук**: Система управления звуком (SFX и музыка) с включением/отключением
- **Сохранение**: Сохранение лучшего результата между сеансами
- **Достижения**: Система достижений с разными уровнями сложности
- **Интерфейс**: Полностью интерактивные меню, настройки, экран достижений
- **Кроссплатформность**: Android приложение на Kotlin + Jetpack Compose

### Нефункциональные требования
- Все UI элементы - картинки (NO Canvas кроме динамических скоро-баров)
- Адаптивный дизайн с красивыми градиентными фонами
- Гладкие анимации переходов плиток
- Быстрая загрузка и отзывчивый UI

---

## Технологический стек

### Frontend
- **Язык**: Kotlin
- **UI Framework**: Jetpack Compose (современный декларативный UI)
- **Архитектура**: MVVM (Model-View-ViewModel)
- **State Management**: Flow (для reactive data updates)
- **Анимации**: Compose Animation API (Animatable, spring animations)

### Backend/Storage
- **Data Persistence**: SharedPreferences (для сохранения лучшего результата)
- **Settings**: Compose State Management

### Инструменты
- **Build System**: Gradle
- **Target SDK**: Android 13+ (API 33+)
- **Min SDK**: Android 8 (API 26)

### Дизайн и графика
- **Изображения**: PNG (RGBA format с transparency)
- **Фоны**: Градиентные изображения (1080×1920 px)
- **UI Элементы**: Растровые кнопки и иконки
- **Масштабирование**: ContentScale.FillBounds (для масштабирования без обрезки)

---

## Архитектура приложения

### Структура проекта

```
app/src/main/
├── java/com/example/game2048/
│   ├── MainActivity.kt                    # Entry point
│   ├── data/
│   │   ├── Achievement.kt                # Модель достижения
│   │   ├── GameBoard.kt                  # Состояние игровой доски
│   │   ├── GameState.kt                  # Состояние игры
│   │   ├── SoundSettings.kt              # Настройки звука
│   │   └── Tile.kt                       # Модель плитки
│   ├── engine/
│   │   ├── GameEngine.kt                 # Логика игры (свайп, объединение)
│   │   └── Direction.kt                  # Enum для направлений
│   ├── ui/
│   │   ├── screen/
│   │   │   ├── MenuScreen.kt             # Главное меню
│   │   │   ├── GameScreen.kt             # Экран игры
│   │   │   ├── WinScreen.kt              # Экран победы
│   │   │   ├── GameOverScreen.kt         # Экран проигрыша
│   │   │   ├── SettingsScreen.kt         # Настройки (SFX, Music)
│   │   │   └── AchievementsScreen.kt     # Достижения
│   │   ├── board/
│   │   │   └── BoardCanvas.kt            # Рендеринг игровой доски
│   │   ├── theme/
│   │   │   ├── Color.kt                  # Цветовая палитра
│   │   │   └── Theme.kt                  # Compose Theme
│   │   └── sound/
│   │       └── SoundManager.kt           # Управление звуком
│   └── viewmodel/
│       ├── GameViewModel.kt              # Game state management
│       ├── SettingsViewModel.kt          # Settings state management
│       └── AchievementViewModel.kt       # Achievements state management
└── res/
    ├── drawable/                        # PNG изображения (47 файлов)
    │   ├── bg_*.png                     # Фоны для экранов (4 файла)
    │   ├── btn_*.png                    # Кнопки меню (11 файлов)
    │   ├── creature_*.png               # Плитки с существами (11 файлов)
    │   ├── board_background.png         # Фон доски
    │   ├── cell_background.png          # Фон ячеек
    │   ├── icon_title.png               # Иконка заголовка
    │   └── achievement_*.png            # Картинки достижений (12 файлов)
    └── values/
        ├── strings.xml                  # Строковые ресурсы
        └── themes.xml                   # Темы оформления
```

---

## Ключевые компоненты

### 1. GameEngine (Логика игры)
- **Движок плиток**: Логика движения и объединения плиток в 4 направлениях
- **Генерация новых плиток**: Случайные плитки (90% шанс 2, 10% шанс 4)
- **Проверка побед/поражений**: Определение состояния конца игры
- **Система оценки**: Подсчет текущего и лучшего результата

### 2. ViewModels (MVVM)
- **GameViewModel**: Управляет состоянием доски, счета, проверка побед/поражений
- **SettingsViewModel**: Управляет настройками (SFX, Music, Vibration)
- **AchievementViewModel**: Управляет системой достижений

### 3. Экраны (Compose)
- **MenuScreen**: Главное меню с кнопками Play, Settings, Achievements
- **GameScreen**: Основной экран игры с доской 4×4, score bars, кнопка Menu
- **WinScreen**: Экран при достижении 2048
- **GameOverScreen**: Экран при невозможности ходов
- **SettingsScreen**: Динамические кнопки Toggle для SFX и Music
- **AchievementsScreen**: Сетка достижений (2 колонны) с большими блоками и скроллом

### 4. BoardCanvas (Рендеринг)
- **Позиционирование**: col × 80 + 8 = позиция в пикселях (адаптировано под 4×4 сетку в 320×320)
- **Размеры**: Ячейки 72×72, плитки 144×144
- **Анимации**: Spring анимации движения плиток с bounce эффектом
- **Масштабирование**: ContentScale.FillBounds для всех изображений

---

## Дизайн и визуализация

### Цветовая схема
- **Фоны**: Темные градиенты (синий, фиолетовый) для атмосферности
- **Кнопки**: Яркие цвета (зеленый, синий, оранжевый, золотой)
- **Плитки**: Иконки существ (зеленые смайлики, розовые шарики, облака и т.д.)
- **Toggle buttons**: Зеленый (ON), красный (OFF)

### Размеры элементов
- **Экран**: 1080×1920 px (full HD портретная ориентация)
- **Фоны**: 1080×1920 (gradient PNG)
- **Кнопки меню**: 280×100 dp
- **Кнопки toggle**: 200×80 dp
- **Блоки достижений**: 240×280 px (больших картинки)
- **Доска**: 320×320 dp (четыре ячейки по 80×80 dp включая gap)
- **Ячейки**: 72×72 px (визуально), размер слота 80×80 dp

### Изображения (47 файлов)
- **Фоны**: bg_menu, bg_game, bg_settings, bg_achievements (4)
- **Кнопки**: btn_play, btn_settings, btn_achievements, btn_continue, btn_restart, btn_menu, btn_back_large, btn_menu_game (8)
- **Toggle buttons**: btn_sfx_on/off, btn_music_on/off (4)
- **Плитки**: creature_2, creature_4, ..., creature_2048 (11)
- **Доска**: board_background, cell_background (2)
- **Иконка**: icon_title (1)
- **Достижения**: achievement_block_tier1-4_locked/unlocked (8)
- **Маленькие иконки**: achievement_tier1-4_locked/unlocked (8)

---

## Система достижений

### Уровни (Tiers)
- **Tier 1**: requiredValue < 512 (синий)
- **Tier 2**: requiredValue 512-1023 (зеленый)
- **Tier 3**: requiredValue 1024-2047 (оранжевый)
- **Tier 4**: requiredValue >= 2048 (золотой)

### Визуализация
- Большие блоки (240×280) с индикатором уровня (кружки внизу)
- Разблокированные: яркие цвета + звезда в центре
- Заблокированные: серые с иконкой замка
- 2-колоночная сетка со скроллом

---

## Состояния и Flow

### Game States
```
Menu → Game → (Win/GameOver) → Menu
        ↓
     Settings
     Achievements
```

### Data Flow
- ViewModel → Flow<State> → Composable (State.collectAsState())
- User Input → ViewModel.move(Direction) → GameEngine → Board Update → UI Recompose

### Сохранение
- Best Score: SharedPreferences
- Settings: In-memory Flow
- Achievements: In-memory List<Achievement>

---

## Навигация

### Экран Menu
```
Title
  ↓
[PLAY]        → GameScreen
[SETTINGS]    → SettingsScreen
[ACHIEVEMENTS] → AchievementsScreen
```

### GameScreen
```
Score Bars ← Menu Button (верх-право)
    ↓
4×4 Board (свайп управление)
    ↓
(Win/GameOver) → соответствующий экран
```

### Settings/Achievements
```
[BACK] → Menu
  ↓
Content (Settings toggles / Achievement blocks)
```

---

## Анимации

### Движение плиток
- **Type**: Spring animation (dampingRatio: MediumBouncy, stiffness: MediumLow)
- **Trigger**: LaunchedEffect при изменении позиции плитки
- **Duration**: ~500ms (зависит от spring параметров)

### Нажатие кнопок
- **Type**: Scale анимация (0.9x при нажатии)
- **Duration**: 100ms tween

---

## Performance Оптимизации

- **Lazy loading**: Compose автоматически оптимизирует перерисовки
- **Кэширование**: painterResource кэшируется Compose'ом
- **Image format**: PNG с потерей качества (оптимизированные размеры)
- **Canvas**: Используется ТОЛЬКО для динамических score bars (остальное - Image)

---

## Потенциальные улучшения

1. **Multiplayer**: Сетевая игра с другими игроками
2. **Leaderboard**: Глобальная таблица лидеров
3. **More Achievements**: Расширить систему достижений
4. **Sound Effects**: Добавить SFX для разных действий
5. **Animations**: Более сложные эффекты при объединении плиток
6. **Dark Mode**: Альтернативная цветовая тема
7. **Difficulty Levels**: Разные сложности игры

---

## Выводы для следующих мини-игр

### Что работает хорошо
✅ MVVM архитектура с ViewModel + Flow
✅ Полностью на Compose UI (no XML layouts)
✅ Все графика - PNG картинки (масштабируемо)
✅ Модульная структура (легко расширяется)
✅ Clear separation of concerns (data, engine, ui)

### Шаблон для новых игр
1. **Structure**: Повторить folder structure (data, engine, ui/screen, viewmodel)
2. **ViewModel**: GameViewModel для state management
3. **Screens**: Menu → Game → GameOver/Win → Menu
4. **Graphics**: Все на PNG (no Canvas если возможно)
5. **Storage**: SharedPreferences для сохранений
6. **Animations**: Compose Animation API для движений

### Scalability
- Легко добавить новые экраны (новый файл в ui/screen/)
- Легко добавить новых ViewModels для разных систем
- Архитектура позволяет мульти-платформность (iOS через Compose Multiplatform)
