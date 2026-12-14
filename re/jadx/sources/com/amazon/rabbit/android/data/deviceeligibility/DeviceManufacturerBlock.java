package com.amazon.rabbit.android.data.deviceeligibility;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IneligibilityInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceManufacturerBlock;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityInfo;", "context", "Landroid/content/Context;", EzeAPIConstants.KEY_MANUFACTURER, "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "title", "getTitle", "()Ljava/lang/String;", "reason", "getReason", "solution", "getSolution", "warningOnly", "", "getWarningOnly", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceManufacturerBlock extends IneligibilityInfo {
    public static final int $stable = 8;
    private final Context context;
    private final String manufacturer;
    private final String reason;
    private final String solution;
    private final String title;
    private final boolean warningOnly;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceManufacturerBlock(Context context, String manufacturer) {
        super(null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        this.context = context;
        this.manufacturer = manufacturer;
        String string = context.getResources().getString(R.string.device_manufacturer_not_eligible_blocking_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.title = string;
        String string2 = context.getResources().getString(R.string.device_manufacturer_not_eligible_blocking_reason, manufacturer);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.reason = string2;
        String string3 = context.getResources().getString(R.string.device_manufacturer_not_eligible_blocking_solution);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.solution = string3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getManufacturer() {
        return this.manufacturer;
    }

    public static /* synthetic */ DeviceManufacturerBlock copy$default(DeviceManufacturerBlock deviceManufacturerBlock, Context context, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = deviceManufacturerBlock.context;
        }
        if ((i2 & 2) != 0) {
            str = deviceManufacturerBlock.manufacturer;
        }
        return deviceManufacturerBlock.copy(context, str);
    }

    public final DeviceManufacturerBlock copy(Context context, String manufacturer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        return new DeviceManufacturerBlock(context, manufacturer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceManufacturerBlock)) {
            return false;
        }
        DeviceManufacturerBlock deviceManufacturerBlock = (DeviceManufacturerBlock) other;
        return Intrinsics.areEqual(this.context, deviceManufacturerBlock.context) && Intrinsics.areEqual(this.manufacturer, deviceManufacturerBlock.manufacturer);
    }

    @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityInfo
    public String getReason() {
        return this.reason;
    }

    @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityInfo
    public String getSolution() {
        return this.solution;
    }

    @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityInfo
    public String getTitle() {
        return this.title;
    }

    @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityInfo
    public boolean getWarningOnly() {
        return this.warningOnly;
    }

    public int hashCode() {
        return this.manufacturer.hashCode() + (this.context.hashCode() * 31);
    }

    public String toString() {
        return "DeviceManufacturerBlock(context=" + this.context + ", manufacturer=" + this.manufacturer + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
