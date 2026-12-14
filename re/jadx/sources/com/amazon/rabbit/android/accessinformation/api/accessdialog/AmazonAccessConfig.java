package com.amazon.rabbit.android.accessinformation.api.accessdialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmazonAccessConfig.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\t¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", "Landroid/os/Parcelable;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;)V", "getIngressPoint", "()Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "oneClickExit", "", "getOneClickExit$annotations", "()V", "getOneClickExit", "()Z", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Defaults", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AmazonAccessConfig implements Parcelable {
    public static final Parcelable.Creator<AmazonAccessConfig> CREATOR = new Creator();
    private final AmazonAccessIngressPoint ingressPoint;
    private final boolean oneClickExit;

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AmazonAccessConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AmazonAccessConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AmazonAccessConfig((AmazonAccessIngressPoint) parcel.readParcelable(AmazonAccessConfig.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AmazonAccessConfig[] newArray(int i2) {
            return new AmazonAccessConfig[i2];
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig$Defaults;", "", "<init>", "()V", "CONFIG", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", "getCONFIG", "()Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Defaults {
        public static final Defaults INSTANCE = new Defaults();
        private static final AmazonAccessConfig CONFIG = new AmazonAccessConfig(AmazonAccessIngressPoint.Ignored.INSTANCE);

        private Defaults() {
        }

        public final AmazonAccessConfig getCONFIG() {
            return CONFIG;
        }
    }

    public AmazonAccessConfig(AmazonAccessIngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        this.ingressPoint = ingressPoint;
        this.oneClickExit = ingressPoint.getOneClickExit();
    }

    public static /* synthetic */ AmazonAccessConfig copy$default(AmazonAccessConfig amazonAccessConfig, AmazonAccessIngressPoint amazonAccessIngressPoint, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            amazonAccessIngressPoint = amazonAccessConfig.ingressPoint;
        }
        return amazonAccessConfig.copy(amazonAccessIngressPoint);
    }

    public static /* synthetic */ void getOneClickExit$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AmazonAccessIngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final AmazonAccessConfig copy(AmazonAccessIngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        return new AmazonAccessConfig(ingressPoint);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AmazonAccessConfig) && Intrinsics.areEqual(this.ingressPoint, ((AmazonAccessConfig) other).ingressPoint);
    }

    public final AmazonAccessIngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final boolean getOneClickExit() {
        return this.oneClickExit;
    }

    public int hashCode() {
        return this.ingressPoint.hashCode();
    }

    public String toString() {
        return "AmazonAccessConfig(ingressPoint=" + this.ingressPoint + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.ingressPoint, flags);
    }
}
