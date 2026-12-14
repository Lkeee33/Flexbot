package kotlinx.datetime.serializers;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumSerializer;

/* JADX INFO: compiled from: MonthSerializers.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class MonthSerializersKt {
    public static final <E extends Enum<E>> KSerializer<E> createEnumSerializer(String serialName, E[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new EnumSerializer(serialName, values);
    }
}
