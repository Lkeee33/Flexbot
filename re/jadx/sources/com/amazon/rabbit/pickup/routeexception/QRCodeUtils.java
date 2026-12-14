package com.amazon.rabbit.pickup.routeexception;

import android.graphics.Bitmap;
import com.amazon.rabbit.android.shared.util.QRCodeGenerator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRCodeUtils.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeexception/QRCodeUtils;", "", "qrCodeData", "", "scale", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getQrCodeData", "()Ljava/lang/String;", "getScale", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "imageByEncoding", "Landroid/graphics/Bitmap;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QRCodeUtils {
    private final String qrCodeData;
    private final Integer scale;

    public QRCodeUtils(String qrCodeData, Integer num) {
        Intrinsics.checkNotNullParameter(qrCodeData, "qrCodeData");
        this.qrCodeData = qrCodeData;
        this.scale = num;
    }

    public /* synthetic */ QRCodeUtils(String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : num);
    }

    public final String getQrCodeData() {
        return this.qrCodeData;
    }

    public final Integer getScale() {
        return this.scale;
    }

    public final Bitmap imageByEncoding() {
        Integer num = this.scale;
        return QRCodeGenerator.INSTANCE.encodeAsBitmap(this.qrCodeData, num != null ? num.intValue() : QRCodeUtilsDimension.defaultScaleFactor.getDimension());
    }
}
