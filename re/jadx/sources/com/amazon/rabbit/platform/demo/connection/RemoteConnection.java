package com.amazon.rabbit.platform.demo.connection;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.platform.demo.models.OutgoingRequest;
import com.google.gson.TypeAdapterFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RemoteConnection.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ6\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/demo/connection/RemoteConnection;", "", "connect", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", EzetapConstants.CODE, "", "reason", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "", ExifInterface.GPS_DIRECTION_TRUE, "request", "Lcom/amazon/rabbit/platform/demo/models/OutgoingRequest;", "typeAdapters", "", "Lcom/google/gson/TypeAdapterFactory;", "(Lcom/amazon/rabbit/platform/demo/models/OutgoingRequest;[Lcom/google/gson/TypeAdapterFactory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RemoteConnection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int RECONNECTION_CODE = 4000;
    public static final String RECONNECTION_REASON = "Reconnecting";

    /* JADX INFO: compiled from: RemoteConnection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/platform/demo/connection/RemoteConnection$Companion;", "", "<init>", "()V", "RECONNECTION_CODE", "", "NORMAL_CODE", "NORMAL_REASON", "", "RECONNECTION_REASON", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int NORMAL_CODE = 1000;
        private static final String NORMAL_REASON = "Normal closure";
        public static final int RECONNECTION_CODE = 4000;
        public static final String RECONNECTION_REASON = "Reconnecting";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RemoteConnection.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object close$default(RemoteConnection remoteConnection, int i2, String str, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
        }
        if ((i3 & 1) != 0) {
            i2 = 1000;
        }
        if ((i3 & 2) != 0) {
            str = "Normal closure";
        }
        return remoteConnection.close(i2, str, continuation);
    }

    Object close(int i2, String str, Continuation<? super Unit> continuation);

    Object connect(Continuation<? super Unit> continuation);

    <T> Object send(OutgoingRequest<T> outgoingRequest, TypeAdapterFactory[] typeAdapterFactoryArr, Continuation<? super Boolean> continuation);
}
