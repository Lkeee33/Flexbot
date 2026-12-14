package com.scandit.datacapture.core.capture;

import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/scandit/datacapture/core/capture/DataCaptureContextSettings;", "", "<init>", "()V", "Companion", "scandit-capture-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DataCaptureContextSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataCaptureContextSettingsProxyAdapter f5838a;

    public DataCaptureContextSettings() {
        NativeDataCaptureContextSettings impl = NativeDataCaptureContextSettings.create();
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f5838a = new DataCaptureContextSettingsProxyAdapter(impl);
    }
}
