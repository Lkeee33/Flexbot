package com.microblink.blinkid.core.settings;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import com.microblink.blinkid.core.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/microblink/blinkid/core/settings/RecognitionModeFilter;", "Landroid/os/Parcelable;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RecognitionModeFilter implements Parcelable {
    public static final Parcelable.Creator<RecognitionModeFilter> CREATOR = new Creator();
    public final boolean enableBarcodeId;
    public final boolean enableFullDocumentRecognition;
    public final boolean enableMrzId;
    public final boolean enableMrzPassport;
    public final boolean enableMrzVisa;
    public final boolean enablePhotoId;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RecognitionModeFilter> {
        @Override // android.os.Parcelable.Creator
        public final RecognitionModeFilter createFromParcel(Parcel parcel) {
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
            return new RecognitionModeFilter(z2, z3, z3, z3, z3, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final RecognitionModeFilter[] newArray(int i2) {
            return new RecognitionModeFilter[i2];
        }
    }

    public RecognitionModeFilter() {
        this(0);
    }

    public /* synthetic */ RecognitionModeFilter(int i2) {
        this(true, true, true, true, true, true);
    }

    public RecognitionModeFilter(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.enableMrzId = z2;
        this.enableMrzVisa = z3;
        this.enableMrzPassport = z4;
        this.enablePhotoId = z5;
        this.enableBarcodeId = z6;
        this.enableFullDocumentRecognition = z7;
    }

    public static RecognitionModeFilter copy$default(RecognitionModeFilter recognitionModeFilter, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = recognitionModeFilter.enableMrzId;
        }
        if ((i2 & 2) != 0) {
            z3 = recognitionModeFilter.enableMrzVisa;
        }
        if ((i2 & 4) != 0) {
            z4 = recognitionModeFilter.enableMrzPassport;
        }
        if ((i2 & 8) != 0) {
            z5 = recognitionModeFilter.enablePhotoId;
        }
        if ((i2 & 16) != 0) {
            z6 = recognitionModeFilter.enableBarcodeId;
        }
        if ((i2 & 32) != 0) {
            z7 = recognitionModeFilter.enableFullDocumentRecognition;
        }
        boolean z8 = z7;
        recognitionModeFilter.getClass();
        boolean z9 = z6;
        boolean z10 = z4;
        return new RecognitionModeFilter(z2, z3, z10, z5, z9, z8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecognitionModeFilter)) {
            return false;
        }
        RecognitionModeFilter recognitionModeFilter = (RecognitionModeFilter) obj;
        return this.enableMrzId == recognitionModeFilter.enableMrzId && this.enableMrzVisa == recognitionModeFilter.enableMrzVisa && this.enableMrzPassport == recognitionModeFilter.enableMrzPassport && this.enablePhotoId == recognitionModeFilter.enablePhotoId && this.enableBarcodeId == recognitionModeFilter.enableBarcodeId && this.enableFullDocumentRecognition == recognitionModeFilter.enableFullDocumentRecognition;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.enableFullDocumentRecognition) + b.a(this.enableBarcodeId, b.a(this.enablePhotoId, b.a(this.enableMrzPassport, b.a(this.enableMrzVisa, Boolean.hashCode(this.enableMrzId) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecognitionModeFilter(enableMrzId=");
        sb.append(this.enableMrzId);
        sb.append(", enableMrzVisa=");
        sb.append(this.enableMrzVisa);
        sb.append(", enableMrzPassport=");
        sb.append(this.enableMrzPassport);
        sb.append(", enablePhotoId=");
        sb.append(this.enablePhotoId);
        sb.append(", enableBarcodeId=");
        sb.append(this.enableBarcodeId);
        sb.append(", enableFullDocumentRecognition=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.enableFullDocumentRecognition);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.enableMrzId ? 1 : 0);
        out.writeInt(this.enableMrzVisa ? 1 : 0);
        out.writeInt(this.enableMrzPassport ? 1 : 0);
        out.writeInt(this.enablePhotoId ? 1 : 0);
        out.writeInt(this.enableBarcodeId ? 1 : 0);
        out.writeInt(this.enableFullDocumentRecognition ? 1 : 0);
    }
}
