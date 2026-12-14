package com.amazon.rabbit.pickup.routeexception;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: QRCodeUtils.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/pickup/routeexception/QRCodeUtilsDimension;", "", TypedValues.Custom.S_DIMENSION, "", "<init>", "(Ljava/lang/String;II)V", "getDimension", "()I", "defaultScaleFactor", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum QRCodeUtilsDimension {
    defaultScaleFactor(200);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int dimension;

    QRCodeUtilsDimension(int i2) {
        this.dimension = i2;
    }

    public static EnumEntries<QRCodeUtilsDimension> getEntries() {
        return $ENTRIES;
    }

    public final int getDimension() {
        return this.dimension;
    }
}
