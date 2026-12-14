package com.amazon.rabbit.android.communication.business;

import com.amazon.rabbit.android.communication.data.TwoWayConversationDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterSessionSubscribeTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/communication/business/TransporterSessionSubscribeTaskRunnable;", "Ljava/lang/Runnable;", "<init>", "()V", TwoWayConversationDatabase.COLUMN_TRANSPORTER_SESSION_ID, "", "getTransporterSessionId", "()Ljava/lang/String;", "setTransporterSessionId", "(Ljava/lang/String;)V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TransporterSessionSubscribeTaskRunnable implements Runnable {
    public String transporterSessionId;

    public final String getTransporterSessionId() {
        String str = this.transporterSessionId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(TwoWayConversationDatabase.COLUMN_TRANSPORTER_SESSION_ID);
        return null;
    }

    public final void setTransporterSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transporterSessionId = str;
    }
}
