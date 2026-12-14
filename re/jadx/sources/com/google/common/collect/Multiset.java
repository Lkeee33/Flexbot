package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public interface Multiset<E> extends Collection<E> {

    public interface Entry<E> {
        int getCount();

        E getElement();
    }

    int add(int i2, Object obj);

    int count(Object obj);

    Set<E> elementSet();

    Set<Entry<E>> entrySet();

    boolean equals(Object obj);

    int hashCode();

    int remove(int i2, Object obj);

    int setCount(int i2, Object obj);

    /* JADX INFO: renamed from: setCount */
    boolean mo20638setCount(int i2, Object obj);
}
