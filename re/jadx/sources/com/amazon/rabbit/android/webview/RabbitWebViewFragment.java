package com.amazon.rabbit.android.webview;

import android.content.Context;
import android.os.Bundle;
import androidx.core.view.KeyEventDispatcher;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.webview.bric.RabbitWebViewBuilder;
import com.amazon.rabbit.android.webview.bric.RabbitWebViewContract;
import com.amazon.rabbit.brics.RootFragment;
import com.amazon.rabbit.brics.Router;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitWebViewFragment.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0004\u0014\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0014J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment;", "Lcom/amazon/rabbit/brics/RootFragment;", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "<init>", "()V", "callBacks", "Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment$Callbacks;", "createRouter", "Lcom/amazon/rabbit/brics/Router;", "onAttach", "", "context", "Landroid/content/Context;", "onDetach", "onCompletion", "value", "", "onFailure", "throwable", "", "Companion", "ReadySignalReceived", "ReadyTimeout", "Callbacks", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitWebViewFragment extends RootFragment implements TaskListener {
    public static final String DETECT_HTTP_ERRORS_KEY = "DETECT_HTTP_ERRORS_KEY";
    public static final String METRIC_TYPE_KEY = "METRIC_TYPE_KEY";
    public static final String READY_SIGNAL_TIMEOUT_MS_KEY = "READY_SIGNAL_TIMEOUT_MS_KEY";
    public static final String URL_KEY = "URL_KEY";
    public static final String USER_AGENT_KEY = "USER_AGENT_KEY";
    private Callbacks callBacks = dummyCallbacks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Callbacks dummyCallbacks = new Callbacks() { // from class: com.amazon.rabbit.android.webview.RabbitWebViewFragment$Companion$dummyCallbacks$1
        @Override // com.amazon.rabbit.android.webview.RabbitWebViewFragment.Callbacks
        public void onErrorNotificationGoBackClicked() {
        }

        @Override // com.amazon.rabbit.android.webview.RabbitWebViewFragment.Callbacks
        public /* bridge */ void onReadySignalReceived() {
            super.onReadySignalReceived();
        }

        @Override // com.amazon.rabbit.android.webview.RabbitWebViewFragment.Callbacks
        public /* bridge */ void onReadyTimeout() {
            super.onReadyTimeout();
        }

        @Override // com.amazon.rabbit.android.webview.RabbitWebViewFragment.Callbacks
        public /* bridge */ void onWebViewError(String str) {
            super.onWebViewError(str);
        }
    };

    /* JADX INFO: compiled from: RabbitWebViewFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment$Callbacks;", "", "onErrorNotificationGoBackClicked", "", "onWebViewError", "errorCode", "", "onReadySignalReceived", "onReadyTimeout", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Callbacks {

        /* JADX INFO: compiled from: RabbitWebViewFragment.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onReadySignalReceived(Callbacks callbacks) {
                Callbacks.super.onReadySignalReceived();
            }

            @Deprecated
            public static void onReadyTimeout(Callbacks callbacks) {
                Callbacks.super.onReadyTimeout();
            }

            @Deprecated
            public static void onWebViewError(Callbacks callbacks, String errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Callbacks.super.onWebViewError(errorCode);
            }
        }

        void onErrorNotificationGoBackClicked();

        default void onReadySignalReceived() {
        }

        default void onReadyTimeout() {
        }

        default void onWebViewError(String errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment$Companion;", "", "<init>", "()V", RabbitWebViewFragment.URL_KEY, "", RabbitWebViewFragment.USER_AGENT_KEY, RabbitWebViewFragment.METRIC_TYPE_KEY, RabbitWebViewFragment.DETECT_HTTP_ERRORS_KEY, RabbitWebViewFragment.READY_SIGNAL_TIMEOUT_MS_KEY, "dummyCallbacks", "Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment$Callbacks;", "newInstance", "Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment;", Constants.URL_ENCODING, "userAgent", "metricType", "detectHttpErrors", "", "readySignalTimeoutMs", "", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RabbitWebViewFragment newInstance$default(Companion companion, String str, String str2, String str3, boolean z2, long j2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            if ((i2 & 4) != 0) {
                str3 = null;
            }
            if ((i2 & 8) != 0) {
                z2 = false;
            }
            if ((i2 & 16) != 0) {
                j2 = 10000;
            }
            return companion.newInstance(str, str2, str3, z2, j2);
        }

        @JvmStatic
        public final RabbitWebViewFragment newInstance(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return newInstance$default(this, url, null, null, false, 0L, 30, null);
        }

        @JvmStatic
        public final RabbitWebViewFragment newInstance(String url, String str) {
            Intrinsics.checkNotNullParameter(url, "url");
            return newInstance$default(this, url, str, null, false, 0L, 28, null);
        }

        @JvmStatic
        public final RabbitWebViewFragment newInstance(String url, String str, String str2) {
            Intrinsics.checkNotNullParameter(url, "url");
            return newInstance$default(this, url, str, str2, false, 0L, 24, null);
        }

        @JvmStatic
        public final RabbitWebViewFragment newInstance(String url, String str, String str2, boolean z2) {
            Intrinsics.checkNotNullParameter(url, "url");
            return newInstance$default(this, url, str, str2, z2, 0L, 16, null);
        }

        @JvmStatic
        public final RabbitWebViewFragment newInstance(String url, String userAgent, String metricType, boolean detectHttpErrors, long readySignalTimeoutMs) {
            Intrinsics.checkNotNullParameter(url, "url");
            RabbitWebViewFragment rabbitWebViewFragment = new RabbitWebViewFragment();
            Bundle bundleM = Event$$ExternalSyntheticOutline0.m(RabbitWebViewFragment.URL_KEY, url, RabbitWebViewFragment.METRIC_TYPE_KEY, metricType);
            bundleM.putString(RabbitWebViewFragment.USER_AGENT_KEY, userAgent);
            bundleM.putBoolean(RabbitWebViewFragment.DETECT_HTTP_ERRORS_KEY, detectHttpErrors);
            bundleM.putLong(RabbitWebViewFragment.READY_SIGNAL_TIMEOUT_MS_KEY, readySignalTimeoutMs);
            rabbitWebViewFragment.setArguments(bundleM);
            return rabbitWebViewFragment;
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment$ReadySignalReceived;", "", "<init>", "()V", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReadySignalReceived {
        public static final ReadySignalReceived INSTANCE = new ReadySignalReceived();

        private ReadySignalReceived() {
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/webview/RabbitWebViewFragment$ReadyTimeout;", "", "<init>", "()V", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReadyTimeout {
        public static final ReadyTimeout INSTANCE = new ReadyTimeout();

        private ReadyTimeout() {
        }
    }

    @JvmStatic
    public static final RabbitWebViewFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    @JvmStatic
    public static final RabbitWebViewFragment newInstance(String str, String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    @JvmStatic
    public static final RabbitWebViewFragment newInstance(String str, String str2, String str3) {
        return INSTANCE.newInstance(str, str2, str3);
    }

    @JvmStatic
    public static final RabbitWebViewFragment newInstance(String str, String str2, String str3, boolean z2) {
        return INSTANCE.newInstance(str, str2, str3, z2);
    }

    @JvmStatic
    public static final RabbitWebViewFragment newInstance(String str, String str2, String str3, boolean z2, long j2) {
        return INSTANCE.newInstance(str, str2, str3, z2, j2);
    }

    @Override // com.amazon.rabbit.brics.RootFragment
    public Router<?> createRouter() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(URL_KEY)) == null) {
            throw new IllegalStateException("URL must be provided to this fragment");
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(METRIC_TYPE_KEY) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(USER_AGENT_KEY) : null;
        Bundle arguments4 = getArguments();
        boolean z2 = arguments4 != null ? arguments4.getBoolean(DETECT_HTTP_ERRORS_KEY, false) : false;
        Bundle arguments5 = getArguments();
        return new RabbitWebViewBuilder().build(new RabbitWebViewContract(string, string3, string2, z2, arguments5 != null ? arguments5.getLong(READY_SIGNAL_TIMEOUT_MS_KEY, 10000L) : 10000L), (TaskListener) this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof Callbacks) {
            KeyEventDispatcher.Component activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.amazon.rabbit.android.webview.RabbitWebViewFragment.Callbacks");
            this.callBacks = (Callbacks) activity;
        }
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onCompletion(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof ReadySignalReceived) {
            this.callBacks.onReadySignalReceived();
            return;
        }
        if (value instanceof ReadyTimeout) {
            this.callBacks.onReadyTimeout();
        } else if (value instanceof String) {
            this.callBacks.onWebViewError((String) value);
        } else {
            this.callBacks.onErrorNotificationGoBackClicked();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.callBacks = dummyCallbacks;
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
