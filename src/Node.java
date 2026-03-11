/**
 * Класс узла кольцевого двунаправленного списка
 *
 * @param <T> тип данных
 */
public class Node<T> {
  T data;
  Node<T> next;
  Node<T> prev;

  /**
   * Конструктор узла
   */
  public Node(T data) {
    this.data = data;
  }
}
