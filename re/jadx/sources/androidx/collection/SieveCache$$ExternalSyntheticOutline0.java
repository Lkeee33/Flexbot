package androidx.collection;

import android.database.Cursor;
import app.cash.sqldelight.ColumnAdapter;
import app.cash.sqldelight.db.SqlCursor;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SieveCache$$ExternalSyntheticOutline0 implements SQLiteEventStore.Function {
    public static Object m(SqlCursor sqlCursor, int i2, ColumnAdapter columnAdapter) {
        String string = sqlCursor.getString(i2);
        Intrinsics.checkNotNull(string);
        return columnAdapter.decode(string);
    }

    public static String m(StringBuilder sb, int i2, char c2) {
        sb.append(i2);
        sb.append(c2);
        return sb.toString();
    }

    public static void m(int i2, JsonWriter jsonWriter) throws IOException {
        jsonWriter.value(Integer.valueOf(i2));
        jsonWriter.endObject();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.lambda$getNextCallTime$5((Cursor) obj);
    }
}
