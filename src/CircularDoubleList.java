public class CircularDoubleList<T> {
  private Node<T> head;
  private Node<T> tail;
  private Node<T> current;

  /**
   * Проверка пуст ли список
   */
  public boolean isEmpty() {
    return head == null;
  }

  /**
   * Установить указатель в начало
   */
  public void setToStart() throws EmptyListException {

    if (isEmpty()) {
      throw new EmptyListException("Список пуст");
    }
    current = head;
  }

  /**
   * Установить указатель в конец
   */
  public void setToEnd() throws EmptyListException {

    if (isEmpty()) {
      throw new EmptyListException("Список пуст");
    }
    current = tail;
  }

  /**
   * Добавить элемент после указателя
   */
  public void addAfterCurrent(T value) {

    Node<T> newNode = new Node<>(value);

    // если список пуст
    if (isEmpty()) {

      head = newNode;
      tail = newNode;
      current = newNode;

      // создаём кольцевую связь
      newNode.next = newNode;
      newNode.prev = newNode;

      return;
    }

    // следующий элемент после current
    Node<T> nextNode = current.next;

    // связываем новый узел
    newNode.next = nextNode;
    newNode.prev = current;

    // меняем связи соседей
    current.next = newNode;
    nextNode.prev = newNode;

    // если добавили после хвоста
    if (current == tail) {
      tail = newNode;
    }
  }

  /**
   * Добавить элемент до указателя
   */
  /**
   * Добавить элемент перед текущим.
   *
   * @param value значение элемента
   */
  public void addBeforeCurrent(T value) {

    Node<T> newNode = new Node<>(value);

    if (isEmpty()) {

      head = newNode;
      tail = newNode;
      current = newNode;

      newNode.next = newNode;
      newNode.prev = newNode;

      return;
    }

    Node<T> prevNode = current.prev;

    newNode.next = current;
    newNode.prev = prevNode;

    prevNode.next = newNode;
    current.prev = newNode;

    if (current == head) {
      head = newNode;
    }
  }

  /**
   * Удалить элемент после указателя
   */
  public void removeAfterCurrent() throws EmptyListException {

    if (isEmpty()) {
      throw new EmptyListException("Список пуст");
    }

    Node<T> nodeToRemove = current.next;

    // если один элемент
    if (nodeToRemove == current) {
      head = null;
      tail = null;
      current = null;
      return;
    }

    current.next = nodeToRemove.next;
    nodeToRemove.next.prev = current;

    // если удаляем голову
    if (nodeToRemove == head) {
      head = nodeToRemove.next;
    }

    // если удаляем хвост
    if (nodeToRemove == tail) {
      tail = current;
    }
  }

  /**
   * Удалить элемент до указателя
   */
  public void removeBeforeCurrent() throws EmptyListException {
    if (isEmpty()) {
      throw new EmptyListException("Список пуст");
    }

    Node<T> nodeToDelete = current.prev;

    if (nodeToDelete == current) {
      head = null;
      tail = null;
      current = null;
      return;
    }

    Node<T> prevNode = nodeToDelete.prev;

    prevNode.next = current;
    current.prev = prevNode;

    if (nodeToDelete == head) {
      head = current;
    }
  }

  /**
   * Перемещение указателя вправо
   */
  public void moveCurrentRight() throws EmptyListException {
    if (isEmpty()) {
      throw new EmptyListException("Список пуст");
    }
    current = current.next;
  }

  /**
   * Перемещение указателя влево
   */
  public void moveCurrentLeft() throws EmptyListException {
    if (isEmpty()) {
      throw new EmptyListException("Список пуст");
    }
    current = current.prev;
  }

  /**
   * Обменять значения элементов до и после current.
   */
  public void swapNeighbors() throws EmptyListException {

    if (isEmpty()) {
      throw new EmptyListException("Список пуст");
    }

    // если ровно два элемента
    if (head.next == tail && tail.next == head) {

      T temp = head.data;
      head.data = tail.data;
      tail.data = temp;

      return;
    }

    Node<T> left = current.prev;
    Node<T> right = current.next;

    T temp = left.data;
    left.data = right.data;
    right.data = temp;
  }

  /**
   * Вывести список на экран.
   */
  public void print() {

    if (isEmpty()) {
      System.out.println("Список пуст");
      return;
    }

    Node<T> temp = head;

    do {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    while (temp != head);

    System.out.println();
  }
}
