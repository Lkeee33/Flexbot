package com.amazon.nav.transporter;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transporter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/amazon/nav/transporter/Transporter;", "Landroid/os/Parcelable;", "id", "", "transporterVehicle", "Lcom/amazon/nav/transporter/TransporterVehicle;", "<init>", "(Ljava/lang/String;Lcom/amazon/nav/transporter/TransporterVehicle;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()Ljava/lang/String;", "getTransporterVehicle", "()Lcom/amazon/nav/transporter/TransporterVehicle;", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Transporter implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final TransporterVehicle transporterVehicle;

    /* JADX INFO: renamed from: com.amazon.nav.transporter.Transporter$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Transporter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/nav/transporter/Transporter$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/nav/transporter/Transporter;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/nav/transporter/Transporter;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<Transporter> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Transporter createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Transporter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Transporter[] newArray(int size) {
            return new Transporter[size];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Transporter(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        Parcelable parcelable = parcel.readParcelable(TransporterVehicle.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        this(string, (TransporterVehicle) parcelable);
    }

    public Transporter(String id, TransporterVehicle transporterVehicle) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(transporterVehicle, "transporterVehicle");
        this.id = id;
        this.transporterVehicle = transporterVehicle;
    }

    public /* synthetic */ Transporter(String str, TransporterVehicle transporterVehicle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            transporterVehicle = new TransporterVehicle(null, false, false, null, null, null, 63, null);
        }
        this(str, transporterVehicle);
    }

    public static /* synthetic */ Transporter copy$default(Transporter transporter, String str, TransporterVehicle transporterVehicle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transporter.id;
        }
        if ((i2 & 2) != 0) {
            transporterVehicle = transporter.transporterVehicle;
        }
        return transporter.copy(str, transporterVehicle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TransporterVehicle getTransporterVehicle() {
        return this.transporterVehicle;
    }

    public final Transporter copy(String id, TransporterVehicle transporterVehicle) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(transporterVehicle, "transporterVehicle");
        return new Transporter(id, transporterVehicle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Transporter)) {
            return false;
        }
        Transporter transporter = (Transporter) other;
        return Intrinsics.areEqual(this.id, transporter.id) && Intrinsics.areEqual(this.transporterVehicle, transporter.transporterVehicle);
    }

    public final String getId() {
        return this.id;
    }

    public final TransporterVehicle getTransporterVehicle() {
        return this.transporterVehicle;
    }

    public int hashCode() {
        return this.transporterVehicle.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return "Transporter(id=" + this.id + ", transporterVehicle=" + this.transporterVehicle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeParcelable(this.transporterVehicle, flags);
    }
}
