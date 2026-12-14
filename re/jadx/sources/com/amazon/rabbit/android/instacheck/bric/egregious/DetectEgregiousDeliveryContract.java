package com.amazon.rabbit.android.instacheck.bric.egregious;

import a.F$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.machinelearning.ModelDataHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousDeliveryBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0019\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001aJ\u000e\u0010\u001b\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u001cJ\u000e\u0010\u001d\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÀ\u0003¢\u0006\u0004\b \u0010\u0015J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÀ\u0003¢\u0006\u0002\b\"JD\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/egregious/DetectEgregiousDeliveryContract;", "", "modelDataHandler", "Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;", "image", "Landroid/graphics/Bitmap;", "sensorOrientation", "", "timeout", "", "listener", "Lcom/amazon/rabbit/android/instacheck/bric/egregious/DetectEgregiousDeliveryListener;", "<init>", "(Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;Landroid/graphics/Bitmap;ILjava/lang/Double;Lcom/amazon/rabbit/android/instacheck/bric/egregious/DetectEgregiousDeliveryListener;)V", "getModelDataHandler$RabbitAndroidInstaCheck_release", "()Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;", "getImage$RabbitAndroidInstaCheck_release", "()Landroid/graphics/Bitmap;", "getSensorOrientation$RabbitAndroidInstaCheck_release", "()I", "getTimeout$RabbitAndroidInstaCheck_release", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getListener$RabbitAndroidInstaCheck_release", "()Lcom/amazon/rabbit/android/instacheck/bric/egregious/DetectEgregiousDeliveryListener;", "component1", "component1$RabbitAndroidInstaCheck_release", "component2", "component2$RabbitAndroidInstaCheck_release", "component3", "component3$RabbitAndroidInstaCheck_release", "component4", "component4$RabbitAndroidInstaCheck_release", "component5", "component5$RabbitAndroidInstaCheck_release", "copy", "(Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;Landroid/graphics/Bitmap;ILjava/lang/Double;Lcom/amazon/rabbit/android/instacheck/bric/egregious/DetectEgregiousDeliveryListener;)Lcom/amazon/rabbit/android/instacheck/bric/egregious/DetectEgregiousDeliveryContract;", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetectEgregiousDeliveryContract {
    private final Bitmap image;
    private final DetectEgregiousDeliveryListener listener;
    private final ModelDataHandler modelDataHandler;
    private final int sensorOrientation;
    private final Double timeout;

    public DetectEgregiousDeliveryContract(ModelDataHandler modelDataHandler, Bitmap image, int i2, Double d2, DetectEgregiousDeliveryListener detectEgregiousDeliveryListener) {
        Intrinsics.checkNotNullParameter(modelDataHandler, "modelDataHandler");
        Intrinsics.checkNotNullParameter(image, "image");
        this.modelDataHandler = modelDataHandler;
        this.image = image;
        this.sensorOrientation = i2;
        this.timeout = d2;
        this.listener = detectEgregiousDeliveryListener;
    }

    public static /* synthetic */ DetectEgregiousDeliveryContract copy$default(DetectEgregiousDeliveryContract detectEgregiousDeliveryContract, ModelDataHandler modelDataHandler, Bitmap bitmap, int i2, Double d2, DetectEgregiousDeliveryListener detectEgregiousDeliveryListener, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            modelDataHandler = detectEgregiousDeliveryContract.modelDataHandler;
        }
        if ((i3 & 2) != 0) {
            bitmap = detectEgregiousDeliveryContract.image;
        }
        if ((i3 & 4) != 0) {
            i2 = detectEgregiousDeliveryContract.sensorOrientation;
        }
        if ((i3 & 8) != 0) {
            d2 = detectEgregiousDeliveryContract.timeout;
        }
        if ((i3 & 16) != 0) {
            detectEgregiousDeliveryListener = detectEgregiousDeliveryContract.listener;
        }
        DetectEgregiousDeliveryListener detectEgregiousDeliveryListener2 = detectEgregiousDeliveryListener;
        int i4 = i2;
        return detectEgregiousDeliveryContract.copy(modelDataHandler, bitmap, i4, d2, detectEgregiousDeliveryListener2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidInstaCheck_release, reason: from getter */
    public final ModelDataHandler getModelDataHandler() {
        return this.modelDataHandler;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidInstaCheck_release, reason: from getter */
    public final Bitmap getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidInstaCheck_release, reason: from getter */
    public final int getSensorOrientation() {
        return this.sensorOrientation;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidInstaCheck_release, reason: from getter */
    public final Double getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidInstaCheck_release, reason: from getter */
    public final DetectEgregiousDeliveryListener getListener() {
        return this.listener;
    }

    public final DetectEgregiousDeliveryContract copy(ModelDataHandler modelDataHandler, Bitmap image, int sensorOrientation, Double timeout, DetectEgregiousDeliveryListener listener) {
        Intrinsics.checkNotNullParameter(modelDataHandler, "modelDataHandler");
        Intrinsics.checkNotNullParameter(image, "image");
        return new DetectEgregiousDeliveryContract(modelDataHandler, image, sensorOrientation, timeout, listener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectEgregiousDeliveryContract)) {
            return false;
        }
        DetectEgregiousDeliveryContract detectEgregiousDeliveryContract = (DetectEgregiousDeliveryContract) other;
        return Intrinsics.areEqual(this.modelDataHandler, detectEgregiousDeliveryContract.modelDataHandler) && Intrinsics.areEqual(this.image, detectEgregiousDeliveryContract.image) && this.sensorOrientation == detectEgregiousDeliveryContract.sensorOrientation && Intrinsics.areEqual((Object) this.timeout, (Object) detectEgregiousDeliveryContract.timeout) && Intrinsics.areEqual(this.listener, detectEgregiousDeliveryContract.listener);
    }

    public final Bitmap getImage$RabbitAndroidInstaCheck_release() {
        return this.image;
    }

    public final DetectEgregiousDeliveryListener getListener$RabbitAndroidInstaCheck_release() {
        return this.listener;
    }

    public final ModelDataHandler getModelDataHandler$RabbitAndroidInstaCheck_release() {
        return this.modelDataHandler;
    }

    public final int getSensorOrientation$RabbitAndroidInstaCheck_release() {
        return this.sensorOrientation;
    }

    public final Double getTimeout$RabbitAndroidInstaCheck_release() {
        return this.timeout;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.sensorOrientation, (this.image.hashCode() + (this.modelDataHandler.hashCode() * 31)) * 31, 31);
        Double d2 = this.timeout;
        int iHashCode = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        DetectEgregiousDeliveryListener detectEgregiousDeliveryListener = this.listener;
        return iHashCode + (detectEgregiousDeliveryListener != null ? detectEgregiousDeliveryListener.hashCode() : 0);
    }

    public String toString() {
        return "DetectEgregiousDeliveryContract(modelDataHandler=" + this.modelDataHandler + ", image=" + this.image + ", sensorOrientation=" + this.sensorOrientation + ", timeout=" + this.timeout + ", listener=" + this.listener + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
