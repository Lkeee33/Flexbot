package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes18.dex */
public final class NotContainsQueryOperator extends QueryOperator<String> {
    private final String value;

    public NotContainsQueryOperator(String str) {
        super(QueryOperator.Type.NOT_CONTAINS);
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && NotContainsQueryOperator.class == obj.getClass()) {
            NotContainsQueryOperator notContainsQueryOperator = (NotContainsQueryOperator) obj;
            if (ObjectsCompat.equals(type(), notContainsQueryOperator.type()) && ObjectsCompat.equals(value(), notContainsQueryOperator.value())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(String str) {
        return !str.contains(this.value);
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), value());
    }

    public String toString() {
        return "NotContainsQueryOperator { type: " + type() + ", value: " + value() + " }";
    }

    public Object value() {
        return this.value;
    }
}
