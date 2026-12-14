package com.amazon.rabbit.vision.model.recording;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenRecordConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0003J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/vision/model/recording/ScreenRecordConfig;", "Landroid/os/Parcelable;", "resultCode", "", "recordingConfigBundle", "Landroid/content/Intent;", "<init>", "(ILandroid/content/Intent;)V", "getResultCode", "()I", "getRecordingConfigBundle", "()Landroid/content/Intent;", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScreenRecordConfig implements Parcelable {
    public static final Parcelable.Creator<ScreenRecordConfig> CREATOR = new Creator();
    private final Intent recordingConfigBundle;
    private final int resultCode;

    /* JADX INFO: compiled from: ScreenRecordConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScreenRecordConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScreenRecordConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ScreenRecordConfig(parcel.readInt(), (Intent) parcel.readParcelable(ScreenRecordConfig.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScreenRecordConfig[] newArray(int i2) {
            return new ScreenRecordConfig[i2];
        }
    }

    public ScreenRecordConfig(int i2, Intent recordingConfigBundle) {
        Intrinsics.checkNotNullParameter(recordingConfigBundle, "recordingConfigBundle");
        this.resultCode = i2;
        this.recordingConfigBundle = recordingConfigBundle;
    }

    public static /* synthetic */ ScreenRecordConfig copy$default(ScreenRecordConfig screenRecordConfig, int i2, Intent intent, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = screenRecordConfig.resultCode;
        }
        if ((i3 & 2) != 0) {
            intent = screenRecordConfig.recordingConfigBundle;
        }
        return screenRecordConfig.copy(i2, intent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getResultCode() {
        return this.resultCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Intent getRecordingConfigBundle() {
        return this.recordingConfigBundle;
    }

    public final ScreenRecordConfig copy(int resultCode, Intent recordingConfigBundle) {
        Intrinsics.checkNotNullParameter(recordingConfigBundle, "recordingConfigBundle");
        return new ScreenRecordConfig(resultCode, recordingConfigBundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenRecordConfig)) {
            return false;
        }
        ScreenRecordConfig screenRecordConfig = (ScreenRecordConfig) other;
        return this.resultCode == screenRecordConfig.resultCode && Intrinsics.areEqual(this.recordingConfigBundle, screenRecordConfig.recordingConfigBundle);
    }

    public final Intent getRecordingConfigBundle() {
        return this.recordingConfigBundle;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public int hashCode() {
        return this.recordingConfigBundle.hashCode() + (Integer.hashCode(this.resultCode) * 31);
    }

    public String toString() {
        return "ScreenRecordConfig(resultCode=" + this.resultCode + ", recordingConfigBundle=" + this.recordingConfigBundle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.resultCode);
        dest.writeParcelable(this.recordingConfigBundle, flags);
    }
}
