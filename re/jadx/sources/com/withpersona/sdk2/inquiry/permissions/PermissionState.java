package com.withpersona.sdk2.inquiry.permissions;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsState.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/permissions/PermissionState;", "Landroid/os/Parcelable;", "permissions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PermissionState implements Parcelable {
    public static final Parcelable.Creator<PermissionState> CREATOR = new Creator();
    public final Permission permission;
    public final PermissionResult result;

    /* JADX INFO: compiled from: PermissionsState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PermissionState> {
        @Override // android.os.Parcelable.Creator
        public final PermissionState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PermissionState(Permission.valueOf(parcel.readString()), PermissionResult.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final PermissionState[] newArray(int i2) {
            return new PermissionState[i2];
        }
    }

    public PermissionState(Permission permission, PermissionResult result) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(result, "result");
        this.permission = permission;
        this.result = result;
    }

    public static PermissionState copy$default(PermissionState permissionState, Permission permission, PermissionResult result, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            permission = permissionState.permission;
        }
        if ((i2 & 2) != 0) {
            result = permissionState.result;
        }
        permissionState.getClass();
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(result, "result");
        return new PermissionState(permission, result);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PermissionState)) {
            return false;
        }
        PermissionState permissionState = (PermissionState) obj;
        return this.permission == permissionState.permission && this.result == permissionState.result;
    }

    public final int hashCode() {
        return this.result.hashCode() + (this.permission.hashCode() * 31);
    }

    public final String toString() {
        return "PermissionState(permission=" + this.permission + ", result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.permission.name());
        dest.writeString(this.result.name());
    }
}
