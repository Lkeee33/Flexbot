package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes18.dex */
public final class EqualQueryOperator extends QueryOperator<Object> {
    private final Object value;

    public EqualQueryOperator(Object obj) {
        super(QueryOperator.Type.EQUAL);
        this.value = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EqualQueryOperator.class == obj.getClass()) {
            EqualQueryOperator equalQueryOperator = (EqualQueryOperator) obj;
            if (ObjectsCompat.equals(type(), equalQueryOperator.type()) && ObjectsCompat.equals(value(), equalQueryOperator.value())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(Object obj) {
        return obj.equals(this.value);
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), value());
    }

    public String toString() {
        return "EqualQueryOperator { type: " + type() + ", value: " + value() + " }";
    }

    public Object value() {
        return this.value;
    }
}
