package com.amazon.rabbit.android.data.deviceeligibility;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IneligibilityInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÂ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceModelWarning;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityInfo;", "context", "Landroid/content/Context;", InquiryField.DateField.TYPE, "", EzeAPIConstants.KEY_MANUFACTURER, "model", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "title", "getTitle", "()Ljava/lang/String;", "reason", "getReason", "solution", "getSolution", "warningOnly", "", "getWarningOnly", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceModelWarning extends IneligibilityInfo {
    public static final int $stable = 8;
    private final Context context;
    private final String date;
    private final String manufacturer;
    private final String model;
    private final String reason;
    private final String solution;
    private final String title;
    private final boolean warningOnly;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceModelWarning(Context context, String date, String manufacturer, String model) {
        super(null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        this.context = context;
        this.date = date;
        this.manufacturer = manufacturer;
        this.model = model;
        String string = context.getResources().getString(R.string.device_model_not_eligible_warning_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.title = string;
        String string2 = context.getResources().getString(R.string.device_model_not_eligible_warning_reason, date, manufacturer, model);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.reason = string2;
        String string3 = context.getResources().getString(R.string.device_model_not_eligible_warning_solution);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.solution = string3;
        this.warningOnly = true;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getModel() {
        return this.model;
    }

    public static /* synthetic */ DeviceModelWarning copy$default(DeviceModelWarning deviceModelWarning, Context context, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = deviceModelWarning.context;
        }
        if ((i2 & 2) != 0) {
            str = deviceModelWarning.date;
        }
        if ((i2 & 4) != 0) {
            str2 = deviceModelWarning.manufacturer;
        }
        if ((i2 & 8) != 0) {
            str3 = deviceModelWarning.model;
        }
        return deviceModelWarning.copy(context, str, str2, str3);
    }

    public final DeviceModelWarning copy(Context context, String date, String manufacturer, String model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        return new DeviceModelWarning(context, date, manufacturer, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceModelWarning)) {
            return false;
        }
        DeviceModelWarning deviceModelWarning = (DeviceModelWarning) other;
        return Intrinsics.areEqual(this.context, deviceModelWarning.context) && Intrinsics.areEqual(this.date, deviceModelWarning.date) && Intrinsics.areEqual(this.manufacturer, deviceModelWarning.manufacturer) && Intrinsics.areEqual(this.model, deviceModelWarning.model);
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
        return this.model.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.context.hashCode() * 31, 31, this.date), 31, this.manufacturer);
    }

    public String toString() {
        Context context = this.context;
        String str = this.date;
        String str2 = this.manufacturer;
        String str3 = this.model;
        StringBuilder sb = new StringBuilder("DeviceModelWarning(context=");
        sb.append(context);
        sb.append(", date=");
        sb.append(str);
        sb.append(", manufacturer=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", model=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
