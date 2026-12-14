package com.amazon.bunny.datamodels.feature;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.bunny.datamodels.feature.-FeatureOuterClassBuilders, reason: invalid class name */
/* JADX INFO: compiled from: FeatureOuterClassBuilders.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;", "Lkotlin/Function1;", "Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature$Builder;", "", "block", "copy", "(Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;", "other", "plus", "(Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;)Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;", "orDefault", "(Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;)Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;", "Feature", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;", "BunnyDataModelsAndroid"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FeatureOuterClassBuilders {
    public static final FeatureOuterClass.Feature Feature(Function1<? super FeatureOuterClass.Feature.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        FeatureOuterClass.Feature.Builder builderNewBuilder = FeatureOuterClass.Feature.newBuilder();
        block.invoke(builderNewBuilder);
        FeatureOuterClass.Feature featureBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(featureBuild, "newBuilder().apply(block).build()");
        return featureBuild;
    }

    public static final FeatureOuterClass.Feature copy(FeatureOuterClass.Feature feature, Function1<? super FeatureOuterClass.Feature.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(feature, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        FeatureOuterClass.Feature.Builder builder = feature.toBuilder();
        block.invoke(builder);
        FeatureOuterClass.Feature featureBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(featureBuild, "this.toBuilder().apply(block).build()");
        return featureBuild;
    }

    public static final FeatureOuterClass.Feature orDefault(FeatureOuterClass.Feature feature) {
        if (feature != null) {
            return feature;
        }
        FeatureOuterClass.Feature defaultInstance = FeatureOuterClass.Feature.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance()");
        return defaultInstance;
    }

    public static final FeatureOuterClass.Feature plus(FeatureOuterClass.Feature feature, FeatureOuterClass.Feature other) {
        Intrinsics.checkNotNullParameter(feature, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        FeatureOuterClass.Feature featureBuild = feature.toBuilder().mergeFrom(other).build();
        Intrinsics.checkNotNullExpressionValue(featureBuild, "this.toBuilder().mergeFrom(other).build()");
        return featureBuild;
    }
}
