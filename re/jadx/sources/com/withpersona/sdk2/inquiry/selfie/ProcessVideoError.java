package com.withpersona.sdk2.inquiry.selfie;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.camera.selfie.Pose;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessVideoError.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError;", "Landroid/os/Parcelable;", "RequiredPoseMissing", "VideoAnalysisNotAvailable", "FaceDoesNotMatchConstraints", "TooManyFaces", "ZeroFacesDetected", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$FaceDoesNotMatchConstraints;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$RequiredPoseMissing;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$TooManyFaces;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$VideoAnalysisNotAvailable;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$ZeroFacesDetected;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProcessVideoError extends Parcelable {

    /* JADX INFO: compiled from: ProcessVideoError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$FaceDoesNotMatchConstraints;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError;", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FaceDoesNotMatchConstraints implements ProcessVideoError {
        public static final FaceDoesNotMatchConstraints INSTANCE = new FaceDoesNotMatchConstraints();
        public static final Parcelable.Creator<FaceDoesNotMatchConstraints> CREATOR = new Creator();

        /* JADX INFO: compiled from: ProcessVideoError.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FaceDoesNotMatchConstraints> {
            @Override // android.os.Parcelable.Creator
            public final FaceDoesNotMatchConstraints createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return FaceDoesNotMatchConstraints.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final FaceDoesNotMatchConstraints[] newArray(int i2) {
                return new FaceDoesNotMatchConstraints[i2];
            }
        }

        private FaceDoesNotMatchConstraints() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: ProcessVideoError.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$RequiredPoseMissing;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RequiredPoseMissing implements ProcessVideoError {
        public static final Parcelable.Creator<RequiredPoseMissing> CREATOR = new Creator();
        public final Pose pose;

        /* JADX INFO: compiled from: ProcessVideoError.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RequiredPoseMissing> {
            @Override // android.os.Parcelable.Creator
            public final RequiredPoseMissing createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RequiredPoseMissing(Pose.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final RequiredPoseMissing[] newArray(int i2) {
                return new RequiredPoseMissing[i2];
            }
        }

        public RequiredPoseMissing(Pose pose) {
            Intrinsics.checkNotNullParameter(pose, "pose");
            this.pose = pose;
        }

        public static RequiredPoseMissing copy$default(RequiredPoseMissing requiredPoseMissing, Pose pose, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pose = requiredPoseMissing.pose;
            }
            requiredPoseMissing.getClass();
            Intrinsics.checkNotNullParameter(pose, "pose");
            return new RequiredPoseMissing(pose);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RequiredPoseMissing) && this.pose == ((RequiredPoseMissing) obj).pose;
        }

        public final int hashCode() {
            return this.pose.hashCode();
        }

        public final String toString() {
            return "RequiredPoseMissing(pose=" + this.pose + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.pose.name());
        }
    }

    /* JADX INFO: compiled from: ProcessVideoError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$TooManyFaces;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError;", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TooManyFaces implements ProcessVideoError {
        public static final TooManyFaces INSTANCE = new TooManyFaces();
        public static final Parcelable.Creator<TooManyFaces> CREATOR = new Creator();

        /* JADX INFO: compiled from: ProcessVideoError.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TooManyFaces> {
            @Override // android.os.Parcelable.Creator
            public final TooManyFaces createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return TooManyFaces.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final TooManyFaces[] newArray(int i2) {
                return new TooManyFaces[i2];
            }
        }

        private TooManyFaces() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: ProcessVideoError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$VideoAnalysisNotAvailable;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError;", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VideoAnalysisNotAvailable implements ProcessVideoError {
        public static final VideoAnalysisNotAvailable INSTANCE = new VideoAnalysisNotAvailable();
        public static final Parcelable.Creator<VideoAnalysisNotAvailable> CREATOR = new Creator();

        /* JADX INFO: compiled from: ProcessVideoError.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<VideoAnalysisNotAvailable> {
            @Override // android.os.Parcelable.Creator
            public final VideoAnalysisNotAvailable createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return VideoAnalysisNotAvailable.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final VideoAnalysisNotAvailable[] newArray(int i2) {
                return new VideoAnalysisNotAvailable[i2];
            }
        }

        private VideoAnalysisNotAvailable() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: ProcessVideoError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError$ZeroFacesDetected;", "Lcom/withpersona/sdk2/inquiry/selfie/ProcessVideoError;", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ZeroFacesDetected implements ProcessVideoError {
        public static final ZeroFacesDetected INSTANCE = new ZeroFacesDetected();
        public static final Parcelable.Creator<ZeroFacesDetected> CREATOR = new Creator();

        /* JADX INFO: compiled from: ProcessVideoError.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ZeroFacesDetected> {
            @Override // android.os.Parcelable.Creator
            public final ZeroFacesDetected createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ZeroFacesDetected.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            public final ZeroFacesDetected[] newArray(int i2) {
                return new ZeroFacesDetected[i2];
            }
        }

        private ZeroFacesDetected() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }
}
