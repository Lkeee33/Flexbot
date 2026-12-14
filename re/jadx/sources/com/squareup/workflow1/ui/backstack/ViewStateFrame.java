package com.squareup.workflow1.ui.backstack;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewStateFrame.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/squareup/workflow1/ui/backstack/ViewStateFrame;", "Landroid/os/Parcelable;", "CREATOR", "wf1-container-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class ViewStateFrame implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final String key;
    public final SparseArray<Parcelable> viewState;

    /* JADX INFO: renamed from: com.squareup.workflow1.ui.backstack.ViewStateFrame$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ViewStateFrame.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/squareup/workflow1/ui/backstack/ViewStateFrame$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/squareup/workflow1/ui/backstack/ViewStateFrame;", "<init>", "()V", "wf1-container-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ViewStateFrame> {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final ViewStateFrame createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNullExpressionValue(string, "parcel.readString()!!");
            SparseArray sparseArray = parcel.readSparseArray(ViewStateFrame.class.getClassLoader());
            Intrinsics.checkNotNull(sparseArray);
            Intrinsics.checkNotNullExpressionValue(sparseArray, "parcel.readSparseArray<P…class.java.classLoader)!!");
            return new ViewStateFrame(string, sparseArray);
        }

        @Override // android.os.Parcelable.Creator
        public final ViewStateFrame[] newArray(int i2) {
            return new ViewStateFrame[i2];
        }
    }

    public ViewStateFrame(String key, SparseArray<Parcelable> viewState) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.key = key;
        this.viewState = viewState;
    }

    public static ViewStateFrame copy$default(ViewStateFrame viewStateFrame, String key, SparseArray viewState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            key = viewStateFrame.key;
        }
        if ((i2 & 2) != 0) {
            viewState = viewStateFrame.viewState;
        }
        viewStateFrame.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        return new ViewStateFrame(key, viewState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewStateFrame)) {
            return false;
        }
        ViewStateFrame viewStateFrame = (ViewStateFrame) obj;
        return Intrinsics.areEqual(this.key, viewStateFrame.key) && Intrinsics.areEqual(this.viewState, viewStateFrame.viewState);
    }

    public final int hashCode() {
        return this.viewState.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        return "ViewStateFrame(key=" + this.key + ", viewState=" + this.viewState + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.key);
        parcel.writeSparseArray(this.viewState);
    }
}
