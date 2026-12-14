package org.slf4j.event;

import com.amplifyframework.core.model.ModelIdentifier;
import java.util.Objects;

/* JADX INFO: loaded from: classes21.dex */
public final class KeyValuePair {
    public final String key;
    public final Object value;

    public KeyValuePair(String str, Object obj) {
        this.key = str;
        this.value = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && KeyValuePair.class == obj.getClass()) {
            KeyValuePair keyValuePair = (KeyValuePair) obj;
            if (Objects.equals(this.key, keyValuePair.key) && Objects.equals(this.value, keyValuePair.value)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.key, this.value);
    }

    public final String toString() {
        return String.valueOf(this.key) + "=\"" + String.valueOf(this.value) + ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR;
    }
}
