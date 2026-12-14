package com.withpersona.sdk2.inquiry.shared.inquiry_session;

import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquirySessionConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/inquiry_session/InquirySessionConfig;", "Landroid/os/Parcelable;", "Companion", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InquirySessionConfig implements Parcelable {
    public final GpsCollectionRequirement gpsCollectionRequirement;
    public final GpsPrecisionRequirement gpsPrecisionRequirement;
    public final PhishingSignalStrictness phishingSignalStrictness;
    public final boolean usePlayIntegrity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final Parcelable.Creator<InquirySessionConfig> CREATOR = new Creator();
    private static final InquirySessionConfig Default = new InquirySessionConfig(GpsCollectionRequirement.NONE, GpsPrecisionRequirement.PRECISE, false, PhishingSignalStrictness.NONE);

    /* JADX INFO: compiled from: InquirySessionConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/inquiry_session/InquirySessionConfig$Companion;", "", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: InquirySessionConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InquirySessionConfig> {
        @Override // android.os.Parcelable.Creator
        public final InquirySessionConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InquirySessionConfig(GpsCollectionRequirement.CREATOR.createFromParcel(parcel), GpsPrecisionRequirement.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, PhishingSignalStrictness.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final InquirySessionConfig[] newArray(int i2) {
            return new InquirySessionConfig[i2];
        }
    }

    public InquirySessionConfig(GpsCollectionRequirement gpsCollectionRequirement, GpsPrecisionRequirement gpsPrecisionRequirement, boolean z2, PhishingSignalStrictness phishingSignalStrictness) {
        Intrinsics.checkNotNullParameter(gpsCollectionRequirement, "gpsCollectionRequirement");
        Intrinsics.checkNotNullParameter(gpsPrecisionRequirement, "gpsPrecisionRequirement");
        Intrinsics.checkNotNullParameter(phishingSignalStrictness, "phishingSignalStrictness");
        this.gpsCollectionRequirement = gpsCollectionRequirement;
        this.gpsPrecisionRequirement = gpsPrecisionRequirement;
        this.usePlayIntegrity = z2;
        this.phishingSignalStrictness = phishingSignalStrictness;
    }

    public static InquirySessionConfig copy$default(InquirySessionConfig inquirySessionConfig, GpsCollectionRequirement gpsCollectionRequirement, GpsPrecisionRequirement gpsPrecisionRequirement, boolean z2, PhishingSignalStrictness phishingSignalStrictness, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gpsCollectionRequirement = inquirySessionConfig.gpsCollectionRequirement;
        }
        if ((i2 & 2) != 0) {
            gpsPrecisionRequirement = inquirySessionConfig.gpsPrecisionRequirement;
        }
        if ((i2 & 4) != 0) {
            z2 = inquirySessionConfig.usePlayIntegrity;
        }
        if ((i2 & 8) != 0) {
            phishingSignalStrictness = inquirySessionConfig.phishingSignalStrictness;
        }
        inquirySessionConfig.getClass();
        Intrinsics.checkNotNullParameter(gpsCollectionRequirement, "gpsCollectionRequirement");
        Intrinsics.checkNotNullParameter(gpsPrecisionRequirement, "gpsPrecisionRequirement");
        Intrinsics.checkNotNullParameter(phishingSignalStrictness, "phishingSignalStrictness");
        return new InquirySessionConfig(gpsCollectionRequirement, gpsPrecisionRequirement, z2, phishingSignalStrictness);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InquirySessionConfig)) {
            return false;
        }
        InquirySessionConfig inquirySessionConfig = (InquirySessionConfig) obj;
        return this.gpsCollectionRequirement == inquirySessionConfig.gpsCollectionRequirement && this.gpsPrecisionRequirement == inquirySessionConfig.gpsPrecisionRequirement && this.usePlayIntegrity == inquirySessionConfig.usePlayIntegrity && this.phishingSignalStrictness == inquirySessionConfig.phishingSignalStrictness;
    }

    public final int hashCode() {
        return this.phishingSignalStrictness.hashCode() + J$$ExternalSyntheticOutline0.m((this.gpsPrecisionRequirement.hashCode() + (this.gpsCollectionRequirement.hashCode() * 31)) * 31, 31, this.usePlayIntegrity);
    }

    public final boolean isDefault() {
        return this == Default;
    }

    public final String toString() {
        return "InquirySessionConfig(gpsCollectionRequirement=" + this.gpsCollectionRequirement + ", gpsPrecisionRequirement=" + this.gpsPrecisionRequirement + ", usePlayIntegrity=" + this.usePlayIntegrity + ", phishingSignalStrictness=" + this.phishingSignalStrictness + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.gpsCollectionRequirement.writeToParcel(dest, i2);
        this.gpsPrecisionRequirement.writeToParcel(dest, i2);
        dest.writeInt(this.usePlayIntegrity ? 1 : 0);
        this.phishingSignalStrictness.writeToParcel(dest, i2);
    }
}
