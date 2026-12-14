package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$StepBackgroundColorStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$StepBackgroundColorStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$StepBackgroundColorStyle> CREATOR = new Creator();
    public final StyleElements.SimpleElementColor base;
    public final StyleElements.SimpleElementColor modal;
    public final StyleElements.ComplexElementColor option;
    public final StyleElements.SimpleElementColor staticCaptureTips;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$StepBackgroundColorStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepBackgroundColorStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$StepBackgroundColorStyle(parcel.readInt() == 0 ? null : StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.ComplexElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepBackgroundColorStyle[] newArray(int i2) {
            return new StepStyles$StepBackgroundColorStyle[i2];
        }
    }

    public StepStyles$StepBackgroundColorStyle(StyleElements.SimpleElementColor simpleElementColor, StyleElements.SimpleElementColor simpleElementColor2, StyleElements.ComplexElementColor complexElementColor, StyleElements.SimpleElementColor simpleElementColor3) {
        this.base = simpleElementColor;
        this.modal = simpleElementColor2;
        this.option = complexElementColor;
        this.staticCaptureTips = simpleElementColor3;
    }

    public /* synthetic */ StepStyles$StepBackgroundColorStyle(StyleElements.SimpleElementColor simpleElementColor, StyleElements.SimpleElementColor simpleElementColor2, StyleElements.ComplexElementColor complexElementColor, StyleElements.SimpleElementColor simpleElementColor3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(simpleElementColor, (i2 & 2) != 0 ? null : simpleElementColor2, complexElementColor, simpleElementColor3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.SimpleElementColor simpleElementColor = this.base;
        if (simpleElementColor == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor.writeToParcel(dest, i2);
        }
        StyleElements.SimpleElementColor simpleElementColor2 = this.modal;
        if (simpleElementColor2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor2.writeToParcel(dest, i2);
        }
        StyleElements.ComplexElementColor complexElementColor = this.option;
        if (complexElementColor == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            complexElementColor.writeToParcel(dest, i2);
        }
        StyleElements.SimpleElementColor simpleElementColor3 = this.staticCaptureTips;
        if (simpleElementColor3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor3.writeToParcel(dest, i2);
        }
    }
}
