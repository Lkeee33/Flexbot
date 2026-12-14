package com.scandit.datacapture.barcode.count.capture;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/scandit/datacapture/barcode/count/capture/BarcodeCountSettings;", "", "<init>", "()V", "Companion", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeCountSettings {
    public static final String PROPERTY_TRIGGER_AUTO_FOCUS_DELAY = "trigger_auto_focus_delay";
    public static final String PROPERTY_TRIGGER_AUTO_FOCUS_ON_SHUTTER = "trigger_auto_focus_on_shutter";
    public static final String PROPERTY_USE_IMU_DATA = "use_imu_data";
    public static final long TRIGGER_AUTO_FOCUS_DELAY_DEFAULT = 100;
    public static final boolean TRIGGER_AUTO_FOCUS_ON_SHUTTER_DEFAULT = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeCountSettingsProxyAdapter f3835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3837c;

    public BarcodeCountSettings() {
        NativeBarcodeCountSettings impl = NativeBarcodeCountSettings.create();
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f3835a = new BarcodeCountSettingsProxyAdapter(impl);
        this.f3836b = true;
        this.f3837c = 100L;
    }

    public final Object getProperty(String name) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(name, "name");
        int iHashCode = name.hashCode();
        BarcodeCountSettingsProxyAdapter barcodeCountSettingsProxyAdapter = this.f3835a;
        if (iHashCode != -1145110768) {
            if (iHashCode != -371273613) {
                if (iHashCode == 1444281501 && name.equals(PROPERTY_TRIGGER_AUTO_FOCUS_ON_SHUTTER)) {
                    return Boolean.valueOf(this.f3836b);
                }
            } else if (name.equals(PROPERTY_TRIGGER_AUTO_FOCUS_DELAY)) {
                return Long.valueOf(this.f3837c);
            }
        } else if (name.equals(PROPERTY_USE_IMU_DATA)) {
            return Boolean.valueOf(barcodeCountSettingsProxyAdapter.f3838a.getShouldUseIMUData());
        }
        Integer intProperty = barcodeCountSettingsProxyAdapter.f3838a.getIntProperty(name);
        if (intProperty != null) {
            iIntValue = intProperty.intValue();
        } else {
            Boolean boolProperty = barcodeCountSettingsProxyAdapter.f3838a.getBoolProperty(name);
            Integer numValueOf = boolProperty != null ? Integer.valueOf(Boolean.compare(boolProperty.booleanValue(), false)) : null;
            iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        }
        return Integer.valueOf(iIntValue);
    }
}
