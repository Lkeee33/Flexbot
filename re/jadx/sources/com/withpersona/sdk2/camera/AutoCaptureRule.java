package com.withpersona.sdk2.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoCaptureRule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/withpersona/sdk2/camera/AutoCaptureRule;", "Landroid/os/Parcelable;", "<init>", "()V", "FrontRule", "FrontOrBackRule", "BarcodePdf417Rule", "MrzRule", "TextExtractionRule", "Lcom/withpersona/sdk2/camera/AutoCaptureRule$BarcodePdf417Rule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule$FrontOrBackRule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule$FrontRule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule$MrzRule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule$TextExtractionRule;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AutoCaptureRule implements Parcelable {

    /* JADX INFO: compiled from: AutoCaptureRule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/AutoCaptureRule$BarcodePdf417Rule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BarcodePdf417Rule extends AutoCaptureRule {
        public static final Parcelable.Creator<BarcodePdf417Rule> CREATOR = new Creator();
        public final boolean isRequired;

        /* JADX INFO: compiled from: AutoCaptureRule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BarcodePdf417Rule> {
            @Override // android.os.Parcelable.Creator
            public final BarcodePdf417Rule createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new BarcodePdf417Rule(parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final BarcodePdf417Rule[] newArray(int i2) {
                return new BarcodePdf417Rule[i2];
            }
        }

        public BarcodePdf417Rule() {
            this(false);
        }

        public BarcodePdf417Rule(boolean z2) {
            super(0);
            this.isRequired = z2;
        }

        public static BarcodePdf417Rule copy$default(BarcodePdf417Rule barcodePdf417Rule, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = barcodePdf417Rule.isRequired;
            }
            barcodePdf417Rule.getClass();
            return new BarcodePdf417Rule(z2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BarcodePdf417Rule) && this.isRequired == ((BarcodePdf417Rule) obj).isRequired;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isRequired);
        }

        public final String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("BarcodePdf417Rule(isRequired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isRequired);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isRequired ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: AutoCaptureRule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/AutoCaptureRule$FrontOrBackRule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FrontOrBackRule extends AutoCaptureRule {
        public static final Parcelable.Creator<FrontOrBackRule> CREATOR = new Creator();
        public final boolean isRequired;

        /* JADX INFO: compiled from: AutoCaptureRule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FrontOrBackRule> {
            @Override // android.os.Parcelable.Creator
            public final FrontOrBackRule createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FrontOrBackRule(parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final FrontOrBackRule[] newArray(int i2) {
                return new FrontOrBackRule[i2];
            }
        }

        public FrontOrBackRule() {
            this(false);
        }

        public FrontOrBackRule(boolean z2) {
            super(0);
            this.isRequired = z2;
        }

        public static FrontOrBackRule copy$default(FrontOrBackRule frontOrBackRule, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = frontOrBackRule.isRequired;
            }
            frontOrBackRule.getClass();
            return new FrontOrBackRule(z2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FrontOrBackRule) && this.isRequired == ((FrontOrBackRule) obj).isRequired;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isRequired);
        }

        public final String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("FrontOrBackRule(isRequired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isRequired);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isRequired ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: AutoCaptureRule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/AutoCaptureRule$FrontRule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FrontRule extends AutoCaptureRule {
        public static final Parcelable.Creator<FrontRule> CREATOR = new Creator();
        public final boolean isRequired;

        /* JADX INFO: compiled from: AutoCaptureRule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FrontRule> {
            @Override // android.os.Parcelable.Creator
            public final FrontRule createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FrontRule(parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final FrontRule[] newArray(int i2) {
                return new FrontRule[i2];
            }
        }

        public FrontRule() {
            this(false);
        }

        public FrontRule(boolean z2) {
            super(0);
            this.isRequired = z2;
        }

        public static FrontRule copy$default(FrontRule frontRule, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = frontRule.isRequired;
            }
            frontRule.getClass();
            return new FrontRule(z2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FrontRule) && this.isRequired == ((FrontRule) obj).isRequired;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isRequired);
        }

        public final String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("FrontRule(isRequired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isRequired);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isRequired ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: AutoCaptureRule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/AutoCaptureRule$MrzRule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MrzRule extends AutoCaptureRule {
        public static final Parcelable.Creator<MrzRule> CREATOR = new Creator();
        public final boolean isRequired;

        /* JADX INFO: compiled from: AutoCaptureRule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MrzRule> {
            @Override // android.os.Parcelable.Creator
            public final MrzRule createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MrzRule(parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final MrzRule[] newArray(int i2) {
                return new MrzRule[i2];
            }
        }

        public MrzRule() {
            this(false);
        }

        public MrzRule(boolean z2) {
            super(0);
            this.isRequired = z2;
        }

        public static MrzRule copy$default(MrzRule mrzRule, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = mrzRule.isRequired;
            }
            mrzRule.getClass();
            return new MrzRule(z2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MrzRule) && this.isRequired == ((MrzRule) obj).isRequired;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isRequired);
        }

        public final String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("MrzRule(isRequired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isRequired);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isRequired ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: AutoCaptureRule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/AutoCaptureRule$TextExtractionRule;", "Lcom/withpersona/sdk2/camera/AutoCaptureRule;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextExtractionRule extends AutoCaptureRule {
        public static final Parcelable.Creator<TextExtractionRule> CREATOR = new Creator();
        public final boolean isRequired;

        /* JADX INFO: compiled from: AutoCaptureRule.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TextExtractionRule> {
            @Override // android.os.Parcelable.Creator
            public final TextExtractionRule createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new TextExtractionRule(parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final TextExtractionRule[] newArray(int i2) {
                return new TextExtractionRule[i2];
            }
        }

        public TextExtractionRule() {
            this(false);
        }

        public TextExtractionRule(boolean z2) {
            super(0);
            this.isRequired = z2;
        }

        public static TextExtractionRule copy$default(TextExtractionRule textExtractionRule, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = textExtractionRule.isRequired;
            }
            textExtractionRule.getClass();
            return new TextExtractionRule(z2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TextExtractionRule) && this.isRequired == ((TextExtractionRule) obj).isRequired;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isRequired);
        }

        public final String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("TextExtractionRule(isRequired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isRequired);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isRequired ? 1 : 0);
        }
    }

    private AutoCaptureRule() {
    }

    public /* synthetic */ AutoCaptureRule(int i2) {
        this();
    }
}
