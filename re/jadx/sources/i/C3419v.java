package i;

import app.cash.sqldelight.ColumnAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: renamed from: i.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3419v implements ColumnAdapter {
    @Override // app.cash.sqldelight.ColumnAdapter
    public final Object decode(Object obj) {
        String databaseValue = (String) obj;
        Intrinsics.checkNotNullParameter(databaseValue, "databaseValue");
        Json.Companion companion = Json.INSTANCE;
        companion.getClass();
        return (List) companion.decodeFromString(new ArrayListSerializer(d0.Companion.serializer()), databaseValue);
    }

    @Override // app.cash.sqldelight.ColumnAdapter
    public final Object encode(Object obj) {
        List value = (List) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        Json.Companion companion = Json.INSTANCE;
        companion.getClass();
        return companion.encodeToString(new ArrayListSerializer(d0.Companion.serializer()), value);
    }
}
