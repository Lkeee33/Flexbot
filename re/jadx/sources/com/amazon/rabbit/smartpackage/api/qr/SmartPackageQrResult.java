package com.amazon.rabbit.smartpackage.api.qr;

import android.graphics.Bitmap;
import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartPackageQrResult.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrResult$Error;", "Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrResult$Success;", "RabbitAndroidSmartPackageApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SmartPackageQrResult {

    /* JADX INFO: compiled from: SmartPackageQrResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrResult$Error;", "Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidSmartPackageApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends SmartPackageQrResult {
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Error(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SmartPackageQrResult.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J%\u0010\f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrResult$Success;", "Lcom/amazon/rabbit/smartpackage/api/qr/SmartPackageQrResult;", "bitmapsByBuilding", "", "Lcom/amazon/rabbit/smartpackage/api/qr/BuildingPlaceId;", "", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/util/Map;)V", "getBitmapsByBuilding", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackageApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends SmartPackageQrResult {
        private final Map<BuildingPlaceId, List<Bitmap>> bitmapsByBuilding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Success(Map<BuildingPlaceId, ? extends List<Bitmap>> bitmapsByBuilding) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmapsByBuilding, "bitmapsByBuilding");
            this.bitmapsByBuilding = bitmapsByBuilding;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = success.bitmapsByBuilding;
            }
            return success.copy(map);
        }

        public final Map<BuildingPlaceId, List<Bitmap>> component1() {
            return this.bitmapsByBuilding;
        }

        public final Success copy(Map<BuildingPlaceId, ? extends List<Bitmap>> bitmapsByBuilding) {
            Intrinsics.checkNotNullParameter(bitmapsByBuilding, "bitmapsByBuilding");
            return new Success(bitmapsByBuilding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.bitmapsByBuilding, ((Success) other).bitmapsByBuilding);
        }

        public final Map<BuildingPlaceId, List<Bitmap>> getBitmapsByBuilding() {
            return this.bitmapsByBuilding;
        }

        public int hashCode() {
            return this.bitmapsByBuilding.hashCode();
        }

        public String toString() {
            return DoubleList$$ExternalSyntheticOutline1.m("Success(bitmapsByBuilding=", CrashDetailKeys.CLOSED_PARENTHESIS, this.bitmapsByBuilding);
        }
    }

    private SmartPackageQrResult() {
    }

    public /* synthetic */ SmartPackageQrResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
