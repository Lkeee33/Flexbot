package com.amazon.rabbitjj.common;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import androidx.media3.common.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DeviceAccessAllowedState.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbitjj/common/DeviceAccessAllowedStateImpl;", "Lcom/amazon/rabbitjj/common/DeviceAccessAllowedState;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "_isDeviceAccessAllowed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isDeviceAccessAllowed", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "setDeviceAccessAllowed", "", "allowed", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceAccessAllowedStateImpl implements DeviceAccessAllowedState {
    private static final String KEY_DEVICE_ACCESS_ALLOWED = "device_access_allowed";
    private static final String PREFS_NAME = "jj_device_access_prefs";
    private static final String TAG = "DeviceAccessAllowedState";
    private final MutableStateFlow<Boolean> _isDeviceAccessAllowed;
    private final Application application;
    private final StateFlow<Boolean> isDeviceAccessAllowed;
    private final SharedPreferences prefs;

    public DeviceAccessAllowedStateImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        SharedPreferences sharedPreferences = application.getSharedPreferences(PREFS_NAME, 0);
        this.prefs = sharedPreferences;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(sharedPreferences.getBoolean(KEY_DEVICE_ACCESS_ALLOWED, true)));
        this._isDeviceAccessAllowed = MutableStateFlow;
        this.isDeviceAccessAllowed = MutableStateFlow;
    }

    @Override // com.amazon.rabbitjj.common.DeviceAccessAllowedState
    public StateFlow<Boolean> isDeviceAccessAllowed() {
        return this.isDeviceAccessAllowed;
    }

    @Override // com.amazon.rabbitjj.common.DeviceAccessAllowedState
    public void setDeviceAccessAllowed(boolean allowed) {
        Log.i(TAG, "setDeviceAccessAllowed from " + this._isDeviceAccessAllowed.getValue() + " to " + allowed);
        this._isDeviceAccessAllowed.setValue(Boolean.valueOf(allowed));
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.prefs, KEY_DEVICE_ACCESS_ALLOWED, allowed);
    }
}
