import java.util.*;

/**
 * Колекція на основі однозв'язного списку яка реалізує інтерфейс List<Car>
 * 
 */
public class Lab6_list implements List<Car> {

    private static class Node {
        Car value;
        Node next;

        Node(Car value) {
            this.value = value;
        }
    }

    private Node head;

    private int size;

    /**
     * Порожній конструктор
     */
    public Lab6_list() {
    }

    public Lab6_list(Car car) {
        add(car);
    }

    public Lab6_list(Collection<? extends Car> cars) {
        addAll(cars);
    }

    /**
     * Повертає кількість елементів у колекції
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Перевіряє чи колекція порожна
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean add(Car car) {
        Node newNode = new Node(car);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
        return true;
    }

    @Override
    public Car get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;
        int i = 0;

        while (i < index) {
            current = current.next;
            i++;
        }

        return current.value;
    }

    /**
     * Повертає ітератор для обходу колекції
     */
    @Override
    public Iterator<Car> iterator() {
        return new Iterator<Car>() {
            Node current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Car next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }

                Car value = current.value;
                current = current.next;

                return value;
            }
        };
    }

    /**
     * Очистка колекції
     */
    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * Перевіряє наявність елемента у колекції
     */
    @Override
    public boolean contains(Object o) {
        for (Car car : this) {
            if (Objects.equals(car, o)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Додає всі елементи з іншої колекції
     */
    @Override
    public boolean addAll(Collection<? extends Car> collection) {
        boolean modified = false;

        for (Car c : collection) {
            modified |= add(c);
        }

        return modified;
    }

    /**
     * Перевіряє чи всі елементи колекції містяться у цій колекції
     */
    @Override
    public boolean containsAll(Collection<?> collection) {
        for (Object o : collection) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Видаляє перше входження об’єкта
     */
    @Override
    public boolean remove(Object o) {
        Node previous = null;
        Node current = head;

        while (current != null) {
            if (Objects.equals(current.value, o)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    /**
     * Видаляє елемент за індексом
     */
    @Override
    public Car remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node previous = null;
        Node current = head;
        int i = 0;

        while (i < index) {
            previous = current;
            current = current.next;
            i++;
        }

        if (previous == null) {
            head = current.next;
        } else {
            previous.next = current.next;
        }

        size--;
        return current.value;
    }

    /**
     * Видаляє всі елементи які містяться у переданій колекції
     */
    @Override
    public boolean removeAll(Collection<?> c) {
        boolean changed = false;

        for (Object o : c) {
            while (remove(o)) {
                changed = true;
            }
        }

        return changed;
    }

    /**
     * Залишає лише елементи кі містяться у переданій колекції
     */
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;

        Node previous = null;
        Node current = head;

        while (current != null) {
            if (!c.contains(current.value)) {

                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                changed = true;

                current = (previous == null) ? head : previous.next;
            } else {
                previous = current;
                current = current.next;
            }
        }

        return changed;
    }

    /**
     * Повертає індекс першого входження елемента
     */
    @Override
    public int indexOf(Object o) {
        int index = 0;

        for (Car car : this) {
            if (Objects.equals(car, o)) {
                return index;
            }
            index++;
        }

        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        throw new UnsupportedOperationException("lastIndexOf is not supported");
    }

    /**
     * Повертає масив елементів
     */
    @Override
    public Object[] toArray() {
        Object[] array = new Object[size];
        int i = 0;

        for (Car car : this) {
            array[i++] = car;
        }

        return array;
    }

    @Override
    public <T> T[] toArray(T[] a) {
        throw new UnsupportedOperationException("toArray(T[]) is not supported");
    }

    @Override
    public void add(int index, Car element) {
        throw new UnsupportedOperationException("add(index, element) is not supported");
    }

    @Override
    public boolean addAll(int index, Collection<? extends Car> c) {
        throw new UnsupportedOperationException("addAll(index, c) is not supported");
    }

    @Override
    public Car set(int index, Car element) {
        throw new UnsupportedOperationException("set is not supported");
    }

    @Override
    public ListIterator<Car> listIterator() {
        throw new UnsupportedOperationException("listIterator is not supported");
    }

    @Override
    public ListIterator<Car> listIterator(int index) {
        throw new UnsupportedOperationException("listIterator(index) is not supported");
    }

    @Override
    public List<Car> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("subList is not supported");
    }
}
