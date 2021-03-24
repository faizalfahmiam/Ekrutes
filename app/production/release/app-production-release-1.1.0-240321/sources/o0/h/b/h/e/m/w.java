package o0.h.b.h.e.m;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class w<E> implements List<E>, RandomAccess {
    public final List<E> f;

    public w(List<E> list) {
        this.f = Collections.unmodifiableList(list);
    }

    @Override // java.util.List
    public void add(int i, E e) {
        this.f.add(i, e);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e) {
        return this.f.add(e);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        return this.f.addAll(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.f.addAll(collection);
    }

    public void clear() {
        this.f.clear();
    }

    public boolean contains(Object obj) {
        return this.f.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f.containsAll(collection);
    }

    public boolean equals(Object obj) {
        return this.f.equals(obj);
    }

    @Override // java.util.List
    public E get(int i) {
        return this.f.get(i);
    }

    public int hashCode() {
        return this.f.hashCode();
    }

    public int indexOf(Object obj) {
        return this.f.indexOf(obj);
    }

    public boolean isEmpty() {
        return this.f.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f.iterator();
    }

    public int lastIndexOf(Object obj) {
        return this.f.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return this.f.listIterator();
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return this.f.listIterator(i);
    }

    @Override // java.util.List
    public E remove(int i) {
        return this.f.remove(i);
    }

    @Override // java.util.List
    public boolean remove(Object obj) {
        return this.f.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f.retainAll(collection);
    }

    @Override // java.util.List
    public E set(int i, E e) {
        return this.f.set(i, e);
    }

    public int size() {
        return this.f.size();
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return this.f.subList(i, i2);
    }

    public Object[] toArray() {
        return this.f.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f.toArray(tArr);
    }
}
