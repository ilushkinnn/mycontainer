package com.example;

/**
 * Класс Container — простой контейнер, реализованный на основе массива.
 * Поддерживает добавление, получение и удаление элементов.
 *
 * @param <T> тип элементов, которые хранит контейнер
 */
public class Container<T> {
    private Object[] elements;
    private int size;

    /** Конструктор по умолчанию. */
    public Container() {
        elements = new Object[10]; // начальная ёмкость
        size = 0;
    }

    /** Добавить элемент в контейнер. */
    public void add(T item) {
        if (size == elements.length) {
            resize();
        }
        elements[size++] = item;
    }

    /** Получить элемент по индексу. */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Некорректный индекс: " + index);
        }
        return (T) elements[index];
    }

    /** Удалить элемент по индексу. */
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Некорректный индекс: " + index);
        }
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null;
    }

    /** Возвращает количество элементов. */
    public int size() {
        return size;
    }

    /** Увеличивает ёмкость массива. */
    private void resize() {
        Object[] newArr = new Object[elements.length * 2];
        System.arraycopy(elements, 0, newArr, 0, size);
        elements = newArr;
    }
}

