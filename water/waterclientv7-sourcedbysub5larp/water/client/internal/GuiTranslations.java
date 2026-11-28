package water.client.internal;

import java.util.Map;
import java.util.Map.Entry;

final class GuiTranslations {
  static final Map<String, String> STRINGS_BY_STRING;

  private GuiTranslations() {}

  static {
    Entry[] entryArray;
    Entry[] entryArray2 = entryArray = new Entry[386];
    entryArray[0] = Map.entry("Горизонтальный", "Horizontal");
    entryArray2[1] = Map.entry("Жидкие пятна", "Liquid Blobs");
    entryArray2[2] = Map.entry("По квадрату", "Four Corners");
    entryArray2[3] = Map.entry("Темы", "Themes");
    entryArray2[4] = Map.entry(" цвет", " Color");
    entryArray2[5] = Map.entry("2D Картинка", "2D Image");
    entryArray2[6] = Map.entry("Авто взмах", "Auto Swing");
    entryArray2[7] = Map.entry("Авто-громкость (AGC)", "Auto Gain (AGC)");
    entryArray2[8] = Map.entry("Активация", "Activation");
    entryArray2[9] = Map.entry("Альфа", "Alpha");
    entryArray2[10] = Map.entry("Анимации чата", "Chat Animations");
    entryArray2[11] = Map.entry("Анимация инвентаря", "Inventory Animation");
    entryArray2[12] = Map.entry("Анимация таба", "Tab Animation");
    entryArray2[13] = Map.entry("Анимация хотбара", "Hotbar Animation");
    entryArray2[14] = Map.entry("Аура", "Aura");
    entryArray2[15] = Map.entry("Белая", "White");
    entryArray2[16] = Map.entry("Белый", "White");
    entryArray2[17] = Map.entry("Белый центр", "White Center");
    entryArray2[18] = Map.entry("Бета", "Beta");
    entryArray2[19] = Map.entry("Бинды", "Keybinds");
    entryArray2[20] = Map.entry("Бонк", "Bonk");
    entryArray2[21] = Map.entry("Введите...", "Enter...");
    entryArray2[22] = Map.entry("Ввод в поиске", "Search Typing");
    entryArray2[23] = Map.entry("Ветер", "Wind");
    entryArray2[24] = Map.entry("Взмах", "Swing");
    entryArray2[25] = Map.entry("Взмах 2", "Swing 2");
    entryArray2[26] = Map.entry("Вид жабы", "Frog Variant");
    entryArray2[27] = Map.entry("Вид от третьего лица", "Third Person View");
    entryArray2[28] = Map.entry("Вкл/выкл модулей", "Toggle Modules");
    entryArray2[29] = Map.entry("Вниз", "Down");
    entryArray2[30] = Map.entry("Волна", "Wave");
    entryArray2[31] = Map.entry("Волны при перетаскивании", "Drag Ripples");
    entryArray2[32] = Map.entry("Вращение частиц", "Particle Rotation");
    entryArray2[33] = Map.entry("Время жизни частиц", "Particle Lifetime");
    entryArray2[34] = Map.entry("Время метки", "Marker Duration");
    entryArray2[35] = Map.entry("Всех", "Everyone");
    entryArray2[36] = Map.entry("Вторичный предмет", "Secondary Item");
    entryArray2[37] = Map.entry("Второй", "Second");
    entryArray2[38] = Map.entry("Второй цвет неба", "Second Sky Color");
    entryArray2[39] = Map.entry("Выкл", "Off");
    entryArray2[40] = Map.entry("Выпад", "Thrust");
    entryArray2[41] = Map.entry("Выпадающие списки", "Dropdowns");
    entryArray2[42] = Map.entry("Высветление контура", "Outline Highlight");
    entryArray2[43] = Map.entry("Высота захвата", "Capture Height");
    entryArray2[44] = Map.entry("Высота тона", "Pitch");
    entryArray2[45] = Map.entry("Гамма", "Gamma");
    entryArray2[46] = Map.entry("Говорить", "Push to Talk");
    entryArray2[47] = Map.entry("Головной убор", "Headwear");
    entryArray2[48] = Map.entry("Голос в Party", "Party Voice");
    entryArray2[49] = Map.entry("Голосовой чат", "Voice Chat");
    entryArray2[50] = Map.entry("Гравитация", "Gravity");
    entryArray2[51] = Map.entry("Градиент", "Gradient");
    entryArray2[52] = Map.entry("Громкость голоса", "Voice Volume");
    entryArray2[53] = Map.entry("Громкость интерфейса", "Interface Volume");
    entryArray2[54] = Map.entry("Громкость чата", "Chat Volume");
    entryArray2[55] = Map.entry("Гуй игроков в мире", "Player Menus in World");
    entryArray2[56] = Map.entry("Два", "Two");
    entryArray2[57] = Map.entry("Движение цвета", "Color Movement");
    entryArray2[58] = Map.entry("Дельта", "Delta");
    entryArray2[59] = Map.entry("Дзета", "Zeta");
    entryArray2[60] = Map.entry("Динамика поля зрения", "Dynamic FOV");
    entryArray2[61] = Map.entry("Дистанция тумана", "Fog Distance");
    entryArray2[62] = Map.entry("Длительность", "Duration");
    entryArray2[63] = Map.entry("Дополнение к дистанции", "Extra Distance");
    entryArray2[64] = Map.entry("Друзей", "Friends");
    entryArray2[65] = Map.entry("Друзья", "Friends");
    entryArray2[66] = Map.entry("Жаба", "Frog");
    entryArray2[67] = Map.entry("Желе", "Jelly");
    entryArray2[68] = Map.entry("Животные", "Animals");
    entryArray2[69] = Map.entry("Жми", "Click");
    entryArray2[70] = Map.entry("Заглушить всех", "Mute All");
    entryArray2[71] = Map.entry("Задержка прокрутки", "Scroll Delay");
    entryArray2[72] = Map.entry("Закручивание", "Twist");
    entryArray2[73] = Map.entry("Заливка", "Fill");
    entryArray2[74] = Map.entry("Заменять имена на", "Replace Names With");
    entryArray2[75] = Map.entry("Зациклить", "Loop");
    entryArray2[76] = Map.entry("Звездопад", "Meteor Shower");
    entryArray2[77] = Map.entry("Звуки интерфейса", "Interface Sounds");
    entryArray2[78] = Map.entry("Звуки чата", "Chat Sounds");
    entryArray2[79] = Map.entry("Изменять позицию при движении мыши", "Follow Mouse Movement");
    entryArray2[80] = Map.entry("Иконки", "Icons");
    entryArray2[81] = Map.entry("Искажение", "Distortion");
    entryArray2[82] = Map.entry("Искажение стекла", "Glass Distortion");
    entryArray2[83] = Map.entry("Йота", "Iota");
    entryArray2[84] = Map.entry("К цели", "Towards Target");
    entryArray2[85] = Map.entry("Кагуне Канэки", "Kaneki Kagune");
    entryArray2[86] = Map.entry("Кастом", "Custom");
    entryArray2[87] = Map.entry("Кастомный ранг", "Custom Rank");
    entryArray2[88] = Map.entry("Клавиша", "Key");
    entryArray2[89] = Map.entry("Клавиша меню", "Menu Key");
    entryArray2[90] = Map.entry("Клавиша обзора", "Freelook Key");
    entryArray2[91] = Map.entry("Клавиша приближения", "Zoom Key");
    entryArray2[92] = Map.entry("Клавиша свапа", "Swap Key");
    entryArray2[93] = Map.entry("Клавиша смены", "Switch Key");
    entryArray2[94] = Map.entry("Классический", "Classic");
    entryArray2[95] = Map.entry("Клиент-рект", "Client Panel");
    entryArray2[96] = Map.entry("Клиентский", "Client");
    entryArray2[97] = Map.entry("Кнопка", "Button");
    entryArray2[98] = Map.entry("Кнопка свапа", "Swap Button");
    entryArray2[99] = Map.entry("Кнопки", "Buttons");
    entryArray2[100] = Map.entry("Кнопки мыши", "Mouse Buttons");
    entryArray2[101] = Map.entry("Кого скрывать", "Hide Players");
    entryArray2[102] = Map.entry("Козочка", "Goat");
    entryArray2[103] = Map.entry("Кол-во частиц", "Particle Count");
    entryArray2[104] = Map.entry("Колебание", "Oscillation");
    entryArray2[105] = Map.entry("Контур", "Outline");
    entryArray2[106] = Map.entry("Координаты", "Coordinates");
    entryArray2[107] = Map.entry("Копьё", "Spear");
    entryArray2[108] = Map.entry("Королевские крылья", "Royal Wings");
    entryArray2[109] = Map.entry("Корона", "Crown");
    entryArray2[110] = Map.entry("Край стекла", "Glass Edge");
    entryArray2[111] = Map.entry("Крестик", "Cross");
    entryArray2[112] = Map.entry("Криминал", "Criminal");
    entryArray2[113] = Map.entry("Круг", "Circle");
    entryArray2[114] = Map.entry("Кружок", "Dot");
    entryArray2[115] = Map.entry("Крылья", "Wings");
    entryArray2[116] = Map.entry("Крылья Серафима", "Seraph Wings");
    entryArray2[117] = Map.entry("Куллинг сущностей", "Entity Culling");
    entryArray2[118] = Map.entry("ЛКМ", "Left Mouse");
    entryArray2[119] = Map.entry("Меню", "Menu");
    entryArray2[120] = Map.entry("Менять насыщенность", "Adjust Saturation");
    entryArray2[121] = Map.entry("Металл", "Metal");
    entryArray2[122] = Map.entry("Метка", "Marker");
    entryArray2[123] = Map.entry("Метка приземления", "Landing Marker");
    entryArray2[124] = Map.entry("Модель", "Model");
    entryArray2[125] = Map.entry("Мультиселекты", "Multi-selects");
    entryArray2[126] = Map.entry("На земле", "On Ground");
    entryArray2[127] = Map.entry("Наклон", "Tilt");
    entryArray2[128] = Map.entry("Наклон при перетаскивании", "Drag Tilt");
    entryArray2[129] = Map.entry("Настройки модуля", "Module Settings");
    entryArray2[130] = Map.entry("Насыщенность", "Saturation");
    entryArray2[131] = Map.entry("Насыщенность радуги", "Rainbow Saturation");
    entryArray2[132] = Map.entry("Начальная скорость", "Initial Speed");
    entryArray2[133] =
        Map.entry(
            "Невероятно длинное название ползунка регулировки чего-то очень важного",
            "Very Long Slider Setting Name for Layout Testing");
    entryArray2[134] = Map.entry("Низкий", "Low");
    entryArray2[135] = Map.entry("Ник", "Nickname");
    entryArray2[136] = Map.entry("Новый", "New");
    entryArray2[137] = Map.entry("Обычная", "Normal");
    entryArray2[138] = Map.entry("Огнестойкость", "Fire Resistance");
    entryArray2[139] = Map.entry("Огонь", "Fire");
    entryArray2[140] = Map.entry("Огонь на сущностях", "Entity Fire");
    entryArray2[141] = Map.entry("Ограничение прорисовки", "Render Distance Limit");
    entryArray2[142] = Map.entry("Один", "One");
    entryArray2[143] = Map.entry("Окружность", "Ring");
    entryArray2[144] = Map.entry("Опции", "Options");
    entryArray2[145] = Map.entry("Освещение", "Lighting");
    entryArray2[146] = Map.entry("Основной", "Primary");
    entryArray2[147] = Map.entry("Основной цвет", "Primary Color");
    entryArray2[148] = Map.entry("От хп", "Health Based");
    entryArray2[149] = Map.entry("От цели", "Target Based");
    entryArray2[150] = Map.entry("Открытие/закрытие меню", "Open/Close Menu");
    entryArray2[151] = Map.entry("Открыть", "Open");
    entryArray2[152] = Map.entry("Отображение насыщенности", "Saturation Display");
    entryArray2[153] = Map.entry("Отступ", "Spacing");
    entryArray2[154] = Map.entry("Отступ атаки", "Attack Offset");
    entryArray2[155] =
        Map.entry(
            "Очень длинное название булевого флага для проверки бегущей строки",
            "Very Long Toggle Setting Name for Scrolling Text Testing");
    entryArray2[156] =
        Map.entry(
            "Ошеломительно длинное название однострочного текстового поля ввода",
            "Very Long Single-line Text Input Setting Name");
    entryArray2[157] = Map.entry("Ошибки команд", "Command Errors");
    entryArray2[158] = Map.entry("ПКМ", "Right Mouse");
    entryArray2[159] = Map.entry("Память цели (сек)", "Target Memory (sec)");
    entryArray2[160] = Map.entry("Пати", "Party");
    entryArray2[161] = Map.entry("Первый", "First");
    entryArray2[162] = Map.entry("Перетаскивание", "Dragging");
    entryArray2[163] = Map.entry("Перетаскивание предметов", "Item Dragging");
    entryArray2[164] = Map.entry("Пиксели", "Pixels");
    entryArray2[165] = Map.entry("Питомец", "Pet");
    entryArray2[166] = Map.entry("Плавный F5", "Smooth F5");
    entryArray2[167] = Map.entry("Пламя", "Flame");
    entryArray2[168] = Map.entry("Плевок", "Spit");
    entryArray2[169] = Map.entry("По голосу", "Voice Activated");
    entryArray2[170] = Map.entry("Поворот к игроку", "Face Player");
    entryArray2[171] = Map.entry("Подкрас стекла", "Glass Tint");
    entryArray2[172] = Map.entry("Подкраска", "Tint");
    entryArray2[173] = Map.entry("Подкрашивать цветом", "Apply Color Tint");
    entryArray2[174] = Map.entry("Подсветка «", "Highlight: ");
    entryArray2[175] = Map.entry("Показывать в табе", "Show in Tab");
    entryArray2[176] = Map.entry("Показывать в тегах", "Show in Nametags");
    entryArray2[177] = Map.entry("Показывать питомца другим клиентам", "Show Pet to Other Clients");
    entryArray2[178] = Map.entry("Покачивание камеры", "View Bobbing");
    entryArray2[179] = Map.entry("Покачивание растений", "Plant Sway");
    entryArray2[180] = Map.entry("Полдень", "Noon");
    entryArray2[181] = Map.entry("Ползунок", "Slider");
    entryArray2[182] = Map.entry("Полночь", "Midnight");
    entryArray2[183] = Map.entry("Полоса босса", "Boss Bar");
    entryArray2[184] = Map.entry("Порог ХП", "Health Threshold");
    entryArray2[185] = Map.entry("Порог голоса", "Voice Threshold");
    entryArray2[186] = Map.entry("Порывы ветра", "Wind Gusts");
    entryArray2[187] = Map.entry("Предметы в метке", "Marker Items");
    entryArray2[188] = Map.entry("Предпросмотр", "Preview");
    entryArray2[189] = Map.entry("Преломление", "Refraction");
    entryArray2[190] = Map.entry("Прерывать при движении", "Cancel on Movement");
    entryArray2[191] = Map.entry("Пресет полёта", "Flight Preset");
    entryArray2[192] = Map.entry("Приближение", "Zoom");
    entryArray2[193] = Map.entry("Пробел", "Space");
    entryArray2[194] = Map.entry("Проекция", "Projection");
    entryArray2[195] = Map.entry("Прозрачность заливки", "Fill Opacity");
    entryArray2[196] = Map.entry("Прозрачность предпросмотра", "Preview Opacity");
    entryArray2[197] = Map.entry("Прозрачность цвета", "Color Opacity");
    entryArray2[198] = Map.entry("Проигрывание", "Playback");
    entryArray2[199] = Map.entry("Прочее", "Other");
    entryArray2[200] = Map.entry("Пёрл", "Pearl");
    entryArray2[201] = Map.entry("Радиус свечения", "Glow Radius");
    entryArray2[202] = Map.entry("Разброс радуги", "Rainbow Spread");
    entryArray2[203] = Map.entry("Размер частиц", "Particle Size");
    entryArray2[204] = Map.entry("Размытие фона", "Background Blur");
    entryArray2[205] = Map.entry("Ранг ReallyWorld", "ReallyWorld Rank");
    entryArray2[206] = Map.entry("Реакция на цель", "Target Response");
    entryArray2[207] = Map.entry("Реализм", "Realism");
    entryArray2[208] = Map.entry("Регенерация", "Regeneration");
    entryArray2[209] = Map.entry("Редактор", "Editor");
    entryArray2[210] = Map.entry("Режим отображения", "Display Mode");
    entryArray2[211] = Map.entry("Режим свечения", "Glow Mode");
    entryArray2[212] = Map.entry("Режим цвета полосы хп", "Health Bar Color Mode");
    entryArray2[213] = Map.entry("Резкость края", "Edge Sharpness");
    entryArray2[214] = Map.entry("Рисовать точку", "Draw Dot");
    entryArray2[215] = Map.entry("Робот", "Robot");
    entryArray2[216] = Map.entry("Сатурация стекла", "Glass Saturation");
    entryArray2[217] = Map.entry("Свечение + обводка", "Glow + Outline");
    entryArray2[218] = Map.entry("Свечение картинки", "Image Glow");
    entryArray2[219] = Map.entry("Свободный обзор", "Freelook");
    entryArray2[220] = Map.entry("Свои тотемы", "Own Totems");
    entryArray2[221] = Map.entry("Свой цвет линии", "Custom Line Color");
    entryArray2[222] = Map.entry("Свой цвет частиц", "Custom Particle Color");
    entryArray2[223] = Map.entry("Своё небо", "Custom Sky");
    entryArray2[224] = Map.entry("Сдвиг", "Offset");
    entryArray2[225] = Map.entry("Себя", "Self");
    entryArray2[226] = Map.entry("Себя и друзей", "Self and Friends");
    entryArray2[227] = Map.entry("Северное сияние", "Northern Lights");
    entryArray2[228] = Map.entry("Селекты", "Dropdowns");
    entryArray2[229] = Map.entry("Сила искривления", "Distortion Strength");
    entryArray2[230] = Map.entry("Сила края", "Edge Strength");
    entryArray2[231] = Map.entry("Сила листвы", "Leaf Sway Strength");
    entryArray2[232] = Map.entry("Сила размытия", "Blur Strength");
    entryArray2[233] = Map.entry("Сила свечения", "Glow Strength");
    entryArray2[234] = Map.entry("Сила травы", "Grass Sway Strength");
    entryArray2[235] = Map.entry("Сила цвета", "Color Strength");
    entryArray2[236] = Map.entry("Синхронизация", "Synchronization");
    entryArray2[237] = Map.entry("Скорость ветра", "Wind Speed");
    entryArray2[238] = Map.entry("Скорость подъема", "Rise Speed");
    entryArray2[239] = Map.entry("Скорость радуги", "Rainbow Speed");
    entryArray2[240] = Map.entry("Скорость частиц", "Particle Speed");
    entryArray2[241] = Map.entry("Скругление углов", "Corner Rounding");
    entryArray2[242] = Map.entry("Скрыть координаты", "Hide Coordinates");
    entryArray2[243] = Map.entry("Слайдеры", "Sliders");
    entryArray2[244] = Map.entry("Следовать", "Follow");
    entryArray2[245] = Map.entry("Слом", "Break");
    entryArray2[246] = Map.entry("Случайно", "Random");
    entryArray2[247] = Map.entry("Случайный цвет частиц", "Random Particle Color");
    entryArray2[248] = Map.entry("Смена категории", "Category Switch");
    entryArray2[249] = Map.entry("Смена руки", "Hand Switch");
    entryArray2[250] = Map.entry("Смешивание", "Blending");
    entryArray2[251] = Map.entry("Снег", "Snow");
    entryArray2[252] = Map.entry("Снежок", "Snowball");
    entryArray2[253] = Map.entry("Сова", "Owl");
    entryArray2[254] =
        Map.entry(
            "Сокрушительно длинное название кнопки выполнения действия по клику",
            "Very Long Action Button Name for Layout Testing");
    entryArray2[255] = Map.entry("Соотношение", "Aspect Ratio");
    entryArray2[256] = Map.entry("Средний", "Medium");
    entryArray2[257] = Map.entry("Стандарт", "Default");
    entryArray2[258] = Map.entry("Стартовый зум", "Initial Zoom");
    entryArray2[259] = Map.entry("Старый", "Old");
    entryArray2[260] = Map.entry("Стоны", "Moans");
    entryArray2[261] = Map.entry("Стрела", "Arrow");
    entryArray2[262] = Map.entry("Таблица счёта", "Scoreboard");
    entryArray2[263] = Map.entry("Текстовые поля", "Text Fields");
    entryArray2[264] = Map.entry("Текстура частиц", "Particle Texture");
    entryArray2[265] = Map.entry("Тема", "Theme");
    entryArray2[266] = Map.entry("Тета", "Theta");
    entryArray2[267] = Map.entry("Тип звука", "Sound Type");
    entryArray2[268] = Map.entry("Тип неба", "Sky Type");
    entryArray2[269] = Map.entry("Тип робота", "Robot Type");
    entryArray2[270] = Map.entry("Только друзья", "Friends Only");
    entryArray2[271] = Map.entry("Только по цели", "Target Only");
    entryArray2[272] = Map.entry("Только при наводке", "Only While Aiming");
    entryArray2[273] = Map.entry("Только с предметом", "Only With Item");
    entryArray2[274] = Map.entry("Только свой", "Own Only");
    entryArray2[275] = Map.entry("Только себя", "Self Only");
    entryArray2[276] = Map.entry("Траектория", "Trajectory");
    entryArray2[277] = Map.entry("Транслировать гуй", "Share Menu");
    entryArray2[278] = Map.entry("Трезубец", "Trident");
    entryArray2[279] = Map.entry("Третий", "Third");
    entryArray2[280] = Map.entry("Три", "Three");
    entryArray2[281] = Map.entry("Тряска камеры", "Camera Shake");
    entryArray2[282] = Map.entry("Тряска при перетаскивании", "Drag Shake");
    entryArray2[283] = Map.entry("Уведомление", "Notification");
    entryArray2[284] = Map.entry("Ультра", "Ultra");
    entryArray2[285] =
        Map.entry(
            "Умопомрачительно длинное название выбора цвета подсветки элемента",
            "Very Long Highlight Color Setting Name for Layout Testing");
    entryArray2[286] =
        Map.entry(
            "Феноменально длинное название множественного выбора элементов списка",
            "Very Long Multi-select Setting Name for Layout Testing");
    entryArray2[287] = Map.entry("Физика", "Physics");
    entryArray2[288] = Map.entry("Флаг", "Flag");
    entryArray2[289] = Map.entry("Ходьба", "Walking");
    entryArray2[290] = Map.entry("Хотбар при чате", "Hotbar in Chat");
    entryArray2[291] = Map.entry("Цвет в команде", "Team Color");
    entryArray2[292] = Map.entry("Цвет волны", "Wave Color");
    entryArray2[293] = Map.entry("Цвет клиента", "Client Color");
    entryArray2[294] = Map.entry("Цвет купола при игроке", "Player Dome Color");
    entryArray2[295] = Map.entry("Цвет неба", "Sky Color");
    entryArray2[296] = Map.entry("Цвет неба 1", "Sky Color 1");
    entryArray2[297] = Map.entry("Цвет неба 2", "Sky Color 2");
    entryArray2[298] = Map.entry("Цвет фона для «", "Background Color for: ");
    entryArray2[299] = Map.entry("Цвета", "Colors");
    entryArray2[300] = Map.entry("Цели", "Targets");
    entryArray2[301] = Map.entry("Цели эффекта", "Effect Targets");
    entryArray2[302] = Map.entry("Частицы", "Particles");
    entryArray2[303] = Map.entry("Чекбоксы", "Checkboxes");
    entryArray2[304] = Map.entry("Что спавнить", "Spawn Type");
    entryArray2[305] = Map.entry("Чувствительность микрофона", "Microphone Sensitivity");
    entryArray2[306] =
        Map.entry(
            "Чудовищно длинное название горячей клавиши активации функции",
            "Very Long Activation Key Setting Name for Layout Testing");
    entryArray2[307] = Map.entry("Чёрная дыра", "Black Hole");
    entryArray2[308] = Map.entry("Шапка", "Hat");
    entryArray2[309] = Map.entry("Шипы", "Spikes");
    entryArray2[310] = Map.entry("Ширина захвата", "Capture Width");
    entryArray2[311] = Map.entry("Ширина контура", "Outline Width");
    entryArray2[312] = Map.entry("Шлепок", "Slap");
    entryArray2[313] = Map.entry("Шумоподавление", "Noise Suppression");
    entryArray2[314] =
        Map.entry(
            "Экстремально длинное название выпадающего списка выбора режима работы",
            "Very Long Mode Dropdown Setting Name for Layout Testing");
    entryArray2[315] = Map.entry("Элементы", "Elements");
    entryArray2[316] = Map.entry("Эмоции", "Emotes");
    entryArray2[317] = Map.entry("Эпсилон", "Epsilon");
    entryArray2[318] = Map.entry("Эта", "Eta");
    entryArray2[319] = Map.entry("Эффекты", "Effects");
    entryArray2[320] = Map.entry("Яркость неба", "Sky Brightness");
    entryArray2[321] = Map.entry("Яркость свечения", "Glow Brightness");
    entryArray2[322] = Map.entry("Яркость стекла", "Glass Brightness");
    entryArray2[323] = Map.entry("Ясно", "Clear");
    entryArray2[324] = Map.entry("Открывает клик-меню клиента.", "Opens the client menu.");
    entryArray2[325] =
        Map.entry(
            "Общий стиль (стекло, свечение, цвета) для всех элементов интерфейса.",
            "Shared glass, glow and color settings for the interface.");
    entryArray2[326] =
        Map.entry(
            "Тосты-уведомления в правом нижнем углу.",
            "Shows notifications in the bottom right corner.");
    entryArray2[327] =
        Map.entry(
            "Автоматически отправляет выбранные команды по кулдауну, по очереди.",
            "Sends selected commands in sequence at a set interval.");
    entryArray2[328] =
        Map.entry("Автоматизирует запросы на дуэли.", "Automatically sends duel requests.");
    entryArray2[329] =
        Map.entry("Перевыставляет предметы на аукционе.", "Relists items on the auction house.");
    entryArray2[330] =
        Map.entry("Автоматически возрождает после смерти.", "Automatically respawns after death.");
    entryArray2[331] =
        Map.entry("Удерживает спринт при движении вперёд", "Keeps sprinting while moving forward.");
    entryArray2[332] =
        Map.entry(
            "Свапает боевой предмет в оффхенд по бинду одним кликом, без открытия инвентаря.",
            "Swaps a combat item into the offhand with a key press.");
    entryArray2[333] =
        Map.entry(
            "Автоматически принимает запросы на телепорт.",
            "Automatically accepts teleport requests.");
    entryArray2[334] =
        Map.entry(
            "Плавный зум камеры и плавное переключение F5.",
            "Smooth camera zoom and perspective switching.");
    entryArray2[335] =
        Map.entry(
            "Бросает эндер-жемчуг из хотбара по нажатию клавиши.",
            "Throws an ender pearl from the hotbar with a key press.");
    entryArray2[336] =
        Map.entry(
            "Звуки клиента для действий модулей и меню.", "Sounds for module actions and menus.");
    entryArray2[337] =
        Map.entry(
            "Убирает задержку разбивания энд-кристаллов при удержании атаки.",
            "Removes the delay between breaking end crystals while attacking.");
    entryArray2[338] =
        Map.entry("Выводит координаты смерти в чат.", "Prints death coordinates in chat.");
    entryArray2[339] =
        Map.entry(
            "Легитный свап элитры на нагрудник через открытие инвентаря.",
            "Swaps an elytra and chestplate through the inventory.");
    entryArray2[340] =
        Map.entry(
            "Убирает задержку при использовании бутылочек опыта.",
            "Removes the delay when using experience bottles.");
    entryArray2[341] =
        Map.entry(
            "Свободный обзор камерой от третьего лица при зажатии клавиши",
            "Look around in third person while holding a key.");
    entryArray2[342] =
        Map.entry(
            "Показывает метку клиента у других пользователей WaterClientRuntime.",
            "Shows a client badge for other WaterClient users.");
    entryArray2[343] =
        Map.entry(
            "Смена ведущей руки одним нажатием клавиши, без меню.",
            "Switches your main hand with a key press.");
    entryArray2[344] =
        Map.entry("Проигрывает звук при попадании.", "Plays a sound when you hit a target.");
    entryArray2[345] =
        Map.entry(
            "Показывает зоны HolyWorld-предметов после использования.",
            "Shows HolyWorld item effect areas after use.");
    entryArray2[346] =
        Map.entry(
            "Общий чат клиента через локальный мост. Используйте .irc для общения.",
            "Shared client chat through a local bridge. Use .irc to chat.");
    entryArray2[347] =
        Map.entry(
            "Прокручивает подходящие предметы в инвентаре с клавишами-модификаторами.",
            "Scrolls matching inventory items using modifier keys.");
    entryArray2[348] =
        Map.entry(
            "Поднимает FPS: куллинг сущностей, частиц и тайлов, дистанция, облака.",
            "Improves FPS through culling and render distance settings.");
    entryArray2[349] =
        Map.entry(
            "Метки для участников Party. Нажмите бинд, чтобы поставить ping.",
            "Party markers. Press the assigned key to place a ping.");
    entryArray2[350] =
        Map.entry(
            "Собирает причины просадок FPS и сохраняет отчёт при выключении.",
            "Records FPS drops and saves a report when disabled.");
    entryArray2[351] =
        Map.entry(
            "Показывает содержимое шалкера. SHIFT — заглянуть, CTRL — закрепить.",
            "Shows shulker contents. Hold Shift to preview or Ctrl to pin.");
    entryArray2[352] =
        Map.entry(
            "Скрывает ваш ник, ники друзей/пати и координаты в отображаемом тексте.",
            "Hides player names and coordinates in displayed text.");
    entryArray2[353] =
        Map.entry(
            "Сообщает в чат когда у противника лопается тотем и был ли он зачарован.",
            "Reports enemy totem pops and whether the totem was enchanted.");
    entryArray2[354] =
        Map.entry(
            "Автокликер выбранной кнопкой мыши с настраиваемой скоростью.",
            "Automatically clicks the selected mouse button at a set rate.");
    entryArray2[355] =
        Map.entry(
            "Отладочный модуль: каждый тип настройки с коротким и длинным названием.",
            "Tests each setting type with short and long labels.");
    entryArray2[356] =
        Map.entry(
            "Изменяет время, погоду и атмосферу мира.",
            "Changes the world time, weather and atmosphere.");
    entryArray2[357] =
        Map.entry(
            "Изменяет соотношение сторон проекции мира.",
            "Changes the aspect ratio of the world view.");
    entryArray2[358] =
        Map.entry(
            "Рисует кастомную анимацию разрушения блока.", "Custom block breaking animation.");
    entryArray2[359] =
        Map.entry("Рисует китайскую шляпу-конус на игроках.", "Draws a conical hat on players.");
    entryArray2[360] = Map.entry("Изменяет внешний вид прицела.", "Customizes the crosshair.");
    entryArray2[361] =
        Map.entry(
            "Кастомизация скина: головной убор, крылья и питомец.",
            "Customize headwear, wings and pets.");
    entryArray2[362] =
        Map.entry(
            "Клиентский питомец-компаньон рядом с игроком",
            "A client-side pet companion that follows the player.");
    entryArray2[363] =
        Map.entry("Заменяет модели ванильных мечей.", "Replaces the default sword models.");
    entryArray2[364] =
        Map.entry(
            "Круговое меню эмоций с анимацией модели игрока.",
            "Radial emote menu with player animations.");
    entryArray2[365] =
        Map.entry(
            "Спавнит клиентского фейк-игрока для битья/теста.",
            "Spawns a client-side player for combat testing.");
    entryArray2[366] =
        Map.entry(
            "Размывает удалённые пиксели мира по глубине, создавая эффект тумана.",
            "Blurs distant scenery based on depth to create fog.");
    entryArray2[367] =
        Map.entry(
            "Подсвечивает сущности шейдерным контуром и свечением.",
            "Highlights entities with shader outlines and glow.");
    entryArray2[368] = Map.entry("Окрашивает хитбоксы сущностей.", "Colors entity hitboxes.");
    entryArray2[369] =
        Map.entry(
            "Искажает пространство волной в месте удара.",
            "Creates a distortion wave at the point of impact.");
    entryArray2[370] =
        Map.entry(
            "Меняет цвет игрока при получении урона.",
            "Changes the player color when taking damage.");
    entryArray2[371] =
        Map.entry("Добавляет красивые частицы от ударов.", "Adds particles on hits.");
    entryArray2[372] =
        Map.entry(
            "Показывает урон и лечение видимых игроков.",
            "Shows damage and healing for visible players.");
    entryArray2[373] =
        Map.entry(
            "Подсвечивает фон ячеек для нужных предметов.",
            "Highlights inventory slots containing selected items.");
    entryArray2[374] =
        Map.entry(
            "Добавляет физику падения выброшенным предметам.",
            "Adds falling physics to dropped items.");
    entryArray2[375] =
        Map.entry(
            "Эффект сканирования при убийстве с виньеткой, волной и звуками.",
            "A scanning effect with a vignette, wave and sounds on kills.");
    entryArray2[376] =
        Map.entry(
            "Рисует таблички с именами только над видимыми игроками.",
            "Shows nametags above visible players.");
    entryArray2[377] =
        Map.entry("Скрывает выбранные визуальные эффекты.", "Hides selected visual effects.");
    entryArray2[378] =
        Map.entry(
            "Показывает траекторию и место падения летящих снарядов.",
            "Shows projectile trajectories and landing positions.");
    entryArray2[379] =
        Map.entry(
            "Показывает ванильную табличку с ником над вами (от 3-го лица).",
            "Shows your own nametag in third person.");
    entryArray2[380] =
        Map.entry(
            "Шейдерные руки: стекло (чекбокс) + свечение — Старый (глоу/обводка) или Новый"
                + " (пламя).",
            "Custom hand shaders with glass, glow, outlines and flames.");
    entryArray2[381] =
        Map.entry(
            "Кастомные анимации взмаха от первого лица.", "Custom first-person swing animations.");
    entryArray2[382] =
        Map.entry(
            "Подсвечивает последнюю атакованную цель.", "Highlights the last attacked target.");
    entryArray2[383] =
        Map.entry(
            "Оставляет след за вами (свечение или энергетические осколки).",
            "Leaves a glowing or shard trail behind you.");
    entryArray2[384] =
        Map.entry(
            "Дважды кликните по руке в чате, чтобы перетащить её, и колёсиком измените размер.",
            "Double-click a hand in chat to move it; scroll to resize.");
    entryArray2[385] =
        Map.entry("Рендерит красивые частицы вокруг вас.", "Draws particles around you.");
    STRINGS_BY_STRING = Map.ofEntries(entryArray2);
  }
}
