package com.amazon.rabbit.android.accessinformation.api.accessdialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DropPointAccessConfig.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/DropPointAccessConfig;", "Landroid/os/Parcelable;", "showDropPointAccess", "", "showSubstopAccess", "<init>", "(ZZ)V", "getShowDropPointAccess", "()Z", "getShowSubstopAccess", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DropPointAccessConfig implements Parcelable {
    public static final Parcelable.Creator<DropPointAccessConfig> CREATOR = new Creator();
    private final boolean showDropPointAccess;
    private final boolean showSubstopAccess;

    /* JADX INFO: compiled from: DropPointAccessConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DropPointAccessConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DropPointAccessConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DropPointAccessConfig(parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DropPointAccessConfig[] newArray(int i2) {
            return new DropPointAccessConfig[i2];
        }
    }

    public DropPointAccessConfig(boolean z2, boolean z3) {
        this.showDropPointAccess = z2;
        this.showSubstopAccess = z3;
    }

    public static /* synthetic */ DropPointAccessConfig copy$default(DropPointAccessConfig dropPointAccessConfig, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = dropPointAccessConfig.showDropPointAccess;
        }
        if ((i2 & 2) != 0) {
            z3 = dropPointAccessConfig.showSubstopAccess;
        }
        return dropPointAccessConfig.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowDropPointAccess() {
        return this.showDropPointAccess;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowSubstopAccess() {
        return this.showSubstopAccess;
    }

    public final DropPointAccessConfig copy(boolean showDropPointAccess, boolean showSubstopAccess) {
        return new DropPointAccessConfig(showDropPointAccess, showSubstopAccess);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropPointAccessConfig)) {
            return false;
        }
        DropPointAccessConfig dropPointAccessConfig = (DropPointAccessConfig) other;
        return this.showDropPointAccess == dropPointAccessConfig.showDropPointAccess && this.showSubstopAccess == dropPointAccessConfig.showSubstopAccess;
    }

    public final boolean getShowDropPointAccess() {
        return this.showDropPointAccess;
    }

    public final boolean getShowSubstopAccess() {
        return this.showSubstopAccess;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showSubstopAccess) + (Boolean.hashCode(this.showDropPointAccess) * 31);
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("DropPointAccessConfig(showDropPointAccess=", ", showSubstopAccess=", CrashDetailKeys.CLOSED_PARENTHESIS, this.showDropPointAccess, this.showSubstopAccess);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.showDropPointAccess ? 1 : 0);
        dest.writeInt(this.showSubstopAccess ? 1 : 0);
    }
}
