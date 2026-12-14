package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingExtension.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", MetricsConstants.ATTR_SDK, "", "activitySessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSdk", "()Ljava/lang/String;", "getActivitySessionId", "OfferMetric", "OfferExtensionMetric", "WorkOfferExtensionMetric", "PushedOfferExtensionMetric", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$OfferExtensionMetric;", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$OfferMetric;", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$PushedOfferExtensionMetric;", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$WorkOfferExtensionMetric;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MetricExtension extends ParcelableSchedulingExtension {
    public static final int $stable = 0;
    private final String activitySessionId;
    private final String sdk;

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$OfferExtensionMetric;", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferExtensionMetric extends MetricExtension {
        private final String sessionId;
        public static final Parcelable.Creator<OfferExtensionMetric> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OfferExtensionMetric> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OfferExtensionMetric createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OfferExtensionMetric(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OfferExtensionMetric[] newArray(int i2) {
                return new OfferExtensionMetric[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferExtensionMetric(String sessionId) {
            super("FSOfferExtension", sessionId, null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getSessionId() {
            return this.sessionId;
        }

        public static /* synthetic */ OfferExtensionMetric copy$default(OfferExtensionMetric offerExtensionMetric, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = offerExtensionMetric.sessionId;
            }
            return offerExtensionMetric.copy(str);
        }

        public final OfferExtensionMetric copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new OfferExtensionMetric(sessionId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferExtensionMetric) && Intrinsics.areEqual(this.sessionId, ((OfferExtensionMetric) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OfferExtensionMetric(sessionId=", this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionId);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$OfferMetric;", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferMetric extends MetricExtension {
        private final String sessionId;
        public static final Parcelable.Creator<OfferMetric> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OfferMetric> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OfferMetric createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OfferMetric(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OfferMetric[] newArray(int i2) {
                return new OfferMetric[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferMetric(String sessionId) {
            super("FSOffers", sessionId, null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getSessionId() {
            return this.sessionId;
        }

        public static /* synthetic */ OfferMetric copy$default(OfferMetric offerMetric, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = offerMetric.sessionId;
            }
            return offerMetric.copy(str);
        }

        public final OfferMetric copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new OfferMetric(sessionId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferMetric) && Intrinsics.areEqual(this.sessionId, ((OfferMetric) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OfferMetric(sessionId=", this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionId);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$PushedOfferExtensionMetric;", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PushedOfferExtensionMetric extends MetricExtension {
        private final String sessionId;
        public static final Parcelable.Creator<PushedOfferExtensionMetric> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PushedOfferExtensionMetric> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PushedOfferExtensionMetric createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PushedOfferExtensionMetric(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PushedOfferExtensionMetric[] newArray(int i2) {
                return new PushedOfferExtensionMetric[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PushedOfferExtensionMetric(String sessionId) {
            super("PushedOfferExtension", sessionId, null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getSessionId() {
            return this.sessionId;
        }

        public static /* synthetic */ PushedOfferExtensionMetric copy$default(PushedOfferExtensionMetric pushedOfferExtensionMetric, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pushedOfferExtensionMetric.sessionId;
            }
            return pushedOfferExtensionMetric.copy(str);
        }

        public final PushedOfferExtensionMetric copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new PushedOfferExtensionMetric(sessionId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PushedOfferExtensionMetric) && Intrinsics.areEqual(this.sessionId, ((PushedOfferExtensionMetric) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PushedOfferExtensionMetric(sessionId=", this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionId);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension$WorkOfferExtensionMetric;", "Lcom/amazon/flex/scheduling/data/offer/model/MetricExtension;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WorkOfferExtensionMetric extends MetricExtension {
        private final String sessionId;
        public static final Parcelable.Creator<WorkOfferExtensionMetric> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<WorkOfferExtensionMetric> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WorkOfferExtensionMetric createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new WorkOfferExtensionMetric(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WorkOfferExtensionMetric[] newArray(int i2) {
                return new WorkOfferExtensionMetric[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WorkOfferExtensionMetric(String sessionId) {
            super("FSWorkOfferExtension", sessionId, null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getSessionId() {
            return this.sessionId;
        }

        public static /* synthetic */ WorkOfferExtensionMetric copy$default(WorkOfferExtensionMetric workOfferExtensionMetric, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = workOfferExtensionMetric.sessionId;
            }
            return workOfferExtensionMetric.copy(str);
        }

        public final WorkOfferExtensionMetric copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new WorkOfferExtensionMetric(sessionId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WorkOfferExtensionMetric) && Intrinsics.areEqual(this.sessionId, ((WorkOfferExtensionMetric) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("WorkOfferExtensionMetric(sessionId=", this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionId);
        }
    }

    private MetricExtension(String str, String str2) {
        super(null);
        this.sdk = str;
        this.activitySessionId = str2;
    }

    public /* synthetic */ MetricExtension(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public final String getActivitySessionId() {
        return this.activitySessionId;
    }

    public final String getSdk() {
        return this.sdk;
    }
}
