package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes18.dex */
public final class BetweenQueryOperator<T extends Comparable<T>> extends QueryOperator<T> {
    private final T end;
    private final T start;

    public BetweenQueryOperator(T t2, T t3) {
        super(QueryOperator.Type.BETWEEN);
        this.start = t2;
        this.end = t3;
    }

    public T end() {
        return this.end;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BetweenQueryOperator.class == obj.getClass()) {
            BetweenQueryOperator betweenQueryOperator = (BetweenQueryOperator) obj;
            if (ObjectsCompat.equals(type(), betweenQueryOperator.type()) && ObjectsCompat.equals(start(), betweenQueryOperator.start()) && ObjectsCompat.equals(end(), betweenQueryOperator.end())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(T t2) {
        return t2.compareTo(this.start) >= 0 && t2.compareTo(this.end) <= 0;
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), start(), end());
    }

    public T start() {
        return this.start;
    }

    public String toString() {
        return "BetweenQueryOperator { type: " + type() + ", start: " + this.start + ", end: " + this.end + " }";
    }
}
