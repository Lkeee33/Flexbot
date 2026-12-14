package org.maplibre.android.style.layers;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes21.dex */
public class PropertyValue<T> {
    private static final String TAG = "Mbgl-PropertyValue";

    @NonNull
    public final String name;
    public final T value;

    public PropertyValue(@NonNull String str, T t2) {
        this.name = str;
        this.value = t2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            PropertyValue propertyValue = (PropertyValue) obj;
            T t2 = propertyValue.value;
            if (!this.name.equals(propertyValue.name)) {
                return false;
            }
            T t3 = this.value;
            if (t3 != null) {
                return t3 instanceof Object[] ? Arrays.deepEquals((Object[]) t3, (Object[]) t2) : t3.equals(t2);
            }
            if (t2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        T t2 = this.value;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        return String.format("%s: %s", this.name, this.value);
    }
}
