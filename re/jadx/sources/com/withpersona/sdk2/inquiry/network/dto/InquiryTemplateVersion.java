package com.withpersona.sdk2.inquiry.network.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryTemplateVersion.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/InquiryTemplateVersion;", "Landroid/os/Parcelable;", "Lcom/withpersona/sdk2/inquiry/network/dto/Included;", "Attributes", "InquiryTheme", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InquiryTemplateVersion implements Parcelable, Included {
    public static final Parcelable.Creator<InquiryTemplateVersion> CREATOR = new Creator();
    public final Attributes attributes;
    public final String id;

    /* JADX INFO: compiled from: InquiryTemplateVersion.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/InquiryTemplateVersion$Attributes;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Attributes implements Parcelable {
        public static final Parcelable.Creator<Attributes> CREATOR = new Creator();
        public final InquiryTheme theme;

        /* JADX INFO: compiled from: InquiryTemplateVersion.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Attributes> {
            @Override // android.os.Parcelable.Creator
            public final Attributes createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Attributes(parcel.readInt() == 0 ? null : InquiryTheme.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final Attributes[] newArray(int i2) {
                return new Attributes[i2];
            }
        }

        public Attributes(InquiryTheme inquiryTheme) {
            this.theme = inquiryTheme;
        }

        public static Attributes copy$default(Attributes attributes, InquiryTheme inquiryTheme, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                inquiryTheme = attributes.theme;
            }
            attributes.getClass();
            return new Attributes(inquiryTheme);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Attributes) && Intrinsics.areEqual(this.theme, ((Attributes) obj).theme);
        }

        public final int hashCode() {
            InquiryTheme inquiryTheme = this.theme;
            if (inquiryTheme == null) {
                return 0;
            }
            return inquiryTheme.hashCode();
        }

        public final String toString() {
            return "Attributes(theme=" + this.theme + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            InquiryTheme inquiryTheme = this.theme;
            if (inquiryTheme == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                inquiryTheme.writeToParcel(dest, i2);
            }
        }
    }

    /* JADX INFO: compiled from: InquiryTemplateVersion.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InquiryTemplateVersion> {
        @Override // android.os.Parcelable.Creator
        public final InquiryTemplateVersion createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InquiryTemplateVersion(parcel.readString(), parcel.readInt() == 0 ? null : Attributes.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final InquiryTemplateVersion[] newArray(int i2) {
            return new InquiryTemplateVersion[i2];
        }
    }

    /* JADX INFO: compiled from: InquiryTemplateVersion.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/InquiryTemplateVersion$InquiryTheme;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InquiryTheme implements Parcelable {
        public static final Parcelable.Creator<InquiryTheme> CREATOR = new Creator();
        public final String iconStyle;

        /* JADX INFO: compiled from: InquiryTemplateVersion.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InquiryTheme> {
            @Override // android.os.Parcelable.Creator
            public final InquiryTheme createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new InquiryTheme(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final InquiryTheme[] newArray(int i2) {
                return new InquiryTheme[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InquiryTheme() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public InquiryTheme(String str) {
            this.iconStyle = str;
        }

        public /* synthetic */ InquiryTheme(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str);
        }

        public static InquiryTheme copy$default(InquiryTheme inquiryTheme, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inquiryTheme.iconStyle;
            }
            inquiryTheme.getClass();
            return new InquiryTheme(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InquiryTheme) && Intrinsics.areEqual(this.iconStyle, ((InquiryTheme) obj).iconStyle);
        }

        public final int hashCode() {
            String str = this.iconStyle;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("InquiryTheme(iconStyle=", this.iconStyle, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.iconStyle);
        }
    }

    public InquiryTemplateVersion(String id, Attributes attributes) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.attributes = attributes;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        Attributes attributes = this.attributes;
        if (attributes == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributes.writeToParcel(dest, i2);
        }
    }
}
