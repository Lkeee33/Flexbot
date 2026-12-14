package com.amazon.rabbit.android.data.scancompliance;

import android.telephony.PhoneStateListener;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitPhoneStateDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/scancompliance/RabbitPhoneStateDispatcher;", "Landroid/telephony/PhoneStateListener;", "<init>", "()V", "callStatus", "", DeeplinkManagerKt.VALID_HOST, "", "Lcom/amazon/rabbit/android/data/scancompliance/PhoneStateChangedToIdleListener;", "attach", "", "listener", "detach", "onCallStateChanged", "state", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "", "dispatchPhoneStateIdle", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitPhoneStateDispatcher extends PhoneStateListener {
    private int callStatus;
    private Set<PhoneStateChangedToIdleListener> callbacks = new LinkedHashSet();
    public static final int $stable = 8;
    private static final String TAG = "RabbitPhoneStateDispatcher";

    private final void dispatchPhoneStateIdle() {
        for (PhoneStateChangedToIdleListener phoneStateChangedToIdleListener : this.callbacks) {
            try {
                phoneStateChangedToIdleListener.onPhoneStateChangedToIdle();
            } catch (Exception e2) {
                RLog.e("RabbitPhoneStateDispatcher", "error while invoking PhoneStateChangedToIdleListener " + phoneStateChangedToIdleListener, e2);
            }
        }
    }

    public final void attach(PhoneStateChangedToIdleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.callbacks.add(listener);
    }

    public final void detach(PhoneStateChangedToIdleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.callbacks.remove(listener);
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int state, String phoneNumber) {
        super.onCallStateChanged(state, phoneNumber);
        if (state == 0) {
            if (this.callStatus != 0) {
                dispatchPhoneStateIdle();
            }
            this.callStatus = 0;
        } else if (state == 1) {
            this.callStatus = 1;
        } else if (state != 2) {
            this.callStatus = 0;
        } else {
            this.callStatus = 2;
        }
    }
}
