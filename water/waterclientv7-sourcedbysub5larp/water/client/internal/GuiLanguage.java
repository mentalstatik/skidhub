package water.client.internal;

import java.util.Map;
import java.util.Map.Entry;

public final class GuiLanguage {
  private static final Map<String, String> STRINGS_BY_STRING;
  private static final Map<String, String> STRINGS_BY_STRINGMap =
      Map.ofEntries(
          Map.entry("Основное", "General"),
          Map.entry("Настройки", "Settings"),
          Map.entry("Внешний вид", "Appearance"),
          Map.entry("Отображение", "Display"),
          Map.entry("Появление", "Spawn"),
          Map.entry("Движение", "Motion"),
          Map.entry("Стекло", "Glass"),
          Map.entry("Спарки", "Sparks"),
          Map.entry("Цвет", "Color"),
          Map.entry("Цвет 2", "Color 2"),
          Map.entry("Второй цвет", "Second Color"),
          Map.entry("Режим", "Mode"),
          Map.entry("Режим цвета", "Color Mode"),
          Map.entry("Размер", "Size"),
          Map.entry("Скейл", "Scale"),
          Map.entry("Масштаб", "Scale"),
          Map.entry("Скорость", "Speed"),
          Map.entry("Скорость волны", "Wave Speed"),
          Map.entry("Интенсивность", "Intensity"),
          Map.entry("Прозрачность", "Alpha"),
          Map.entry("Длина", "Length"),
          Map.entry("Длина осколков", "Shard Length"),
          Map.entry("Плотность", "Density"),
          Map.entry("Подкрашивание", "Tint"),
          Map.entry("Искривление", "Distortion"),
          Map.entry("Отражение", "Reflection"),
          Map.entry("Высота", "Height"),
          Map.entry("Высота круга", "Circle Height"),
          Map.entry("Яркость", "Brightness"),
          Map.entry("Количество", "Count"),
          Map.entry("Радиус", "Radius"),
          Map.entry("Радиус спавна", "Spawn Radius"),
          Map.entry("Высота спавна", "Spawn Height"),
          Map.entry("Время существования", "Lifetime"),
          Map.entry("Сила движения", "Motion Power"),
          Map.entry("Сила гравитации", "Gravity"),
          Map.entry("Наклон полёта по X", "Flight Tilt X"),
          Map.entry("Наклон полёта по Z", "Flight Tilt Z"),
          Map.entry("При столкновении", "On Collision"),
          Map.entry("Обычный", "Normal"),
          Map.entry("Осколки", "Shards"),
          Map.entry("Линии", "Lines"),
          Map.entry("Оба", "Both"),
          Map.entry("Отскок", "Bounce"),
          Map.entry("Команды", "Commands"),
          Map.entry("Команда", "Command"),
          Map.entry("Кулдаун", "Cooldown"),
          Map.entry("Дуэль", "Duel"),
          Map.entry("Ставка", "Bet"),
          Map.entry("Игра на деньги", "Money Bet"),
          Map.entry("Деньги", "Money"),
          Map.entry("Скорость отправки", "Send Speed"),
          Map.entry("Основной предмет", "Main Item"),
          Map.entry("Доп. предмет", "Extra Item"),
          Map.entry("Первый слот", "First Slot"),
          Map.entry("Второй слот", "Second Slot"),
          Map.entry("Только при ударе", "Only On Hit"),
          Map.entry("Сквозь стены", "Through Walls"),
          Map.entry("Радуга", "Rainbow"),
          Map.entry("Клиент", "Client"),
          Map.entry("Свой", "Custom"),
          Map.entry("Отображать", "Show"),
          Map.entry("Отображать всё", "Show All"),
          Map.entry("Анимация", "Animation"),
          Map.entry("Плавная", "Smooth"),
          Map.entry("Скользящая", "Sliding"),
          Map.entry("Каскад", "Cascade"),
          Map.entry("Нет", "None"),
          Map.entry("Авто", "Auto"),
          Map.entry("Шрифт", "Font"),
          Map.entry("Избранное", "Favorite"),
          Map.entry("Тип", "Type"),
          Map.entry("Стиль", "Style"),
          Map.entry("Сила", "Power"),
          Map.entry("Дальность", "Distance"),
          Map.entry("Дистанция", "Distance"),
          Map.entry("Задержка", "Delay"),
          Map.entry("Громкость", "Volume"),
          Map.entry("Звук", "Sound"),
          Map.entry("Игроки", "Players"),
          Map.entry("Игрок", "Player"),
          Map.entry("Мобы", "Mobs"),
          Map.entry("Предметы", "Items"),
          Map.entry("Предмет", "Item"),
          Map.entry("Блоки", "Blocks"),
          Map.entry("Блок", "Block"),
          Map.entry("Броня", "Armor"),
          Map.entry("Оружие", "Weapon"),
          Map.entry("Рука", "Hand"),
          Map.entry("Левая", "Left"),
          Map.entry("Правая", "Right"),
          Map.entry("Прыжок", "Jump"),
          Map.entry("Удар", "Hit"),
          Map.entry("Прицел", "Crosshair"),
          Map.entry("Туман", "Fog"),
          Map.entry("Дождь", "Rain"),
          Map.entry("Гроза", "Thunder"),
          Map.entry("Погода", "Weather"),
          Map.entry("День", "Day"),
          Map.entry("Ночь", "Night"),
          Map.entry("Время", "Time"),
          Map.entry("Мир", "World"),
          Map.entry("Небо", "Sky"),
          Map.entry("Земля", "Ground"),
          Map.entry("Тени", "Shadows"),
          Map.entry("Свечение", "Glow"),
          Map.entry("Подсветка", "Highlight"),
          Map.entry("Обводка", "Outline"),
          Map.entry("Толщина", "Thickness"),
          Map.entry("Заполнение", "Fill"),
          Map.entry("Фон", "Background"),
          Map.entry("Текст", "Text"),
          Map.entry("Имя", "Name"),
          Map.entry("Здоровье", "Health"),
          Map.entry("Пинг", "Ping"),
          Map.entry("Сердца", "Hearts"),
          Map.entry("Тотем", "Totem"),
          Map.entry("Тотемы", "Totems"),
          Map.entry("Кристалл", "Crystal"),
          Map.entry("Кристаллы", "Crystals"),
          Map.entry("Якорь", "Anchor"),
          Map.entry("Шар", "Sphere"),
          Map.entry("Сфера", "Sphere"),
          Map.entry("Аукцион", "Auction"),
          Map.entry("Запрос", "Request"),
          Map.entry("Сообщение", "Message"),
          Map.entry("Чат", "Chat"),
          Map.entry("Включено", "Enabled"),
          Map.entry("Выключено", "Disabled"),
          Map.entry("Всегда", "Always"),
          Map.entry("Никогда", "Never"),
          Map.entry("Только", "Only"),
          Map.entry("Через", "Through"),
          Map.entry("Стены", "Walls"),
          Map.entry("Слоты", "Slots"),
          Map.entry("Слот", "Slot"));

  private GuiLanguage() {}

  public static String computeString(String text) {
    if (text != null && !text.isEmpty()) {
      String text2 = GuiTranslations.STRINGS_BY_STRING.get(text);
      if (text2 == null) {
        text2 = STRINGS_BY_STRING.get(text);
      }
      if (text2 == null) {
        text2 = STRINGS_BY_STRINGMap.get(text);
      }
      return text2 != null ? text2 : matchesString(text);
    } else {
      return "";
    }
  }

  public static String matchesString(String text) {
    if (text != null && !text.isEmpty()) {
      text =
          text.replace("WaterClientRuntime", "WaterClient").replace("WATERCLIENT", "WATERCLIENT");
      String text2 = STRINGS_BY_STRING.get(text);
      if (text2 != null) {
        return text2;
      }
      if (!matchesStringWithString(text)) {
        return text;
      }
      String text4 = computeStringForSTRINGS_BY_STRINGMap(text);
      if (!text4.equals(text) && !matchesStringWithString(text4)) {
        return text4;
      }
      String text6 = getAppendWithString(text);
      return getAppend(text6);
    } else {
      return text == null ? "" : text;
    }
  }

  public static boolean matchesStringWithString(String text) {
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      if (character >= 1024 && character <= 1279) {
        return true;
      }
    }
    return false;
  }

  private static String computeStringForSTRINGS_BY_STRINGMap(String text) {
    String text2 = text;
    for (Entry entry : STRINGS_BY_STRINGMap.entrySet()) {
      text2 = text2.replace((CharSequence) entry.getKey(), (CharSequence) entry.getValue());
    }
    return text2;
  }

  private static String getAppend(String text) {
    String text2 = text.replace('_', ' ').replaceAll("\\s+", " ").trim();
    if (text2.isEmpty()) {
      return "";
    }
    StringBuilder builder = new StringBuilder(text2.length());
    boolean flag = true;
    for (int index = 0; index < text2.length(); index++) {
      char character = text2.charAt(index);
      if (Character.isLetter(character)) {
        builder.append(flag ? Character.toUpperCase(character) : character);
        flag = false;
      } else {
        builder.append(character);
        flag = character == ' ' || character == '-' || character == '/';
      }
    }
    return builder.toString();
  }

  private static String getAppendWithString(String text) {
    StringBuilder builder = new StringBuilder(text.length());
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      builder.append(computeString(character));
    }
    return builder.toString();
  }

  private static String computeString(char character) {
    String text;
    switch (character) {
      case 'Ё':
      case 'Е':
      case 'е':
      case 'ё':
        text = "e";
        break;
      case 'Ђ':
      case 'Ѓ':
      case 'Є':
      case 'Ѕ':
      case 'І':
      case 'Ї':
      case 'Ј':
      case 'Љ':
      case 'Њ':
      case 'Ћ':
      case 'Ќ':
      case 'Ѝ':
      case 'Ў':
      case 'Џ':
      case 'ѐ':
      default:
        text = String.valueOf(character);
        break;
      case 'А':
      case 'а':
        text = "a";
        break;
      case 'Б':
      case 'б':
        text = "b";
        break;
      case 'В':
      case 'в':
        text = "v";
        break;
      case 'Г':
      case 'г':
        text = "g";
        break;
      case 'Д':
      case 'д':
        text = "d";
        break;
      case 'Ж':
      case 'ж':
        text = "zh";
        break;
      case 'З':
      case 'з':
        text = "z";
        break;
      case 'И':
      case 'и':
        text = "i";
        break;
      case 'Й':
      case 'й':
        text = "y";
        break;
      case 'К':
      case 'к':
        text = "k";
        break;
      case 'Л':
      case 'л':
        text = "l";
        break;
      case 'М':
      case 'м':
        text = "m";
        break;
      case 'Н':
      case 'н':
        text = "n";
        break;
      case 'О':
      case 'о':
        text = "o";
        break;
      case 'П':
      case 'п':
        text = "p";
        break;
      case 'Р':
      case 'р':
        text = "r";
        break;
      case 'С':
      case 'с':
        text = "s";
        break;
      case 'Т':
      case 'т':
        text = "t";
        break;
      case 'У':
      case 'у':
        text = "u";
        break;
      case 'Ф':
      case 'ф':
        text = "f";
        break;
      case 'Х':
      case 'х':
        text = "h";
        break;
      case 'Ц':
      case 'ц':
        text = "ts";
        break;
      case 'Ч':
      case 'ч':
        text = "ch";
        break;
      case 'Ш':
      case 'ш':
        text = "sh";
        break;
      case 'Щ':
      case 'щ':
        text = "sch";
        break;
      case 'Ъ':
      case 'Ь':
      case 'ъ':
      case 'ь':
        text = "";
        break;
      case 'Ы':
      case 'ы':
        text = "y";
        break;
      case 'Э':
      case 'э':
        text = "e";
        break;
      case 'Ю':
      case 'ю':
        text = "yu";
        break;
      case 'Я':
      case 'я':
        text = "ya";
    }
    return text;
  }

  static {
    Entry[] entryArray;
    Entry[] entryArray2 = entryArray = new Entry[50];
    entryArray[0] = Map.entry("Не выбрано", "Not selected");
    entryArray2[1] = Map.entry("Откройте категорию чтобы начать", "Open a category to start");
    entryArray2[2] = Map.entry("Ничего не найдено", "Nothing found");
    entryArray2[3] = Map.entry("Поиск...", "Search...");
    entryArray2[4] = Map.entry("Бинд", "Bind");
    entryArray2[5] = Map.entry("Обычный", "Normal");
    entryArray2[6] = Map.entry("Редактор прицела", "Crosshair Editor");
    entryArray2[7] = Map.entry("События", "Events");
    entryArray2[8] = Map.entry("Шахты", "Mines");
    entryArray2[9] = Map.entry("Идёт", "Running");
    entryArray2[10] = Map.entry("Обновляется", "Updating");
    entryArray2[11] = Map.entry("Редких шахт сейчас нет", "No rare mines right now");
    entryArray2[12] = Map.entry("Событий пока нет", "No events right now");
    entryArray2[13] = Map.entry("Нет связи с ВДС", "No server connection");
    entryArray2[14] = Map.entry("Ошибка", "Error");
    entryArray2[15] = Map.entry("Клиентская", "Client");
    entryArray2[16] = Map.entry("Голубо-розовая", "Blue Pink");
    entryArray2[17] = Map.entry("Сине-зелёная", "Blue Green");
    entryArray2[18] = Map.entry("Тёмно-синяя", "Dark Blue");
    entryArray2[19] = Map.entry("Чёрно-белая", "Black White");
    entryArray2[20] = Map.entry("Водяная", "Water");
    entryArray2[21] = Map.entry("Фиолетовая", "Violet");
    entryArray2[22] = Map.entry("Лавандовая", "Lilac");
    entryArray2[23] = Map.entry("Рассветная", "Sunrise");
    entryArray2[24] = Map.entry("Закатная", "Sunset");
    entryArray2[25] = Map.entry("Весенняя", "Spring");
    entryArray2[26] = Map.entry("Летняя", "Summer");
    entryArray2[27] = Map.entry("Зимняя", "Winter");
    entryArray2[28] = Map.entry("Полуночная", "Midnight");
    entryArray2[29] = Map.entry("Хэллоуинская", "Halloween");
    entryArray2[30] = Map.entry("Новогодняя", "New Year");
    entryArray2[31] = Map.entry("Влюблённая", "Valentine");
    entryArray2[32] = Map.entry("Огненная", "Fire");
    entryArray2[33] = Map.entry("Земляная", "Earth");
    entryArray2[34] = Map.entry("Ледяная", "Ice");
    entryArray2[35] = Map.entry("Лесная", "Forest");
    entryArray2[36] = Map.entry("Космическая", "Galaxy");
    entryArray2[37] = Map.entry("Пустынная", "Desert");
    entryArray2[38] = Map.entry("Золотая", "Gold");
    entryArray2[39] = Map.entry("Изумрудная", "Emerald");
    entryArray2[40] = Map.entry("Коралловая", "Coral");
    entryArray2[41] = Map.entry("Мятная", "Mint");
    entryArray2[42] = Map.entry("Пастельная", "Pastel");
    entryArray2[43] = Map.entry("Бирюзовая", "Teal");
    entryArray2[44] = Map.entry("Кровавая", "Bloody");
    entryArray2[45] = Map.entry("Неоновая", "Neon");
    entryArray2[46] = Map.entry("Осенняя", "Autumn");
    entryArray2[47] = Map.entry("Рождественская", "Christmas");
    entryArray2[48] = Map.entry("Неоновая революция", "Neon Revolution");
    entryArray2[49] = Map.entry("Арбузная", "Watermelon");
    STRINGS_BY_STRING = Map.ofEntries(entryArray2);
  }
}
