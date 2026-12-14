package com.withpersona.sdk2.inquiry.governmentid;

import a.G$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GovernmentIdListAdapter.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/EnabledIdClass;", "Landroid/os/Parcelable;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EnabledIdClass implements Parcelable {
    public static final Parcelable.Creator<EnabledIdClass> CREATOR = new Creator();
    public final IdIcon icon;
    public final IdConfig idConfig;
    public final String name;

    /* JADX INFO: compiled from: GovernmentIdListAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EnabledIdClass> {
        @Override // android.os.Parcelable.Creator
        public final EnabledIdClass createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EnabledIdClass(IdIcon.valueOf(parcel.readString()), IdConfig.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final EnabledIdClass[] newArray(int i2) {
            return new EnabledIdClass[i2];
        }
    }

    public EnabledIdClass(IdIcon icon, IdConfig idConfig, String name) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(idConfig, "idConfig");
        Intrinsics.checkNotNullParameter(name, "name");
        this.icon = icon;
        this.idConfig = idConfig;
        this.name = name;
    }

    public static EnabledIdClass copy$default(EnabledIdClass enabledIdClass, IdIcon icon, IdConfig idConfig, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            icon = enabledIdClass.icon;
        }
        if ((i2 & 2) != 0) {
            idConfig = enabledIdClass.idConfig;
        }
        if ((i2 & 4) != 0) {
            name = enabledIdClass.name;
        }
        enabledIdClass.getClass();
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(idConfig, "idConfig");
        Intrinsics.checkNotNullParameter(name, "name");
        return new EnabledIdClass(icon, idConfig, name);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnabledIdClass)) {
            return false;
        }
        EnabledIdClass enabledIdClass = (EnabledIdClass) obj;
        return this.icon == enabledIdClass.icon && Intrinsics.areEqual(this.idConfig, enabledIdClass.idConfig) && Intrinsics.areEqual(this.name, enabledIdClass.name);
    }

    public final int hashCode() {
        return this.name.hashCode() + ((this.idConfig.hashCode() + (this.icon.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EnabledIdClass(icon=");
        sb.append(this.icon);
        sb.append(", idConfig=");
        sb.append(this.idConfig);
        sb.append(", name=");
        return G$$ExternalSyntheticOutline0.m(sb, this.name, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.icon.name());
        this.idConfig.writeToParcel(dest, i2);
        dest.writeString(this.name);
    }
}
