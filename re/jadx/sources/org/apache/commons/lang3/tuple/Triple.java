package org.apache.commons.lang3.tuple;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.lang3.builder.CompareToBuilder;

/* JADX INFO: loaded from: classes20.dex */
public abstract class Triple<L, M, R> implements Comparable<Triple<L, M, R>>, Serializable {
    public static final Triple<?, ?, ?>[] EMPTY_ARRAY = new TripleAdapter[0];
    private static final long serialVersionUID = 1;

    public static final class TripleAdapter<L, M, R> extends Triple<L, M, R> {
        private static final long serialVersionUID = 1;

        private TripleAdapter() {
        }

        @Override // org.apache.commons.lang3.tuple.Triple, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return compareTo((Triple) obj);
        }

        @Override // org.apache.commons.lang3.tuple.Triple
        public final L getLeft() {
            return null;
        }

        @Override // org.apache.commons.lang3.tuple.Triple
        public final M getMiddle() {
            return null;
        }

        @Override // org.apache.commons.lang3.tuple.Triple
        public final R getRight() {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, M, R> Triple<L, M, R>[] emptyArray() {
        return (Triple<L, M, R>[]) EMPTY_ARRAY;
    }

    public static <L, M, R> Triple<L, M, R> of(L l2, M m2, R r2) {
        return new ImmutableTriple(l2, m2, r2);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Triple<L, M, R> triple) {
        CompareToBuilder compareToBuilder = new CompareToBuilder();
        compareToBuilder.append(getLeft(), triple.getLeft());
        compareToBuilder.append(getMiddle(), triple.getMiddle());
        compareToBuilder.append(getRight(), triple.getRight());
        return compareToBuilder.comparison;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        return Objects.equals(getLeft(), triple.getLeft()) && Objects.equals(getMiddle(), triple.getMiddle()) && Objects.equals(getRight(), triple.getRight());
    }

    public abstract L getLeft();

    public abstract M getMiddle();

    public abstract R getRight();

    public final int hashCode() {
        return Objects.hashCode(getRight()) ^ (Objects.hashCode(getLeft()) ^ Objects.hashCode(getMiddle()));
    }

    public final String toString() {
        return "(" + getLeft() + "," + getMiddle() + "," + getRight() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
