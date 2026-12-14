package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes18.dex */
public final class GreaterOrEqualQueryOperator<T extends Comparable<T>> extends QueryOperator<T> {
    private final T value;

    public GreaterOrEqualQueryOperator(T t2) {
        super(QueryOperator.Type.GREATER_OR_EQUAL);
        this.value = t2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GreaterOrEqualQueryOperator.class == obj.getClass()) {
            GreaterOrEqualQueryOperator greaterOrEqualQueryOperator = (GreaterOrEqualQueryOperator) obj;
            if (ObjectsCompat.equals(type(), greaterOrEqualQueryOperator.type()) && ObjectsCompat.equals(value(), greaterOrEqualQueryOperator.value())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(T t2) {
        return t2.compareTo(this.value) >= 0;
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), value());
    }

    public String toString() {
        return "GreaterOrEqualQueryOperator { type: " + type() + ", value: " + value() + " }";
    }

    public T value() {
        return this.value;
    }
}
