package com.withpersona.sdk2.inquiry.shared.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationState.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/navigation/NavigationState;", "Landroid/os/Parcelable;", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavigationState implements Parcelable {
    public static final Parcelable.Creator<NavigationState> CREATOR = new Creator();
    public final boolean handleBackPress;
    public final boolean isNavigationEnabled;
    public final boolean showBackButton;
    public final boolean showCancelButton;
    public final boolean showHelpButton;
    public final boolean showNavBar;

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NavigationState> {
        @Override // android.os.Parcelable.Creator
        public final NavigationState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = false;
            boolean z3 = true;
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            if (parcel.readInt() == 0) {
                z3 = z2;
            }
            if (parcel.readInt() == 0) {
                z3 = z2;
            }
            if (parcel.readInt() == 0) {
                z3 = z2;
            }
            if (parcel.readInt() == 0) {
                z3 = z2;
            }
            return new NavigationState(z2, z3, z3, z3, z3, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final NavigationState[] newArray(int i2) {
            return new NavigationState[i2];
        }
    }

    public NavigationState(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.showBackButton = z2;
        this.showCancelButton = z3;
        this.showNavBar = z4;
        this.handleBackPress = z5;
        this.isNavigationEnabled = z6;
        this.showHelpButton = z7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.showBackButton ? 1 : 0);
        dest.writeInt(this.showCancelButton ? 1 : 0);
        dest.writeInt(this.showNavBar ? 1 : 0);
        dest.writeInt(this.handleBackPress ? 1 : 0);
        dest.writeInt(this.isNavigationEnabled ? 1 : 0);
        dest.writeInt(this.showHelpButton ? 1 : 0);
    }
}
