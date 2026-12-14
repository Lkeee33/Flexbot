package com.amazon.minerva.client.thirdparty.metric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Objects;

/* JADX INFO: loaded from: classes26.dex */
public class TypedValue<T> {
    private ValueType type;
    private T value;

    public TypedValue(ValueType valueType, T t2) {
        Objects.requireNonNull(valueType, "type can not be null.");
        Objects.requireNonNull(t2, "value can not be null.");
        if (valueType.getCompatibleClass().isInstance(t2)) {
            this.type = valueType;
            this.value = t2;
            return;
        }
        throw new IllegalArgumentException("value (" + t2 + ") is not compatible with the type, type:" + valueType + " (" + valueType.getCompatibleClass() + CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TypedValue typedValue = (TypedValue) obj;
            if (Objects.equals(this.type, typedValue.type) && Objects.equals(this.value, typedValue.value)) {
                return true;
            }
        }
        return false;
    }

    public int getSizeInBytes() {
        return this.type.getSizeInBytes(this.value);
    }

    public ValueType getType() {
        return this.type;
    }

    public T getValue() {
        return this.value;
    }

    public String getValueAsString() {
        return this.type.toString(this.value);
    }

    public int hashCode() {
        return Objects.hash(this.type, this.value);
    }

    public boolean isEmpty() {
        return this.type.isEmpty(this.value);
    }

    public String toString() {
        return "<" + this.type + ">" + this.value;
    }
}
