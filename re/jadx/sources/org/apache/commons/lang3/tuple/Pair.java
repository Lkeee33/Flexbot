package org.apache.commons.lang3.tuple;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.builder.CompareToBuilder;

/* JADX INFO: loaded from: classes20.dex */
public abstract class Pair<L, R> implements Map.Entry<L, R>, Comparable<Pair<L, R>>, Serializable {
    public static final Pair<?, ?>[] EMPTY_ARRAY = new PairAdapter[0];
    private static final long serialVersionUID = 4954918890077093841L;

    public static final class PairAdapter<L, R> extends Pair<L, R> {
        private static final long serialVersionUID = 1;

        private PairAdapter() {
        }

        @Override // org.apache.commons.lang3.tuple.Pair, java.lang.Comparable
        public final int compareTo(Object obj) {
            Pair pair = (Pair) obj;
            CompareToBuilder compareToBuilder = new CompareToBuilder();
            compareToBuilder.append(null, pair.getLeft());
            compareToBuilder.append(null, pair.getRight());
            return compareToBuilder.comparison;
        }

        @Override // org.apache.commons.lang3.tuple.Pair
        public final L getLeft() {
            return null;
        }

        @Override // org.apache.commons.lang3.tuple.Pair
        public final R getRight() {
            return null;
        }

        @Override // java.util.Map.Entry
        public final R setValue(R r2) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, R> Pair<L, R>[] emptyArray() {
        return (Pair<L, R>[]) EMPTY_ARRAY;
    }

    public static <L, R> Pair<L, R> of(L l2, R r2) {
        return ImmutablePair.of((Object) l2, (Object) r2);
    }

    public static <L, R> Pair<L, R> of(Map.Entry<L, R> entry) {
        return ImmutablePair.of((Map.Entry) entry);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Pair pair = (Pair) obj;
        CompareToBuilder compareToBuilder = new CompareToBuilder();
        compareToBuilder.append(getLeft(), pair.getLeft());
        compareToBuilder.append(getRight(), pair.getRight());
        return compareToBuilder.comparison;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(getLeft(), entry.getKey()) && Objects.equals(getRight(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final L getKey() {
        return getLeft();
    }

    public abstract L getLeft();

    public abstract R getRight();

    @Override // java.util.Map.Entry
    public final R getValue() {
        return getRight();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return Objects.hashCode(getRight()) ^ Objects.hashCode(getLeft());
    }

    public final String toString() {
        return "(" + getLeft() + AbstractJsonLexerKt.COMMA + getRight() + ')';
    }
}
