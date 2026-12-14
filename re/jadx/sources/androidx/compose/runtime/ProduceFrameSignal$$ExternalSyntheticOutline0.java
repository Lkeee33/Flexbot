package androidx.compose.runtime;

import com.amazon.rabbit.android.data.gateway.NetworkLogger;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.swmansion.worklets.WorkletsMessageQueueThreadBase;
import java.util.ArrayList;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ProduceFrameSignal$$ExternalSyntheticOutline0 implements HttpLoggingInterceptor.Logger, QueueThreadExceptionHandler {
    public static String m(Object obj, String str) {
        return (str + obj).toString();
    }

    public static StringBuilder m(StringBuilder sb, ArrayList arrayList, char c2, StringBuilder sb2, String str) {
        sb.append(arrayList);
        sb.append(c2);
        sb2.append(sb.toString());
        return new StringBuilder(str);
    }

    public static void m(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
    }

    @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
    public void handleException(Exception exc) {
        WorkletsMessageQueueThreadBase.lambda$new$0(exc);
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public void log(String str) {
        NetworkLogger.lambda$new$0(str);
    }
}
