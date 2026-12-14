package com.amazon.rabbit.smartpackage.bric;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartPackageViewState.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState;", "", "Instructions", "Loading", "QrCodes", "Error", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$Error;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$Instructions;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$Loading;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$QrCodes;", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SmartPackageViewState {

    /* JADX INFO: compiled from: SmartPackageViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$Error;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error implements SmartPackageViewState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Error);
        }

        public int hashCode() {
            return 1245305119;
        }

        public String toString() {
            return "Error";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$Instructions;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState;", "qrCodeCount", "", "<init>", "(I)V", "getQrCodeCount", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Instructions implements SmartPackageViewState {
        public static final int $stable = 0;
        private final int qrCodeCount;

        public Instructions(int i2) {
            this.qrCodeCount = i2;
        }

        public static /* synthetic */ Instructions copy$default(Instructions instructions, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = instructions.qrCodeCount;
            }
            return instructions.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getQrCodeCount() {
            return this.qrCodeCount;
        }

        public final Instructions copy(int qrCodeCount) {
            return new Instructions(qrCodeCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Instructions) && this.qrCodeCount == ((Instructions) other).qrCodeCount;
        }

        public final int getQrCodeCount() {
            return this.qrCodeCount;
        }

        public int hashCode() {
            return Integer.hashCode(this.qrCodeCount);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.qrCodeCount, "Instructions(qrCodeCount=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$Loading;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Loading implements SmartPackageViewState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 257982099;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J#\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState$QrCodes;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewState;", "bitmaps", "", "Landroid/graphics/Bitmap;", "currentIndex", "", "<init>", "(Ljava/util/List;I)V", "getBitmaps", "()Ljava/util/List;", "getCurrentIndex", "()I", "total", "getTotal", "current", "getCurrent", "()Landroid/graphics/Bitmap;", "hasPrevious", "", "getHasPrevious", "()Z", "hasNext", "getHasNext", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class QrCodes implements SmartPackageViewState {
        public static final int $stable = 8;
        private final List<Bitmap> bitmaps;
        private final int currentIndex;

        public QrCodes(List<Bitmap> bitmaps, int i2) {
            Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
            this.bitmaps = bitmaps;
            this.currentIndex = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QrCodes copy$default(QrCodes qrCodes, List list, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = qrCodes.bitmaps;
            }
            if ((i3 & 2) != 0) {
                i2 = qrCodes.currentIndex;
            }
            return qrCodes.copy(list, i2);
        }

        public final List<Bitmap> component1() {
            return this.bitmaps;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCurrentIndex() {
            return this.currentIndex;
        }

        public final QrCodes copy(List<Bitmap> bitmaps, int currentIndex) {
            Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
            return new QrCodes(bitmaps, currentIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QrCodes)) {
                return false;
            }
            QrCodes qrCodes = (QrCodes) other;
            return Intrinsics.areEqual(this.bitmaps, qrCodes.bitmaps) && this.currentIndex == qrCodes.currentIndex;
        }

        public final List<Bitmap> getBitmaps() {
            return this.bitmaps;
        }

        public final Bitmap getCurrent() {
            return this.bitmaps.get(this.currentIndex);
        }

        public final int getCurrentIndex() {
            return this.currentIndex;
        }

        public final boolean getHasNext() {
            return this.currentIndex < this.bitmaps.size() - 1;
        }

        public final boolean getHasPrevious() {
            return this.currentIndex > 0;
        }

        public final int getTotal() {
            return this.bitmaps.size();
        }

        public int hashCode() {
            return Integer.hashCode(this.currentIndex) + (this.bitmaps.hashCode() * 31);
        }

        public String toString() {
            return "QrCodes(bitmaps=" + this.bitmaps + ", currentIndex=" + this.currentIndex + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
