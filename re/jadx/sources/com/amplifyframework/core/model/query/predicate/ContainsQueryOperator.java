package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes18.dex */
public final class ContainsQueryOperator extends QueryOperator<String> {
    private final String value;

    public ContainsQueryOperator(String str) {
        super(QueryOperator.Type.CONTAINS);
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ContainsQueryOperator.class == obj.getClass()) {
            ContainsQueryOperator containsQueryOperator = (ContainsQueryOperator) obj;
            if (ObjectsCompat.equals(type(), containsQueryOperator.type()) && ObjectsCompat.equals(value(), containsQueryOperator.value())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(String str) {
        return str.contains(this.value);
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), value());
    }

    public String toString() {
        return "ContainsQueryOperator { type: " + type() + ", value: " + value() + " }";
    }

    public Object value() {
        return this.value;
    }
}
