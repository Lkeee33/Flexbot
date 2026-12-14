package com.amazon.majixplatform.connectivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: CellularSignalMonitor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0015H\u0007J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0003J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0003J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amazon/majixplatform/connectivity/CellularSignalMonitor;", "", "context", "Landroid/content/Context;", "callbackHandler", "Landroid/os/Handler;", "callbackExecutor", "Ljava/util/concurrent/Executor;", "<init>", "(Landroid/content/Context;Landroid/os/Handler;Ljava/util/concurrent/Executor;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/amazon/majixplatform/connectivity/CellularSignalState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "registeredCallback", "start", "", "stop", "unregisterTelephonyCallback", "", "telephonyManager", "Landroid/telephony/TelephonyManager;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "registerTelephonyCallback", "registerPhoneStateListener", "onSignalStrength", "signalStrength", "Landroid/telephony/SignalStrength;", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CellularSignalMonitor {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "CellularSignalMonitor";
    private final MutableStateFlow<CellularSignalState> _state;
    private final Executor callbackExecutor;
    private final Handler callbackHandler;
    private final Context context;
    private volatile Object registeredCallback;
    private final AtomicBoolean started;
    private final StateFlow<CellularSignalState> state;

    /* JADX INFO: compiled from: CellularSignalMonitor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/majixplatform/connectivity/CellularSignalMonitor$Companion;", "", "<init>", "()V", "TAG", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CellularSignalMonitor(Context context, Handler callbackHandler, Executor callbackExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callbackHandler, "callbackHandler");
        Intrinsics.checkNotNullParameter(callbackExecutor, "callbackExecutor");
        this.context = context;
        this.callbackHandler = callbackHandler;
        this.callbackExecutor = callbackExecutor;
        MutableStateFlow<CellularSignalState> MutableStateFlow = StateFlowKt.MutableStateFlow(CellularSignalState.INSTANCE.getEMPTY());
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.started = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final void onSignalStrength(SignalStrength signalStrength, TelephonyManager telephonyManager) {
        CellularSignalState value;
        CellularSignalState.Companion companion;
        try {
            MutableStateFlow<CellularSignalState> mutableStateFlow = this._state;
            do {
                value = mutableStateFlow.getValue();
                companion = CellularSignalState.INSTANCE;
            } while (!mutableStateFlow.compareAndSet(value, CellularSignalState.copy$default(value, null, companion.networkTypeToSignalType$MajixAndroidPlatform_ProdRelease(telephonyManager.getDataNetworkType()), companion.levelToString$MajixAndroidPlatform_ProdRelease(companion.strengthLevel$MajixAndroidPlatform_ProdRelease(signalStrength)), 1, null)));
        } catch (Exception e2) {
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "CellularSignalMonitor: failed to read signal strength", e2, null, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void registerPhoneStateListener(final TelephonyManager telephonyManager) throws Exception {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (!this.callbackHandler.post(new Runnable() { // from class: com.amazon.majixplatform.connectivity.CellularSignalMonitor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CellularSignalMonitor.registerPhoneStateListener$lambda$0(telephonyManager, this, ref$ObjectRef, countDownLatch);
            }
        })) {
            throw new IllegalStateException("Callback thread rejected PhoneStateListener registration");
        }
        countDownLatch.await();
        Exception exc = (Exception) ref$ObjectRef.element;
        if (exc != null) {
            throw exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Exception] */
    public static final void registerPhoneStateListener$lambda$0(final TelephonyManager telephonyManager, final CellularSignalMonitor cellularSignalMonitor, Ref$ObjectRef ref$ObjectRef, CountDownLatch countDownLatch) {
        try {
            PhoneStateListener phoneStateListener = new PhoneStateListener() { // from class: com.amazon.majixplatform.connectivity.CellularSignalMonitor$registerPhoneStateListener$1$listener$1
                @Override // android.telephony.PhoneStateListener
                @Deprecated
                public void onSignalStrengthsChanged(SignalStrength signalStrength) {
                    Intrinsics.checkNotNullParameter(signalStrength, "signalStrength");
                    this.this$0.onSignalStrength(signalStrength, telephonyManager);
                }
            };
            telephonyManager.listen(phoneStateListener, 256);
            cellularSignalMonitor.registeredCallback = phoneStateListener;
        } catch (Exception e2) {
            ref$ObjectRef.element = e2;
        } finally {
            countDownLatch.countDown();
        }
    }

    @RequiresApi(31)
    @SuppressLint({"ObsoleteSdkInt"})
    private final void registerTelephonyCallback(TelephonyManager telephonyManager) {
        CellularSignalMonitor$registerTelephonyCallback$callback$1 cellularSignalMonitor$registerTelephonyCallback$callback$1 = new CellularSignalMonitor$registerTelephonyCallback$callback$1(this, telephonyManager);
        telephonyManager.registerTelephonyCallback(this.callbackExecutor, cellularSignalMonitor$registerTelephonyCallback$callback$1);
        this.registeredCallback = cellularSignalMonitor$registerTelephonyCallback$callback$1;
    }

    @RequiresApi(31)
    private final boolean unregisterTelephonyCallback(TelephonyManager telephonyManager, Object callback) {
        if (!(callback instanceof TelephonyCallback)) {
            return false;
        }
        telephonyManager.unregisterTelephonyCallback((TelephonyCallback) callback);
        return true;
    }

    public final StateFlow<CellularSignalState> getState() {
        return this.state;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public final void start() {
        CellularSignalState value;
        CellularSignalState cellularSignalState;
        String networkOperatorName;
        if (this.started.compareAndSet(false, true)) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService(TelephonyManager.class);
                if (telephonyManager == null) {
                    this.started.set(false);
                    return;
                }
                registerTelephonyCallback(telephonyManager);
                MutableStateFlow<CellularSignalState> mutableStateFlow = this._state;
                do {
                    value = mutableStateFlow.getValue();
                    cellularSignalState = value;
                    networkOperatorName = telephonyManager.getNetworkOperatorName();
                    if (networkOperatorName == null) {
                        networkOperatorName = "";
                    }
                } while (!mutableStateFlow.compareAndSet(value, CellularSignalState.copy$default(cellularSignalState, networkOperatorName, null, null, 6, null)));
            } catch (Exception e2) {
                MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "CellularSignalMonitor: registration failed; signal attributes unavailable", e2, null, 8, null);
                stop();
            }
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public final void stop() {
        try {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService(TelephonyManager.class);
                if (telephonyManager != null) {
                    Object obj = this.registeredCallback;
                    if (!unregisterTelephonyCallback(telephonyManager, obj) && (obj instanceof PhoneStateListener)) {
                        telephonyManager.listen((PhoneStateListener) obj, 0);
                    }
                }
            } catch (Exception e2) {
                MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "CellularSignalMonitor: failed to unregister telephony callback", e2, null, 8, null);
            }
        } finally {
            this.registeredCallback = null;
            this.started.set(false);
        }
    }
}
