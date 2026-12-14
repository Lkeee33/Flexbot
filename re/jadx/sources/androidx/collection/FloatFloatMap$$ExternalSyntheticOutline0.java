package androidx.collection;

import android.database.Cursor;
import android.util.Log;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.delivery.ActionStatus;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.kotlinx.multik.ndarray.data.RInt;
import org.jetbrains.kotlinx.multik.ndarray.data.SliceKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FloatFloatMap$$ExternalSyntheticOutline0 implements SQLiteEventStore.Function {
    public static String m(String str, String str2, String str3, StringBuilder sb, List list) {
        sb.append(list);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String m(StringBuilder sb, ActionStatus actionStatus, char c2) {
        sb.append(actionStatus);
        sb.append(c2);
        return sb.toString();
    }

    public static Pair m(int i2, Integer num) {
        return TuplesKt.to(num, RInt.m23184boximpl(SliceKt.getR(i2)));
    }

    public static void m(int i2, int i3, Function1 function1) {
        function1.invoke(Integer.valueOf(i2 + i3));
    }

    public static void m(String str, String str2, String str3, String str4) {
        Log.w(str4, str + str2 + str3);
    }

    public static void m(String str, String str2, String str3, String str4, Exception exc) {
        RLog.e(str4, str + str2 + str3, exc);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.lambda$readPayload$15((Cursor) obj);
    }
}
