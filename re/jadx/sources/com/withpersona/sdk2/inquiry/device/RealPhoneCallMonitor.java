package com.withpersona.sdk2.inquiry.device;

import android.content.Context;
import android.media.AudioManager;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneCallMonitor.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/device/RealPhoneCallMonitor;", "Lcom/withpersona/sdk2/inquiry/device/PhoneCallMonitor;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "device_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealPhoneCallMonitor implements PhoneCallMonitor {
    public final Context context;

    @Inject
    public RealPhoneCallMonitor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.withpersona.sdk2.inquiry.device.PhoneCallMonitor
    public final PhoneCallStatus getStatus() {
        Object objM21538constructorimpl;
        Object objM21538constructorimpl2;
        Context context = this.context;
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = context.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            objM21538constructorimpl = Result.m21538constructorimpl(Boolean.valueOf(audioManager.getMode() == 1 || audioManager.getMode() == 2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = null;
        }
        Boolean bool = (Boolean) objM21538constructorimpl;
        try {
            Object systemService2 = context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            objM21538constructorimpl2 = Result.m21538constructorimpl(Boolean.valueOf(((TelephonyManager) systemService2).getCallState() != 0));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objM21538constructorimpl2 = Result.m21538constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool2 = (Boolean) (Result.m21544isFailureimpl(objM21538constructorimpl2) ? null : objM21538constructorimpl2);
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool3) || Intrinsics.areEqual(bool2, bool3)) {
            return PhoneCallStatus.ON_CALL;
        }
        return (bool == null && bool2 == null) ? PhoneCallStatus.UNAVAILABLE : PhoneCallStatus.NONE_DETECTED;
    }
}
