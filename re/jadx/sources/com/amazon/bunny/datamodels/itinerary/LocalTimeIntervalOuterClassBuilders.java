package com.amazon.bunny.datamodels.itinerary;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.bunny.datamodels.itinerary.-LocalTimeIntervalOuterClassBuilders, reason: invalid class name */
/* JADX INFO: compiled from: LocalTimeIntervalOuterClassBuilders.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;", "Lkotlin/Function1;", "Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval$Builder;", "", "block", "copy", "(Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;", "other", "plus", "(Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;)Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;", "orDefault", "(Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;)Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;", "LocalTimeInterval", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/itinerary/LocalTimeIntervalOuterClass$LocalTimeInterval;", "BunnyDataModelsAndroid"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocalTimeIntervalOuterClassBuilders {
    public static final LocalTimeIntervalOuterClass.LocalTimeInterval LocalTimeInterval(Function1<? super LocalTimeIntervalOuterClass.LocalTimeInterval.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LocalTimeIntervalOuterClass.LocalTimeInterval.Builder builderNewBuilder = LocalTimeIntervalOuterClass.LocalTimeInterval.newBuilder();
        block.invoke(builderNewBuilder);
        LocalTimeIntervalOuterClass.LocalTimeInterval localTimeIntervalBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(localTimeIntervalBuild, "newBuilder().apply(block).build()");
        return localTimeIntervalBuild;
    }

    public static final LocalTimeIntervalOuterClass.LocalTimeInterval copy(LocalTimeIntervalOuterClass.LocalTimeInterval localTimeInterval, Function1<? super LocalTimeIntervalOuterClass.LocalTimeInterval.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(localTimeInterval, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LocalTimeIntervalOuterClass.LocalTimeInterval.Builder builder = localTimeInterval.toBuilder();
        block.invoke(builder);
        LocalTimeIntervalOuterClass.LocalTimeInterval localTimeIntervalBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(localTimeIntervalBuild, "this.toBuilder().apply(block).build()");
        return localTimeIntervalBuild;
    }

    public static final LocalTimeIntervalOuterClass.LocalTimeInterval orDefault(LocalTimeIntervalOuterClass.LocalTimeInterval localTimeInterval) {
        if (localTimeInterval != null) {
            return localTimeInterval;
        }
        LocalTimeIntervalOuterClass.LocalTimeInterval defaultInstance = LocalTimeIntervalOuterClass.LocalTimeInterval.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance()");
        return defaultInstance;
    }

    public static final LocalTimeIntervalOuterClass.LocalTimeInterval plus(LocalTimeIntervalOuterClass.LocalTimeInterval localTimeInterval, LocalTimeIntervalOuterClass.LocalTimeInterval other) {
        Intrinsics.checkNotNullParameter(localTimeInterval, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        LocalTimeIntervalOuterClass.LocalTimeInterval localTimeIntervalBuild = localTimeInterval.toBuilder().mergeFrom(other).build();
        Intrinsics.checkNotNullExpressionValue(localTimeIntervalBuild, "this.toBuilder().mergeFrom(other).build()");
        return localTimeIntervalBuild;
    }
}
