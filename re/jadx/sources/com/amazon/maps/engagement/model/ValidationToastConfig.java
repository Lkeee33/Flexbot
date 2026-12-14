package com.amazon.maps.engagement.model;

import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationToastConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/maps/engagement/model/ValidationToastConfig;", "Landroid/os/Parcelable;", "title", "", "message", "timeout", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;D)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getTimeout", "()D", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidationToastConfig implements Parcelable {
    private final String message;
    private final double timeout;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ValidationToastConfig> CREATOR = new Creator();
    private static final ValidationToastConfig defaultMinimumHours = new ValidationToastConfig("Invalid Hours Duration", "Each open day must have at least 3 hours between opening and closing times. Please adjust your hours.", 4.0d);
    private static final ValidationToastConfig defaultMinimumOpenDays = new ValidationToastConfig("Insufficient Open Days", "The business must be open at least 3 days per week. Please adjust your hours accordingly.", 4.0d);
    private static final ValidationToastConfig mediaTooOld = new ValidationToastConfig("Photo is too old", "Please select a photo taken within the last 30 days.", 4.0d);

    /* JADX INFO: compiled from: ValidationToastConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/maps/engagement/model/ValidationToastConfig$Companion;", "", "<init>", "()V", "defaultMinimumHours", "Lcom/amazon/maps/engagement/model/ValidationToastConfig;", "getDefaultMinimumHours", "()Lcom/amazon/maps/engagement/model/ValidationToastConfig;", "defaultMinimumOpenDays", "getDefaultMinimumOpenDays", "mediaTooOld", "getMediaTooOld", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ValidationToastConfig getDefaultMinimumHours() {
            return ValidationToastConfig.defaultMinimumHours;
        }

        public final ValidationToastConfig getDefaultMinimumOpenDays() {
            return ValidationToastConfig.defaultMinimumOpenDays;
        }

        public final ValidationToastConfig getMediaTooOld() {
            return ValidationToastConfig.mediaTooOld;
        }
    }

    /* JADX INFO: compiled from: ValidationToastConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ValidationToastConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ValidationToastConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ValidationToastConfig(parcel.readString(), parcel.readString(), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ValidationToastConfig[] newArray(int i2) {
            return new ValidationToastConfig[i2];
        }
    }

    public ValidationToastConfig(String title, String message, double d2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        this.title = title;
        this.message = message;
        this.timeout = d2;
    }

    public /* synthetic */ ValidationToastConfig(String str, String str2, double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? 4.0d : d2);
    }

    public static /* synthetic */ ValidationToastConfig copy$default(ValidationToastConfig validationToastConfig, String str, String str2, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = validationToastConfig.title;
        }
        if ((i2 & 2) != 0) {
            str2 = validationToastConfig.message;
        }
        if ((i2 & 4) != 0) {
            d2 = validationToastConfig.timeout;
        }
        return validationToastConfig.copy(str, str2, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTimeout() {
        return this.timeout;
    }

    public final ValidationToastConfig copy(String title, String message, double timeout) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        return new ValidationToastConfig(title, message, timeout);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationToastConfig)) {
            return false;
        }
        ValidationToastConfig validationToastConfig = (ValidationToastConfig) other;
        return Intrinsics.areEqual(this.title, validationToastConfig.title) && Intrinsics.areEqual(this.message, validationToastConfig.message) && Double.compare(this.timeout, validationToastConfig.timeout) == 0;
    }

    public final String getMessage() {
        return this.message;
    }

    public final double getTimeout() {
        return this.timeout;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Double.hashCode(this.timeout) + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.message);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.message;
        return zzbe$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ValidationToastConfig(title=", str, ", message=", str2, ", timeout="), this.timeout, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.message);
        dest.writeDouble(this.timeout);
    }
}
