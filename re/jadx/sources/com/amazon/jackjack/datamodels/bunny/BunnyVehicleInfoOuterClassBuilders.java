package com.amazon.jackjack.datamodels.bunny;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.jackjack.datamodels.bunny.-BunnyVehicleInfoOuterClassBuilders, reason: invalid class name */
/* JADX INFO: compiled from: BunnyVehicleInfoOuterClassBuilders.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;", "Lkotlin/Function1;", "Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo$Builder;", "", "block", "copy", "(Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;Lkotlin/jvm/functions/Function1;)Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;", "other", "plus", "(Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;)Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;", "orDefault", "(Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;)Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;", "BunnyVehicleInfo", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleInfo;", "JackJackDataModelsAndroid"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BunnyVehicleInfoOuterClassBuilders {
    public static final BunnyVehicleInfo BunnyVehicleInfo(Function1<? super BunnyVehicleInfo.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BunnyVehicleInfo.Builder builderNewBuilder = BunnyVehicleInfo.newBuilder();
        block.invoke(builderNewBuilder);
        BunnyVehicleInfo bunnyVehicleInfoBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(bunnyVehicleInfoBuild, "build(...)");
        return bunnyVehicleInfoBuild;
    }

    public static final BunnyVehicleInfo copy(BunnyVehicleInfo bunnyVehicleInfo, Function1<? super BunnyVehicleInfo.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(bunnyVehicleInfo, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        BunnyVehicleInfo.Builder builder = bunnyVehicleInfo.toBuilder();
        block.invoke(builder);
        BunnyVehicleInfo bunnyVehicleInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(bunnyVehicleInfoBuild, "build(...)");
        return bunnyVehicleInfoBuild;
    }

    public static final BunnyVehicleInfo orDefault(BunnyVehicleInfo bunnyVehicleInfo) {
        if (bunnyVehicleInfo != null) {
            return bunnyVehicleInfo;
        }
        BunnyVehicleInfo defaultInstance = BunnyVehicleInfo.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    public static final BunnyVehicleInfo plus(BunnyVehicleInfo bunnyVehicleInfo, BunnyVehicleInfo other) {
        Intrinsics.checkNotNullParameter(bunnyVehicleInfo, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        BunnyVehicleInfo bunnyVehicleInfoBuild = bunnyVehicleInfo.toBuilder().mergeFrom(other).build();
        Intrinsics.checkNotNullExpressionValue(bunnyVehicleInfoBuild, "build(...)");
        return bunnyVehicleInfoBuild;
    }
}
