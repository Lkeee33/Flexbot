package kotlinx.datetime.serializers;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: DateTimeUnitSerializers.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DateTimeUnitSerializersKt {
    public static final Void throwUnknownIndexException(int i2) {
        throw new SerializationException(j$a$$ExternalSyntheticOutline1.m(i2, "An unknown field for index "));
    }
}
