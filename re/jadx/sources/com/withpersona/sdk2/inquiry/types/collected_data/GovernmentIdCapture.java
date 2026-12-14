package com.withpersona.sdk2.inquiry.types.collected_data;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepData.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/GovernmentIdCapture;", "Landroid/os/Parcelable;", "CaptureMethod", "Side", "Frame", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GovernmentIdCapture implements Parcelable {
    public static final Parcelable.Creator<GovernmentIdCapture> CREATOR = new Creator();
    public final CaptureMethod captureMethod;
    public final List<Frame> frames;
    public final String idClass;
    public final Side side;

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/GovernmentIdCapture$CaptureMethod;", "", "<init>", "(Ljava/lang/String;I)V", "Manual", "Auto", "Upload", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CaptureMethod {
        Manual,
        Auto,
        Upload;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CaptureMethod> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GovernmentIdCapture> {
        @Override // android.os.Parcelable.Creator
        public final GovernmentIdCapture createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Side sideValueOf = Side.valueOf(parcel.readString());
            CaptureMethod captureMethodValueOf = CaptureMethod.valueOf(parcel.readString());
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(Frame.CREATOR, parcel, arrayList, iM, 1);
            }
            return new GovernmentIdCapture(string, sideValueOf, captureMethodValueOf, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final GovernmentIdCapture[] newArray(int i2) {
            return new GovernmentIdCapture[i2];
        }
    }

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/GovernmentIdCapture$Frame;", "Landroid/os/Parcelable;", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Frame implements Parcelable {
        public static final Parcelable.Creator<Frame> CREATOR = new Creator();
        public final File data;
        public final String mimeType;

        /* JADX INFO: compiled from: StepData.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Frame> {
            @Override // android.os.Parcelable.Creator
            public final Frame createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Frame((File) parcel.readSerializable(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Frame[] newArray(int i2) {
                return new Frame[i2];
            }
        }

        public Frame(File data, String mimeType) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.data = data;
            this.mimeType = mimeType;
        }

        public static Frame copy$default(Frame frame, File data, String mimeType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                data = frame.data;
            }
            if ((i2 & 2) != 0) {
                mimeType = frame.mimeType;
            }
            frame.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return new Frame(data, mimeType);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Frame)) {
                return false;
            }
            Frame frame = (Frame) obj;
            return Intrinsics.areEqual(this.data, frame.data) && Intrinsics.areEqual(this.mimeType, frame.mimeType);
        }

        public final int hashCode() {
            return this.mimeType.hashCode() + (this.data.hashCode() * 31);
        }

        public final String toString() {
            return "Frame(data=" + this.data + ", mimeType=" + this.mimeType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.data);
            dest.writeString(this.mimeType);
        }
    }

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/GovernmentIdCapture$Side;", "", "<init>", "(Ljava/lang/String;I)V", "Front", "Back", "FrontAndBack", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Side {
        Front,
        Back,
        FrontAndBack;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Side> getEntries() {
            return $ENTRIES;
        }
    }

    public GovernmentIdCapture(String idClass, Side side, CaptureMethod captureMethod, List<Frame> frames) {
        Intrinsics.checkNotNullParameter(idClass, "idClass");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
        Intrinsics.checkNotNullParameter(frames, "frames");
        this.idClass = idClass;
        this.side = side;
        this.captureMethod = captureMethod;
        this.frames = frames;
    }

    public static GovernmentIdCapture copy$default(GovernmentIdCapture governmentIdCapture, String idClass, Side side, CaptureMethod captureMethod, List frames, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            idClass = governmentIdCapture.idClass;
        }
        if ((i2 & 2) != 0) {
            side = governmentIdCapture.side;
        }
        if ((i2 & 4) != 0) {
            captureMethod = governmentIdCapture.captureMethod;
        }
        if ((i2 & 8) != 0) {
            frames = governmentIdCapture.frames;
        }
        governmentIdCapture.getClass();
        Intrinsics.checkNotNullParameter(idClass, "idClass");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
        Intrinsics.checkNotNullParameter(frames, "frames");
        return new GovernmentIdCapture(idClass, side, captureMethod, frames);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GovernmentIdCapture)) {
            return false;
        }
        GovernmentIdCapture governmentIdCapture = (GovernmentIdCapture) obj;
        return Intrinsics.areEqual(this.idClass, governmentIdCapture.idClass) && this.side == governmentIdCapture.side && this.captureMethod == governmentIdCapture.captureMethod && Intrinsics.areEqual(this.frames, governmentIdCapture.frames);
    }

    public final int hashCode() {
        return this.frames.hashCode() + ((this.captureMethod.hashCode() + ((this.side.hashCode() + (this.idClass.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GovernmentIdCapture(idClass=" + this.idClass + ", side=" + this.side + ", captureMethod=" + this.captureMethod + ", frames=" + this.frames + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.idClass);
        dest.writeString(this.side.name());
        dest.writeString(this.captureMethod.name());
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.frames, dest);
        while (itM.hasNext()) {
            ((Frame) itM.next()).writeToParcel(dest, i2);
        }
    }
}
