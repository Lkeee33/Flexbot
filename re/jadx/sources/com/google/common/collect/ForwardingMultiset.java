package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ForwardingMultiset<E> extends ForwardingCollection<E> implements Multiset<E> {
    @Override // com.google.common.collect.Multiset
    public int add(int i2, Object obj) {
        return delegate().add(i2, obj);
    }

    @Override // com.google.common.collect.Multiset
    public final int count(Object obj) {
        return delegate().count(obj);
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public abstract Multiset<E> delegate();

    @Override // com.google.common.collect.Multiset
    public Set<E> elementSet() {
        return delegate().elementSet();
    }

    @Override // com.google.common.collect.Multiset
    public Set<Multiset.Entry<E>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.Multiset
    public int remove(int i2, Object obj) {
        return delegate().remove(i2, obj);
    }

    @Override // com.google.common.collect.Multiset
    public int setCount(int i2, Object obj) {
        return delegate().setCount(i2, obj);
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: setCount */
    public boolean mo20638setCount(int i2, Object obj) {
        return delegate().mo20638setCount(i2, obj);
    }
}
