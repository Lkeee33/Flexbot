package com.withpersona.sdk2.inquiry.selfie;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfieType.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/SelfieType;", "Landroid/os/Parcelable;", "CenterOnly", "ThreePhotos", "ConfigurablePoses", "Lcom/withpersona/sdk2/inquiry/selfie/SelfieType$CenterOnly;", "Lcom/withpersona/sdk2/inquiry/selfie/SelfieType$ConfigurablePoses;", "Lcom/withpersona/sdk2/inquiry/selfie/SelfieType$ThreePhotos;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SelfieType extends Parcelable {

    /* JADX INFO: compiled from: SelfieType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/SelfieType$CenterOnly;", "Lcom/withpersona/sdk2/inquiry/selfie/SelfieType;", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CenterOnly implements SelfieType {
        public static final CenterOnly INSTANCE = new CenterOnly();
        public static final Parcelable.Creator<CenterOnly> CREATOR = new Creator();

        /* JADX INFO: compiled from: SelfieType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CenterOnly> {
            @Override // android.os.Parcelable.Creator
            public final CenterOnly createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return CenterOnly.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final CenterOnly[] newArray(int i2) {
                return new CenterOnly[i2];
            }
        }

        private CenterOnly() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CenterOnly);
        }

        public final int hashCode() {
            return -1563560561;
        }

        public final String toString() {
            return "CenterOnly";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: SelfieType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/SelfieType$ConfigurablePoses;", "Lcom/withpersona/sdk2/inquiry/selfie/SelfieType;", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConfigurablePoses implements SelfieType {
        public static final ConfigurablePoses INSTANCE = new ConfigurablePoses();
        public static final Parcelable.Creator<ConfigurablePoses> CREATOR = new Creator();

        /* JADX INFO: compiled from: SelfieType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ConfigurablePoses> {
            @Override // android.os.Parcelable.Creator
            public final ConfigurablePoses createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ConfigurablePoses.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final ConfigurablePoses[] newArray(int i2) {
                return new ConfigurablePoses[i2];
            }
        }

        private ConfigurablePoses() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ConfigurablePoses);
        }

        public final int hashCode() {
            return -1488281957;
        }

        public final String toString() {
            return "ConfigurablePoses";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: SelfieType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/SelfieType$ThreePhotos;", "Lcom/withpersona/sdk2/inquiry/selfie/SelfieType;", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ThreePhotos implements SelfieType {
        public static final ThreePhotos INSTANCE = new ThreePhotos();
        public static final Parcelable.Creator<ThreePhotos> CREATOR = new Creator();

        /* JADX INFO: compiled from: SelfieType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ThreePhotos> {
            @Override // android.os.Parcelable.Creator
            public final ThreePhotos createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ThreePhotos.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final ThreePhotos[] newArray(int i2) {
                return new ThreePhotos[i2];
            }
        }

        private ThreePhotos() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ThreePhotos);
        }

        public final int hashCode() {
            return 2033787281;
        }

        public final String toString() {
            return "ThreePhotos";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }
}
