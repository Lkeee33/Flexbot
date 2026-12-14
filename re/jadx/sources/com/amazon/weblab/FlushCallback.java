package com.amazon.weblab;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FlushCallback.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/amazon/weblab/FlushCallback;", "", "()V", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "", "Companion", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FlushCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static FlushCallback instance = new FlushCallback();

    /* JADX INFO: compiled from: FlushCallback.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/weblab/FlushCallback$Companion;", "", "()V", "instance", "Lcom/amazon/weblab/FlushCallback;", "getInstance", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final FlushCallback getInstance() {
            return FlushCallback.instance;
        }
    }

    private FlushCallback() {
    }

    @JvmStatic
    public static final FlushCallback getInstance() {
        return INSTANCE.getInstance();
    }

    public final void callback() {
    }
}
