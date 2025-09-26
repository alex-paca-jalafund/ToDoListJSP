package com.todoList.Repository;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.*;


public class GenericMemoryRepository<T,ID> implements Repository<T,ID>{

    private final List<T> list = new ArrayList<>();

    @Override
    public void addItem(T item) {
        list.add(item);
    }

    @Override
    public List<T> getAllItems() {
        return list;
    }

    @Override
    public T getById(ID id) {
        return (T) list.stream().filter(item -> Objects.equals(extractId(item), id)).findFirst().orElse(null);
    }

    @Override
    public void updateItem(T item) {
        ID id = extractId(item);
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(extractId(list.get(i)), id)) {
                list.set(i, item);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new NullPointerException();
        }
    }

    @Override
    public void deleteItem(ID id) {
        try{
            list.remove(getById(id));
        }catch (NullPointerException e){
            throw new NullPointerException();
        }
    }

    public ID extractId(T item) {
        try {
            Method method = item.getClass().getMethod("getId");
            Object idValue = method.invoke(item);
            return (ID) idValue;
        } catch (NoSuchMethodException | IllegalAccessException | java.lang.reflect.InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

}
