package androidx.collection;

import android.database.Cursor;
import com.amazon.rabbit.platform.tasks.TaskHandlerInteractor;
import com.amazon.rabbit.platform.tasks.TaskHandlerRouter;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import okhttp3.HttpUrl;
import okhttp3.Request;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FloatFloatMap$$ExternalSyntheticOutline1 implements SQLiteEventStore.Function {
    public static TaskHandlerRouter m(TaskHandlerInteractor taskHandlerInteractor, Class cls) {
        TaskHandlerRouter taskHandlerRouter = new TaskHandlerRouter(taskHandlerInteractor, cls);
        taskHandlerInteractor.setListener(taskHandlerRouter);
        return taskHandlerRouter;
    }

    public static Integer m(ClosedRange closedRange, String str, ClosedRange closedRange2, String str2, int i2) {
        Intrinsics.checkNotNullParameter(closedRange, str);
        Intrinsics.checkNotNullParameter(closedRange2, str2);
        return Integer.valueOf(i2);
    }

    public static String m(String str, String str2, String str3, String str4, boolean z2) {
        return str + str2 + str3 + z2 + str4;
    }

    public static String m(StringBuilder sb, DateTime dateTime, char c2) {
        sb.append(dateTime);
        sb.append(c2);
        return sb.toString();
    }

    public static StringBuilder m(CharSequence charSequence, String str, Function2 function2, String str2, CharSequence charSequence2) {
        Intrinsics.checkNotNullParameter(charSequence, str);
        Intrinsics.checkNotNullParameter(function2, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        return sb;
    }

    public static Request.Builder m(HttpUrl httpUrl, String str) {
        Request.Builder builder = new Request.Builder();
        Intrinsics.checkNotNullParameter(httpUrl, str);
        return builder;
    }

    public static void m(long j2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(j2);
        sb.append(str2);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.lambda$loadActiveContexts$9((Cursor) obj);
    }
}
