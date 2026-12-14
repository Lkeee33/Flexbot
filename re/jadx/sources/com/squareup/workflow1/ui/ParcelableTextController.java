package com.squareup.workflow1.ui;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ParcelableTextController.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/squareup/workflow1/ui/ParcelableTextController;", "Lcom/squareup/workflow1/ui/TextController;", "Landroid/os/Parcelable;", "CREATOR", "wf1-core-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ParcelableTextController implements TextController, Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final /* synthetic */ TextController $$delegate_0;

    /* JADX INFO: renamed from: com.squareup.workflow1.ui.ParcelableTextController$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ParcelableTextController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/squareup/workflow1/ui/ParcelableTextController$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/squareup/workflow1/ui/ParcelableTextController;", "<init>", "()V", "wf1-core-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ParcelableTextController> {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelableTextController createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ParcelableTextController(source);
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelableTextController[] newArray(int i2) {
            return new ParcelableTextController[i2];
        }
    }

    public ParcelableTextController(Parcel parcel) {
        String initialValue = parcel.readString();
        initialValue = initialValue == null ? "" : initialValue;
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        this.$$delegate_0 = TextControllerKt.TextController(initialValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.squareup.workflow1.ui.TextController
    public final Flow<String> getOnTextChanged() {
        return this.$$delegate_0.getOnTextChanged();
    }

    @Override // com.squareup.workflow1.ui.TextController
    public final String getTextValue() {
        return this.$$delegate_0.getTextValue();
    }

    @Override // com.squareup.workflow1.ui.TextController
    public final void setTextValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.$$delegate_0.setTextValue(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.$$delegate_0.getTextValue());
    }
}
