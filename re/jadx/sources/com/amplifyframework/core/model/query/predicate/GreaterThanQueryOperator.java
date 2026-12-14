package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes18.dex */
public final class GreaterThanQueryOperator<T extends Comparable<T>> extends QueryOperator<T> {
    private final T value;

    public GreaterThanQueryOperator(T t2) {
        super(QueryOperator.Type.GREATER_THAN);
        this.value = t2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GreaterThanQueryOperator.class == obj.getClass()) {
            GreaterThanQueryOperator greaterThanQueryOperator = (GreaterThanQueryOperator) obj;
            if (ObjectsCompat.equals(type(), greaterThanQueryOperator.type()) && ObjectsCompat.equals(value(), greaterThanQueryOperator.value())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(T t2) {
        return t2.compareTo(this.value) > 0;
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), value());
    }

    public String toString() {
        return "GreaterThanQueryOperator { type: " + type() + ", value: " + value() + " }";
    }

    public T value() {
        return this.value;
    }
}
