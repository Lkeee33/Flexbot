package com.withpersona.sdk2.inquiry.steps.ui.components;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputSelectBoxComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/Option;", "Landroid/os/Parcelable;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Option implements Parcelable {
    public static final Parcelable.Creator<Option> CREATOR = new Creator();
    public final String leadingImageUrl;
    public final String text;
    public final String value;

    /* JADX INFO: compiled from: InputSelectBoxComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Option> {
        @Override // android.os.Parcelable.Creator
        public final Option createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Option(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Option[] newArray(int i2) {
            return new Option[i2];
        }
    }

    public Option(String text, String value, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(value, "value");
        this.text = text;
        this.value = value;
        this.leadingImageUrl = str;
    }

    public static Option copy$default(Option option, String text, String value, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            text = option.text;
        }
        if ((i2 & 2) != 0) {
            value = option.value;
        }
        if ((i2 & 4) != 0) {
            str = option.leadingImageUrl;
        }
        option.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Option(text, value, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Option)) {
            return false;
        }
        Option option = (Option) obj;
        return Intrinsics.areEqual(this.text, option.text) && Intrinsics.areEqual(this.value, option.value) && Intrinsics.areEqual(this.leadingImageUrl, option.leadingImageUrl);
    }

    public final int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.text.hashCode() * 31, 31, this.value);
        String str = this.leadingImageUrl;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Option(text=", this.text, ", value=", this.value, ", leadingImageUrl="), this.leadingImageUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeString(this.value);
        dest.writeString(this.leadingImageUrl);
    }
}
