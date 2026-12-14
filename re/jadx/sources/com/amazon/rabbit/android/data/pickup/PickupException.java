package com.amazon.rabbit.android.data.pickup;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupException.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0012\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/data/pickup/PickupException;", "Landroid/os/Parcelable;", "scannableId", "", "exception", "Lcom/amazon/rabbit/android/data/pickup/PackageException;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/pickup/PackageException;)V", "intake", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getScannableId", "()Ljava/lang/String;", "getException", "()Lcom/amazon/rabbit/android/data/pickup/PackageException;", "writeToParcel", "", "out", "flags", "", "describeContents", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupException implements Parcelable {
    public static final int $stable = 0;
    private final PackageException exception;
    private final String scannableId;
    public static final Parcelable.Creator<PickupException> CREATOR = new Parcelable.Creator<PickupException>() { // from class: com.amazon.rabbit.android.data.pickup.PickupException$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PickupException createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PickupException(parcel, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PickupException[] newArray(int size) {
            return new PickupException[size];
        }
    };

    /* JADX WARN: Illegal instructions before constructor call */
    private PickupException(Parcel parcel) {
        String string = parcel.readString();
        string = string == null ? "" : string;
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.amazon.rabbit.android.data.pickup.PackageException");
        this(string, (PackageException) serializable);
    }

    public /* synthetic */ PickupException(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public PickupException(String scannableId, PackageException exception) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.scannableId = scannableId;
        this.exception = exception;
    }

    public static /* synthetic */ PickupException copy$default(PickupException pickupException, String str, PackageException packageException, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pickupException.scannableId;
        }
        if ((i2 & 2) != 0) {
            packageException = pickupException.exception;
        }
        return pickupException.copy(str, packageException);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PackageException getException() {
        return this.exception;
    }

    public final PickupException copy(String scannableId, PackageException exception) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new PickupException(scannableId, exception);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupException)) {
            return false;
        }
        PickupException pickupException = (PickupException) other;
        return Intrinsics.areEqual(this.scannableId, pickupException.scannableId) && this.exception == pickupException.exception;
    }

    public final PackageException getException() {
        return this.exception;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        return this.exception.hashCode() + (this.scannableId.hashCode() * 31);
    }

    public String toString() {
        return "PickupException(scannableId=" + this.scannableId + ", exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.scannableId);
        out.writeSerializable(this.exception);
    }
}
