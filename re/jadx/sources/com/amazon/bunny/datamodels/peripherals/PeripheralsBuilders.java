package com.amazon.bunny.datamodels.peripherals;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.bunny.datamodels.peripherals.-PeripheralsBuilders, reason: invalid class name */
/* JADX INFO: compiled from: PeripheralsBuilders.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;", "Lkotlin/Function1;", "Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral$Builder;", "", "block", "copy", "(Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;", "other", "plus", "(Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;)Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;", "orDefault", "(Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;)Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;", "Peripheral", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/peripherals/Peripherals$Peripheral;", "BunnyDataModelsAndroid"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PeripheralsBuilders {
    public static final Peripherals.Peripheral Peripheral(Function1<? super Peripherals.Peripheral.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Peripherals.Peripheral.Builder builderNewBuilder = Peripherals.Peripheral.newBuilder();
        block.invoke(builderNewBuilder);
        Peripherals.Peripheral peripheralBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(peripheralBuild, "newBuilder().apply(block).build()");
        return peripheralBuild;
    }

    public static final Peripherals.Peripheral copy(Peripherals.Peripheral peripheral, Function1<? super Peripherals.Peripheral.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(peripheral, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Peripherals.Peripheral.Builder builder = peripheral.toBuilder();
        block.invoke(builder);
        Peripherals.Peripheral peripheralBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(peripheralBuild, "this.toBuilder().apply(block).build()");
        return peripheralBuild;
    }

    public static final Peripherals.Peripheral orDefault(Peripherals.Peripheral peripheral) {
        if (peripheral != null) {
            return peripheral;
        }
        Peripherals.Peripheral defaultInstance = Peripherals.Peripheral.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance()");
        return defaultInstance;
    }

    public static final Peripherals.Peripheral plus(Peripherals.Peripheral peripheral, Peripherals.Peripheral other) {
        Intrinsics.checkNotNullParameter(peripheral, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Peripherals.Peripheral peripheralBuild = peripheral.toBuilder().mergeFrom(other).build();
        Intrinsics.checkNotNullExpressionValue(peripheralBuild, "this.toBuilder().mergeFrom(other).build()");
        return peripheralBuild;
    }
}
