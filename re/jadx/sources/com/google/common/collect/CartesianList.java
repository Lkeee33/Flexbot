package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes12.dex */
public final class CartesianList<E> extends AbstractList<List<E>> implements RandomAccess {
    public final transient ImmutableList<List<E>> axes;
    public final transient int[] axesSizeProduct;

    public CartesianList(ImmutableList<List<E>> immutableList) {
        this.axes = immutableList;
        int[] iArr = new int[immutableList.size() + 1];
        iArr[immutableList.size()] = 1;
        try {
            for (int size = immutableList.size() - 1; size >= 0; size--) {
                iArr[size] = IntMath.checkedMultiply(iArr[size + 1], immutableList.get(size).size());
            }
            this.axesSizeProduct = iArr;
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
        }
    }

    public static int access$100(CartesianList cartesianList, int i2, int i3) {
        return (i2 / cartesianList.axesSizeProduct[i3 + 1]) % cartesianList.axes.get(i3).size();
    }

    public static <E> List<List<E>> create(List<? extends List<? extends E>> list) {
        ImmutableList.Builder builder = new ImmutableList.Builder(list.size());
        Iterator<? extends List<? extends E>> it = list.iterator();
        while (it.hasNext()) {
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) it.next());
            if (immutableListCopyOf.isEmpty()) {
                return ImmutableList.of();
            }
            builder.m20649add((Object) immutableListCopyOf);
        }
        return new CartesianList(builder.build());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = list.size();
        ImmutableList<List<E>> immutableList = this.axes;
        if (size != immutableList.size()) {
            return false;
        }
        Iterator<E> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (!immutableList.get(i2).contains(it.next())) {
                return false;
            }
            i2++;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(final int i2) {
        Preconditions.checkElementIndex(i2, this.axesSizeProduct[0]);
        return new ImmutableList<Object>(this) { // from class: com.google.common.collect.CartesianList.1
            public final /* synthetic */ CartesianList this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.List
            public final Object get(int i3) {
                Preconditions.checkElementIndex(i3, size());
                int i4 = i2;
                CartesianList cartesianList = this.this$0;
                return ((List) cartesianList.axes.get(i3)).get(CartesianList.access$100(cartesianList, i4, i3));
            }

            @Override // com.google.common.collect.ImmutableCollection
            public final boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return this.this$0.axes.size();
            }
        };
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof List)) {
            return -1;
        }
        List list = (List) obj;
        int size = list.size();
        ImmutableList<List<E>> immutableList = this.axes;
        if (size != immutableList.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i2 = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iIndexOf = immutableList.get(iNextIndex).indexOf(listIterator.next());
            if (iIndexOf == -1) {
                return -1;
            }
            i2 += iIndexOf * this.axesSizeProduct[iNextIndex + 1];
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof List)) {
            return -1;
        }
        List list = (List) obj;
        int size = list.size();
        ImmutableList<List<E>> immutableList = this.axes;
        if (size != immutableList.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i2 = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iLastIndexOf = immutableList.get(iNextIndex).lastIndexOf(listIterator.next());
            if (iLastIndexOf == -1) {
                return -1;
            }
            i2 += iLastIndexOf * this.axesSizeProduct[iNextIndex + 1];
        }
        return i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.axesSizeProduct[0];
    }
}
