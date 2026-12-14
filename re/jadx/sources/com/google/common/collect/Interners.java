package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes12.dex */
public final class Interners {

    public static class InternerBuilder {
        public final MapMaker mapMaker;

        private InternerBuilder() {
            this.mapMaker = new MapMaker();
        }

        public /* synthetic */ InternerBuilder(int i2) {
            this();
        }
    }

    public static class InternerFunction<E> implements Function<E, E> {
        public final Interner<E> interner;

        public InternerFunction(Interner<E> interner) {
            this.interner = interner;
        }

        @Override // com.google.common.base.Function
        public final E apply(E e2) {
            return this.interner.intern(e2);
        }

        @Override // com.google.common.base.Function
        public final boolean equals(Object obj) {
            if (obj instanceof InternerFunction) {
                return this.interner.equals(((InternerFunction) obj).interner);
            }
            return false;
        }

        public final int hashCode() {
            return this.interner.hashCode();
        }
    }

    public static final class InternerImpl<E> implements Interner<E> {
        public final MapMakerInternalMap<E, MapMaker.Dummy, ?, ?> map;

        public InternerImpl(MapMaker mapMaker) {
            Equivalence<Object> equivalenceEquals = Equivalence.equals();
            Equivalence<Object> equivalence = mapMaker.keyEquivalence;
            Preconditions.checkState(equivalence == null, "key equivalence was already set to %s", equivalence);
            mapMaker.keyEquivalence = (Equivalence) Preconditions.checkNotNull(equivalenceEquals);
            mapMaker.useCustomMap = true;
            this.map = MapMakerInternalMap.createWithDummyValues(mapMaker);
        }

        @Override // com.google.common.collect.Interner
        public final E intern(E e2) {
            MapMakerInternalMap<E, MapMaker.Dummy, ?, ?> mapMakerInternalMap;
            MapMakerInternalMap.InternalEntry entry;
            E e3;
            do {
                mapMakerInternalMap = this.map;
                if (e2 == null) {
                    mapMakerInternalMap.getClass();
                    entry = null;
                } else {
                    int iHash = mapMakerInternalMap.hash(e2);
                    entry = mapMakerInternalMap.segmentFor(iHash).getEntry(iHash, e2);
                }
                if (entry != null && (e3 = (E) entry.getKey()) != null) {
                    return e3;
                }
            } while (mapMakerInternalMap.putIfAbsent(e2, MapMaker.Dummy.VALUE) != null);
            return e2;
        }
    }

    private Interners() {
    }

    public static <E> Function<E, E> asFunction(Interner<E> interner) {
        return new InternerFunction((Interner) Preconditions.checkNotNull(interner));
    }

    public static InternerBuilder newBuilder() {
        return new InternerBuilder(0);
    }

    public static <E> Interner<E> newStrongInterner() {
        InternerBuilder internerBuilderNewBuilder = newBuilder();
        internerBuilderNewBuilder.getClass();
        return new InternerImpl(internerBuilderNewBuilder.mapMaker);
    }

    public static <E> Interner<E> newWeakInterner() {
        InternerBuilder internerBuilderNewBuilder = newBuilder();
        internerBuilderNewBuilder.getClass();
        MapMaker mapMaker = internerBuilderNewBuilder.mapMaker;
        mapMaker.weakKeys();
        return new InternerImpl(mapMaker);
    }
}
