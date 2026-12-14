package com.amazon.flex.scheduling.validation.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengeType.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0015\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "Landroid/os/Parcelable;", "contextId", "", "<init>", "(Ljava/lang/String;)V", "getContextId", "()Ljava/lang/String;", "WebValidation", "LivenessValidation", "BuseyLivenessValidation", "SentinelLivenessValidation", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType$LivenessValidation;", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType$WebValidation;", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChallengeType implements Parcelable {
    private final String contextId;

    /* JADX INFO: compiled from: ChallengeType.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/ChallengeType$BuseyLivenessValidation;", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType$LivenessValidation;", "livenessChallengeMetadata", "Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "<init>", "(Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;)V", "getLivenessChallengeMetadata", "()Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BuseyLivenessValidation extends LivenessValidation {
        public static final Parcelable.Creator<BuseyLivenessValidation> CREATOR = new Creator();
        private final LivenessChallengeMetadata livenessChallengeMetadata;

        /* JADX INFO: compiled from: ChallengeType.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BuseyLivenessValidation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BuseyLivenessValidation createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new BuseyLivenessValidation(LivenessChallengeMetadata.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BuseyLivenessValidation[] newArray(int i2) {
                return new BuseyLivenessValidation[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BuseyLivenessValidation(LivenessChallengeMetadata livenessChallengeMetadata) {
            super(livenessChallengeMetadata);
            Intrinsics.checkNotNullParameter(livenessChallengeMetadata, "livenessChallengeMetadata");
            this.livenessChallengeMetadata = livenessChallengeMetadata;
        }

        public static /* synthetic */ BuseyLivenessValidation copy$default(BuseyLivenessValidation buseyLivenessValidation, LivenessChallengeMetadata livenessChallengeMetadata, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                livenessChallengeMetadata = buseyLivenessValidation.livenessChallengeMetadata;
            }
            return buseyLivenessValidation.copy(livenessChallengeMetadata);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LivenessChallengeMetadata getLivenessChallengeMetadata() {
            return this.livenessChallengeMetadata;
        }

        public final BuseyLivenessValidation copy(LivenessChallengeMetadata livenessChallengeMetadata) {
            Intrinsics.checkNotNullParameter(livenessChallengeMetadata, "livenessChallengeMetadata");
            return new BuseyLivenessValidation(livenessChallengeMetadata);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BuseyLivenessValidation) && Intrinsics.areEqual(this.livenessChallengeMetadata, ((BuseyLivenessValidation) other).livenessChallengeMetadata);
        }

        @Override // com.amazon.flex.scheduling.validation.models.ChallengeType.LivenessValidation
        public LivenessChallengeMetadata getLivenessChallengeMetadata() {
            return this.livenessChallengeMetadata;
        }

        public int hashCode() {
            return this.livenessChallengeMetadata.hashCode();
        }

        public String toString() {
            return "BuseyLivenessValidation(livenessChallengeMetadata=" + this.livenessChallengeMetadata + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.livenessChallengeMetadata.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: compiled from: ChallengeType.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/ChallengeType$LivenessValidation;", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "livenessChallengeMetadata", "Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "<init>", "(Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;)V", "getLivenessChallengeMetadata", "()Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class LivenessValidation extends ChallengeType {
        private final LivenessChallengeMetadata livenessChallengeMetadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LivenessValidation(LivenessChallengeMetadata livenessChallengeMetadata) {
            super(livenessChallengeMetadata.getValidationId(), null);
            Intrinsics.checkNotNullParameter(livenessChallengeMetadata, "livenessChallengeMetadata");
            this.livenessChallengeMetadata = livenessChallengeMetadata;
        }

        public LivenessChallengeMetadata getLivenessChallengeMetadata() {
            return this.livenessChallengeMetadata;
        }
    }

    /* JADX INFO: compiled from: ChallengeType.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/ChallengeType$SentinelLivenessValidation;", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType$LivenessValidation;", "livenessChallengeMetadata", "Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "<init>", "(Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;)V", "getLivenessChallengeMetadata", "()Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SentinelLivenessValidation extends LivenessValidation {
        public static final Parcelable.Creator<SentinelLivenessValidation> CREATOR = new Creator();
        private final LivenessChallengeMetadata livenessChallengeMetadata;

        /* JADX INFO: compiled from: ChallengeType.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SentinelLivenessValidation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SentinelLivenessValidation createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SentinelLivenessValidation(LivenessChallengeMetadata.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SentinelLivenessValidation[] newArray(int i2) {
                return new SentinelLivenessValidation[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SentinelLivenessValidation(LivenessChallengeMetadata livenessChallengeMetadata) {
            super(livenessChallengeMetadata);
            Intrinsics.checkNotNullParameter(livenessChallengeMetadata, "livenessChallengeMetadata");
            this.livenessChallengeMetadata = livenessChallengeMetadata;
        }

        public static /* synthetic */ SentinelLivenessValidation copy$default(SentinelLivenessValidation sentinelLivenessValidation, LivenessChallengeMetadata livenessChallengeMetadata, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                livenessChallengeMetadata = sentinelLivenessValidation.livenessChallengeMetadata;
            }
            return sentinelLivenessValidation.copy(livenessChallengeMetadata);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LivenessChallengeMetadata getLivenessChallengeMetadata() {
            return this.livenessChallengeMetadata;
        }

        public final SentinelLivenessValidation copy(LivenessChallengeMetadata livenessChallengeMetadata) {
            Intrinsics.checkNotNullParameter(livenessChallengeMetadata, "livenessChallengeMetadata");
            return new SentinelLivenessValidation(livenessChallengeMetadata);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SentinelLivenessValidation) && Intrinsics.areEqual(this.livenessChallengeMetadata, ((SentinelLivenessValidation) other).livenessChallengeMetadata);
        }

        @Override // com.amazon.flex.scheduling.validation.models.ChallengeType.LivenessValidation
        public LivenessChallengeMetadata getLivenessChallengeMetadata() {
            return this.livenessChallengeMetadata;
        }

        public int hashCode() {
            return this.livenessChallengeMetadata.hashCode();
        }

        public String toString() {
            return "SentinelLivenessValidation(livenessChallengeMetadata=" + this.livenessChallengeMetadata + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.livenessChallengeMetadata.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: compiled from: ChallengeType.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/ChallengeType$WebValidation;", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "content", "", "<init>", "(Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WebValidation extends ChallengeType {
        public static final Parcelable.Creator<WebValidation> CREATOR = new Creator();
        private final String content;

        /* JADX INFO: compiled from: ChallengeType.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<WebValidation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WebValidation createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new WebValidation(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WebValidation[] newArray(int i2) {
                return new WebValidation[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public WebValidation(String content) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        public static /* synthetic */ WebValidation copy$default(WebValidation webValidation, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = webValidation.content;
            }
            return webValidation.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public final WebValidation copy(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new WebValidation(content);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebValidation) && Intrinsics.areEqual(this.content, ((WebValidation) other).content);
        }

        public final String getContent() {
            return this.content;
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("WebValidation(content=", this.content, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.content);
        }
    }

    private ChallengeType(String str) {
        this.contextId = str;
    }

    public /* synthetic */ ChallengeType(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, null);
    }

    public /* synthetic */ ChallengeType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getContextId() {
        return this.contextId;
    }
}
