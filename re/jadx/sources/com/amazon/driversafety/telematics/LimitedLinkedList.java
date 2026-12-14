package com.amazon.driversafety.telematics;

import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LimitedLinkedList.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0096\u0080\b¢\u0006\u0002\u0010\nJ\r\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/driversafety/telematics/LimitedLinkedList;", "E", "Ljava/util/LinkedList;", "limit", "", "<init>", "(I)V", "add", "", "element", "(Ljava/lang/Object;)Z", "getSecondToLastOrNull", "()Ljava/lang/Object;", "suffix", "", "maxLength", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LimitedLinkedList<E> extends LinkedList<E> {
    private final int limit;

    public LimitedLinkedList(int i2) {
        this.limit = i2;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(E element) {
        while (size() + 1 > this.limit) {
            remove();
        }
        return super.add(element);
    }

    public final E getSecondToLastOrNull() {
        if (size() > 1) {
            return get(size() - 2);
        }
        return null;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i2) {
        return (E) removeAt(i2);
    }

    public /* bridge */ Object removeAt(int i2) {
        return super.remove(i2);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public final List<E> suffix(int maxLength) {
        if (isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (size() < maxLength) {
            List<E> listSubList = subList(0, size());
            Intrinsics.checkNotNull(listSubList);
            return listSubList;
        }
        List<E> listSubList2 = subList(size() - 5, size());
        Intrinsics.checkNotNull(listSubList2);
        return listSubList2;
    }
}
