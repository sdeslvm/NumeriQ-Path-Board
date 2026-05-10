# Миграция с Canvas на растровые изображения

## Дата: 11 марта 2026

### Изменения:
Все графические элементы приложения заменены с программного рисования (Canvas/drawRect/drawCircle) на растровые PNG изображения.

### Созданные ресурсы (22 файла):

#### Доска и клетки:
- `res/drawable/board_background.png` - фон игровой доски (320×320)
- `res/drawable/cell_background.png` - фон одной клетки (80×80)

#### Существа для плиток (144×144 px, RGBA):
- creature_2.png - зелёный слайм
- creature_4.png - красный гриб
- creature_8.png - жёлтая гусеница
- creature_16.png - красный дракон
- creature_32.png - оранжевая светлячок
- creature_64.png - красный краб
- creature_128.png - коричневая сова
- creature_256.png - красный феникс
- creature_512.png - зелёная черепаха
- creature_1024.png - серый волк
- creature_2048.png - тёмно-синий космический дракон

#### Иконки меню (150×150 px):
- icon_play.png - зелёная кнопка старта
- icon_settings.png - синяя кнопка настроек
- icon_achievements.png - золотая кнопка достижений
- icon_title.png - логотип/трофей
- icon_menu.png - кнопка домой
- icon_gameover.png - череп (Game Over)
- icon_victory.png - трофей со звёздами (Victory)
- icon_replay.png - синяя кнопка повтора

### Обновлённые файлы:

**BoardCanvas.kt**
- Заменены Canvas рисования на Image composables
- drawRect/drawRoundRect → Image с painterResource
- CreatureDrawer рисование → Image из ресурсов
- Анимации сохранены

**MenuScreen.kt**
- Canvas рисования иконок → Image с растровыми иконками
- MenuButton теперь принимает iconResId вместо drawIcon функции
- DrawTitleIcon теперь использует icon_title.png

**GameOverScreen.kt**
- Game Over иконка → icon_gameover.png
- Меню кнопки → растровые иконки

**WinScreen.kt**
- Victory иконка → icon_victory.png
- Меню кнопки → растровые иконки

### Преимущества:
✅ Лучшее качество изображений на разных разрешениях
✅ Более предсказуемый рендеринг
✅ Возможность использовать внешние дизайнеры для создания изображений
✅ Меньше вычислений на рендеринг
✅ Проще модифицировать внешний вид

### Заметки:
- SettingsScreen и AchievementsScreen остаются с Canvas рисованием (интерактивные элементы)
- Все изображения в RGBA формате с прозрачностью
- Используется ContentScale.Crop для масштабирования без нарушения пропорций
- GameScreen сохранила Canvas для динамических полос очков
