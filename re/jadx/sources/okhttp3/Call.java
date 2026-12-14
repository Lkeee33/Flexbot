package okhttp3;

import java.io.IOException;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: Call.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Call extends Cloneable {

    /* JADX INFO: compiled from: Call.kt */
    public interface Factory {
        RealCall newCall(Request request);
    }

    void cancel();

    void enqueue(Callback callback);

    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();
}
