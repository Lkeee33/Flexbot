package com.amazon.rabbit.android.instacheck.bric.reasonselect;

import a.Q$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoFeedbackOverrideOption.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/PhotoFeedbackOverrideOption;", "Landroid/os/Parcelable;", "reasonCode", "", "displayText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReasonCode", "()Ljava/lang/String;", "getDisplayText", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoFeedbackOverrideOption implements Parcelable {
    public static final Parcelable.Creator<PhotoFeedbackOverrideOption> CREATOR = new Creator();
    private final String displayText;
    private final String reasonCode;

    /* JADX INFO: compiled from: PhotoFeedbackOverrideOption.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PhotoFeedbackOverrideOption> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoFeedbackOverrideOption createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhotoFeedbackOverrideOption(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoFeedbackOverrideOption[] newArray(int i2) {
            return new PhotoFeedbackOverrideOption[i2];
        }
    }

    public PhotoFeedbackOverrideOption(String reasonCode, String displayText) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.reasonCode = reasonCode;
        this.displayText = displayText;
    }

    public static /* synthetic */ PhotoFeedbackOverrideOption copy$default(PhotoFeedbackOverrideOption photoFeedbackOverrideOption, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoFeedbackOverrideOption.reasonCode;
        }
        if ((i2 & 2) != 0) {
            str2 = photoFeedbackOverrideOption.displayText;
        }
        return photoFeedbackOverrideOption.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    public final PhotoFeedbackOverrideOption copy(String reasonCode, String displayText) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        return new PhotoFeedbackOverrideOption(reasonCode, displayText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoFeedbackOverrideOption)) {
            return false;
        }
        PhotoFeedbackOverrideOption photoFeedbackOverrideOption = (PhotoFeedbackOverrideOption) other;
        return Intrinsics.areEqual(this.reasonCode, photoFeedbackOverrideOption.reasonCode) && Intrinsics.areEqual(this.displayText, photoFeedbackOverrideOption.displayText);
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public int hashCode() {
        return this.displayText.hashCode() + (this.reasonCode.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("PhotoFeedbackOverrideOption(reasonCode=", this.reasonCode, ", displayText=", this.displayText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.reasonCode);
        dest.writeString(this.displayText);
    }
}
