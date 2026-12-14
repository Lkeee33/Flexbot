package com.amplifyframework.core.model.query.predicate;

import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes18.dex */
public final class BeginsWithQueryOperator extends QueryOperator<String> {
    private final String value;

    public BeginsWithQueryOperator(String str) {
        super(QueryOperator.Type.BEGINS_WITH);
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BeginsWithQueryOperator.class == obj.getClass()) {
            BeginsWithQueryOperator beginsWithQueryOperator = (BeginsWithQueryOperator) obj;
            if (ObjectsCompat.equals(type(), beginsWithQueryOperator.type()) && ObjectsCompat.equals(value(), beginsWithQueryOperator.value())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amplifyframework.core.model.query.predicate.Evaluable
    public boolean evaluate(String str) {
        return str.indexOf(this.value) == 0;
    }

    public int hashCode() {
        return ObjectsCompat.hash(type(), value());
    }

    public String toString() {
        return "BeginsWithQueryOperator { type: " + type() + ", value: " + value() + " }";
    }

    public Object value() {
        return this.value;
    }
}
