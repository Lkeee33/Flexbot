package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.PhoneNumberSna;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneNumberSnaComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/PhoneNumberSnaComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/AutoSubmitableComponent;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PhoneNumberSnaComponent implements UiComponent, AutoSubmitableComponent {
    public static final Parcelable.Creator<PhoneNumberSnaComponent> CREATOR = new Creator();
    public final String autoSubmitCountdownText;
    public final Integer autoSubmitIntervalSeconds;
    public final String code;
    public final PhoneNumberSna config;
    public final String errorMessage;
    public final String errorName;
    public final long lastValueUpdateTs;
    public final String name;

    /* JADX INFO: compiled from: PhoneNumberSnaComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PhoneNumberSnaComponent> {
        @Override // android.os.Parcelable.Creator
        public final PhoneNumberSnaComponent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhoneNumberSnaComponent(parcel.readString(), (PhoneNumberSna) parcel.readParcelable(PhoneNumberSnaComponent.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final PhoneNumberSnaComponent[] newArray(int i2) {
            return new PhoneNumberSnaComponent[i2];
        }
    }

    public PhoneNumberSnaComponent(String name, PhoneNumberSna config, String str, String str2, String str3, String str4, Integer num, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        this.name = name;
        this.config = config;
        this.code = str;
        this.errorName = str2;
        this.errorMessage = str3;
        this.autoSubmitCountdownText = str4;
        this.autoSubmitIntervalSeconds = num;
        this.lastValueUpdateTs = j2;
    }

    public static PhoneNumberSnaComponent copy$default(PhoneNumberSnaComponent phoneNumberSnaComponent, String name, PhoneNumberSna config, String str, String str2, String str3, String str4, Integer num, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = phoneNumberSnaComponent.name;
        }
        if ((i2 & 2) != 0) {
            config = phoneNumberSnaComponent.config;
        }
        if ((i2 & 4) != 0) {
            str = phoneNumberSnaComponent.code;
        }
        if ((i2 & 8) != 0) {
            str2 = phoneNumberSnaComponent.errorName;
        }
        if ((i2 & 16) != 0) {
            str3 = phoneNumberSnaComponent.errorMessage;
        }
        if ((i2 & 32) != 0) {
            str4 = phoneNumberSnaComponent.autoSubmitCountdownText;
        }
        if ((i2 & 64) != 0) {
            num = phoneNumberSnaComponent.autoSubmitIntervalSeconds;
        }
        if ((i2 & 128) != 0) {
            j2 = phoneNumberSnaComponent.lastValueUpdateTs;
        }
        long j3 = j2;
        phoneNumberSnaComponent.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        String str5 = str4;
        Integer num2 = num;
        String str6 = str3;
        String str7 = str;
        return new PhoneNumberSnaComponent(name, config, str7, str2, str6, str5, num2, j3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumberSnaComponent)) {
            return false;
        }
        PhoneNumberSnaComponent phoneNumberSnaComponent = (PhoneNumberSnaComponent) obj;
        return Intrinsics.areEqual(this.name, phoneNumberSnaComponent.name) && Intrinsics.areEqual(this.config, phoneNumberSnaComponent.config) && Intrinsics.areEqual(this.code, phoneNumberSnaComponent.code) && Intrinsics.areEqual(this.errorName, phoneNumberSnaComponent.errorName) && Intrinsics.areEqual(this.errorMessage, phoneNumberSnaComponent.errorMessage) && Intrinsics.areEqual(this.autoSubmitCountdownText, phoneNumberSnaComponent.autoSubmitCountdownText) && Intrinsics.areEqual(this.autoSubmitIntervalSeconds, phoneNumberSnaComponent.autoSubmitIntervalSeconds) && this.lastValueUpdateTs == phoneNumberSnaComponent.lastValueUpdateTs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AutoSubmitableComponent
    public final String getAutoSubmitCountdownText() {
        return this.autoSubmitCountdownText;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent
    public final long getLastValueUpdateTs() {
        return this.lastValueUpdateTs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent
    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        int iHashCode = (this.config.hashCode() + (this.name.hashCode() * 31)) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.autoSubmitCountdownText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.autoSubmitIntervalSeconds;
        return Long.hashCode(this.lastValueUpdateTs) + ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhoneNumberSnaComponent(name=");
        sb.append(this.name);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(", code=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.code, ", errorName=", this.errorName, ", errorMessage=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.errorMessage, ", autoSubmitCountdownText=", this.autoSubmitCountdownText, ", autoSubmitIntervalSeconds=");
        sb.append(this.autoSubmitIntervalSeconds);
        sb.append(", lastValueUpdateTs=");
        sb.append(this.lastValueUpdateTs);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }

    public final PhoneNumberSnaComponent updateVerificationResult(String str, String str2, String str3) {
        return copy$default(this, null, null, str, str2, str3, null, 0, 0L, 131, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeParcelable(this.config, i2);
        dest.writeString(this.code);
        dest.writeString(this.errorName);
        dest.writeString(this.errorMessage);
        dest.writeString(this.autoSubmitCountdownText);
        Integer num = this.autoSubmitIntervalSeconds;
        if (num == null) {
            dest.writeInt(0);
        } else {
            EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
        }
        dest.writeLong(this.lastValueUpdateTs);
    }
}
