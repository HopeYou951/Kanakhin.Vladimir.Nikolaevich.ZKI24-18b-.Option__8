import java.util.Scanner;
import java.util.function.Supplier;

/**
 * Демонстрационная программа работы с кольцевым двусвязным списком.
 * <p>
 * Программа позволяет пользователю выбирать тип данных (int или String)
 * и выполнять все основные операции с кольцевым двусвязным списком
 * через интерактивное меню.
 * </p>
 */

public class Main {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.println("Выберите тип данных:");
    System.out.println("1 - int");
    System.out.println("2 - String");

    int type;
    while(true) {
      if (scanner.hasNextInt()) {
        type = scanner.nextInt();
        scanner.nextLine();
        break;
      } else {
        System.out.println("Ошибка: введите число от 1 до 2");
        scanner.nextLine(); // пропускаем неверный ввод
      }
    }


    switch (type) {
      case 1 -> runList(scanner, "Введите число: ", scanner::nextInt);
      case 2 -> runList(scanner, "Введите строку: ", scanner::nextLine);
      default -> System.out.println("Неверный выбор типа данных");
    }
    scanner.close();
  }

  /**
   * Универсальный метод работы со списком любого типа.
   * <p>
   * Меню позволяет пользователю выполнять операции:
   * проверка пустоты, установка указателя, добавление/удаление элементов,
   * перемещение указателя, обмен значений соседних элементов и вывод списка.
   * </p>
   *
   * @param scanner       объект Scanner для ввода с клавиатуры
   * @param inputPrompt        текст подсказки для ввода нового элемента
   * @param inputSupplier функциональный интерфейс, возвращающий элемент типа T
   * @param <T>           тип элементов списка
   */
  private static <T> void runList(Scanner scanner, String inputPrompt, Supplier<T> inputSupplier) {
    CircularDoubleList<T> list = new CircularDoubleList<>();
    boolean run = true;

    while (run) {

      printMenu();
      int choise = 0;
      if (scanner.hasNextInt()) {
        choise = scanner.nextInt();
        scanner.nextLine();
      }

      try {
        switch (choise) {
          case 1 -> {
            System.out.println(list.isEmpty() ? "Список пуст" : "Список не пуст");
          }
          case 2 -> {
            if (list.isEmpty()) {
              System.out.println("Список пуст! Невозможно установить указатель в начало.");
            } else {
              list.setToStart();
              System.out.println("Указатель установлен в начало");
            }
          }
          case 3 -> {
            if (list.isEmpty()) {
              System.out.println("Список пуст! Невозможно установить указатель в конец.");
            } else {
              list.setToEnd();
              System.out.println("Указатель установлен в конец");
            }
          }
          case 4 -> {
            System.out.println(inputPrompt);
            list.addAfterCurrent(inputSupplier.get());
            throw new EmptyListException("Ошибка ввода");
          }
          case 5 -> {
            System.out.println(inputPrompt);
            list.addBeforeCurrent(inputSupplier.get());
          }
          case 6 -> {
            if (list.isEmpty()) {
              System.out.println("Список пуст! Невозможно удалить элемент после указателя.");
            } else {
              list.removeAfterCurrent();
            }
          }
          case 7 -> {
            if (list.isEmpty()) {
              System.out.println("Список пуст! Невозможно удалить элемент до указателя.");
            } else {
              list.removeBeforeCurrent();
            }
          }
          case 8 -> {
            if (list.isEmpty()) {
              System.out.println("Список пуст! Невозможно переместить указатель вправо.");
            } else {
              list.moveCurrentRight();
            }
          }
          case 9 -> {
            if (list.isEmpty()) {
              System.out.println("Список пуст! Невозможно переместить указатель влево.");
            } else {
              list.moveCurrentLeft();
            }
          }
          case 10 -> {
            // если список пуст
            if (list.isEmpty()) {
              System.out.println("Список пуст");
            } else {
              // если список не пуст, просто выводим его методом print()
              list.swapNeighbors();
              list.print();
            }
          }
          case 11 -> list.print();
          case 12 -> run = false;
          default -> System.out.println("Неверный пункт меню.");
        }
      } catch (EmptyListException e) {
        System.out.println("Ошибка: " + e.getMessage());
        throw new RuntimeException(e);
      }
    }
  }
  /**
   * Функциональный интерфейс для получения нового элемента списка.
   * <p>
   * Используется для передачи метода ввода элементов в универсальный метод runList.
   * </p>
   *
   * @param <T> тип элемента, который возвращает get()
   */
  @FunctionalInterface
  interface InputProvider<T> {
    /**
     * Получает новый элемент списка.
     *
     * @return элемент типа T
     */
    T get();
  }

  /**
   * Печатает меню действий, доступных пользователю для работы со списком.
   */
    private static void printMenu() {
      System.out.println("\n=== МЕНЮ ===");
      System.out.println("1 Проверить, пуст ли список");
      System.out.println("2 Установить указатель в начало");
      System.out.println("3 Установить указатель в конец");
      System.out.println("4 Добавить элемент после указателя");
      System.out.println("5 Добавить элемент до указателя");
      System.out.println("6 Удалить элемент после указателя");
      System.out.println("7 Удалить элемент до указателя");
      System.out.println("8 Переместить указатель вправо");
      System.out.println("9 Переместить указатель влево");
      System.out.println("10 Обменять значения соседних элементов");
      System.out.println("11 Вывести список");
      System.out.println("12 Выход");
    }
  }