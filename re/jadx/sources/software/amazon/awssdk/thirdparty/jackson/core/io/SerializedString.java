package software.amazon.awssdk.thirdparty.jackson.core.io;

import java.io.Serializable;
import software.amazon.awssdk.thirdparty.jackson.core.SerializableString;

/* JADX INFO: loaded from: classes21.dex */
public final class SerializedString implements SerializableString, Serializable {
    private static final JsonStringEncoder JSON_ENCODER = JsonStringEncoder.getInstance();
    private static final long serialVersionUID = 1;
    public final String _value = " ";

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != SerializedString.class) {
            return false;
        }
        return this._value.equals(((SerializedString) obj)._value);
    }

    public final int hashCode() {
        return this._value.hashCode();
    }

    public final String toString() {
        return this._value;
    }
}
