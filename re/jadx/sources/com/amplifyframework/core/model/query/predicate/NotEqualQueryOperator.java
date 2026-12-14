package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes18.dex */
public final class NotEqualQueryOperator extends QueryOperator<Object> {
    private final Object value;

    public NotEqualQueryOperator(Object obj) {
        super(QueryOperator.Type.NOT_EQUAL);
        this.value = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && NotEqualQueryOperator.class == obj.getClass()) {
            NotEqualQueryOperator notEqualQueryOperator = (NotEqualQueryOperator) obj;
            if (ObjectsCompat.equals(type(), notEqualQueryOperator.type()) && ObjectsCompat.equals(value(), notEqualQueryOperator.value())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(Object obj) {
        return !obj.equals(this.value);
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), value());
    }

    public String toString() {
        return "NotEqualQueryOperator { type: " + type() + ", value: " + value() + " }";
    }

    public Object value() {
        return this.value;
    }
}
