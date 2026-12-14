package com.amazon.maps.engagement.model.contextualfeedback;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextualFeedbackMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006$"}, d2 = {"Lcom/amazon/maps/engagement/model/contextualfeedback/ContextualFeedbackMetadata;", "Landroid/os/Parcelable;", "mapCaptureURL", "", "stylesheetUrl", "stylesheetVersion", "feedbackCategoriesVersion", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getMapCaptureURL", "()Ljava/lang/String;", "getStylesheetUrl", "getStylesheetVersion", "getFeedbackCategoriesVersion", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/amazon/maps/engagement/model/contextualfeedback/ContextualFeedbackMetadata;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContextualFeedbackMetadata implements Parcelable {
    public static final Parcelable.Creator<ContextualFeedbackMetadata> CREATOR = new Creator();
    private final Double feedbackCategoriesVersion;
    private final String mapCaptureURL;
    private final String stylesheetUrl;
    private final String stylesheetVersion;

    /* JADX INFO: compiled from: ContextualFeedbackMetadata.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ContextualFeedbackMetadata> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ContextualFeedbackMetadata createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ContextualFeedbackMetadata(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ContextualFeedbackMetadata[] newArray(int i2) {
            return new ContextualFeedbackMetadata[i2];
        }
    }

    public ContextualFeedbackMetadata(String str, String str2, String str3, Double d2) {
        this.mapCaptureURL = str;
        this.stylesheetUrl = str2;
        this.stylesheetVersion = str3;
        this.feedbackCategoriesVersion = d2;
    }

    public /* synthetic */ ContextualFeedbackMetadata(String str, String str2, String str3, Double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : d2);
    }

    public static /* synthetic */ ContextualFeedbackMetadata copy$default(ContextualFeedbackMetadata contextualFeedbackMetadata, String str, String str2, String str3, Double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = contextualFeedbackMetadata.mapCaptureURL;
        }
        if ((i2 & 2) != 0) {
            str2 = contextualFeedbackMetadata.stylesheetUrl;
        }
        if ((i2 & 4) != 0) {
            str3 = contextualFeedbackMetadata.stylesheetVersion;
        }
        if ((i2 & 8) != 0) {
            d2 = contextualFeedbackMetadata.feedbackCategoriesVersion;
        }
        return contextualFeedbackMetadata.copy(str, str2, str3, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMapCaptureURL() {
        return this.mapCaptureURL;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStylesheetUrl() {
        return this.stylesheetUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStylesheetVersion() {
        return this.stylesheetVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getFeedbackCategoriesVersion() {
        return this.feedbackCategoriesVersion;
    }

    public final ContextualFeedbackMetadata copy(String mapCaptureURL, String stylesheetUrl, String stylesheetVersion, Double feedbackCategoriesVersion) {
        return new ContextualFeedbackMetadata(mapCaptureURL, stylesheetUrl, stylesheetVersion, feedbackCategoriesVersion);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextualFeedbackMetadata)) {
            return false;
        }
        ContextualFeedbackMetadata contextualFeedbackMetadata = (ContextualFeedbackMetadata) other;
        return Intrinsics.areEqual(this.mapCaptureURL, contextualFeedbackMetadata.mapCaptureURL) && Intrinsics.areEqual(this.stylesheetUrl, contextualFeedbackMetadata.stylesheetUrl) && Intrinsics.areEqual(this.stylesheetVersion, contextualFeedbackMetadata.stylesheetVersion) && Intrinsics.areEqual((Object) this.feedbackCategoriesVersion, (Object) contextualFeedbackMetadata.feedbackCategoriesVersion);
    }

    public final Double getFeedbackCategoriesVersion() {
        return this.feedbackCategoriesVersion;
    }

    public final String getMapCaptureURL() {
        return this.mapCaptureURL;
    }

    public final String getStylesheetUrl() {
        return this.stylesheetUrl;
    }

    public final String getStylesheetVersion() {
        return this.stylesheetVersion;
    }

    public int hashCode() {
        String str = this.mapCaptureURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stylesheetUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stylesheetVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d2 = this.feedbackCategoriesVersion;
        return iHashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        String str = this.mapCaptureURL;
        String str2 = this.stylesheetUrl;
        String str3 = this.stylesheetVersion;
        Double d2 = this.feedbackCategoriesVersion;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ContextualFeedbackMetadata(mapCaptureURL=", str, ", stylesheetUrl=", str2, ", stylesheetVersion=");
        sbM.append(str3);
        sbM.append(", feedbackCategoriesVersion=");
        sbM.append(d2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mapCaptureURL);
        dest.writeString(this.stylesheetUrl);
        dest.writeString(this.stylesheetVersion);
        Double d2 = this.feedbackCategoriesVersion;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
    }
}
