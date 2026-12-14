package com.amazon.rabbit.sessionmanagement.endsession;

import com.amazon.rabbit.tsms.EndSessionResponseCode;
import kotlin.Metadata;

/* JADX INFO: compiled from: EndSessionRecorder.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/sessionmanagement/endsession/EndSessionRecorderCallback;", "", "onSuccess", "", "onError", "responseCode", "Lcom/amazon/rabbit/tsms/EndSessionResponseCode;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EndSessionRecorderCallback {

    /* JADX INFO: compiled from: EndSessionRecorder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onError$default(EndSessionRecorderCallback endSessionRecorderCallback, EndSessionResponseCode endSessionResponseCode, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
        }
        if ((i2 & 1) != 0) {
            endSessionResponseCode = null;
        }
        endSessionRecorderCallback.onError(endSessionResponseCode);
    }

    void onError(EndSessionResponseCode responseCode);

    void onSuccess();
}
