package com.amazon.jackjack.datamodels.stop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.jackjack.datamodels.stop.-SafetyAlertOuterClassBuilders, reason: invalid class name */
/* JADX INFO: compiled from: SafetyAlertOuterClassBuilders.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;", "Lkotlin/Function1;", "Lcom/amazon/jackjack/datamodels/stop/SafetyAlert$Builder;", "", "block", "copy", "(Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;Lkotlin/jvm/functions/Function1;)Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;", "other", "plus", "(Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;)Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;", "orDefault", "(Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;)Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;", "SafetyAlert", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/jackjack/datamodels/stop/SafetyAlert;", "JackJackDataModelsAndroid"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SafetyAlertOuterClassBuilders {
    public static final SafetyAlert SafetyAlert(Function1<? super SafetyAlert.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SafetyAlert.Builder builderNewBuilder = SafetyAlert.newBuilder();
        block.invoke(builderNewBuilder);
        SafetyAlert safetyAlertBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(safetyAlertBuild, "build(...)");
        return safetyAlertBuild;
    }

    public static final SafetyAlert copy(SafetyAlert safetyAlert, Function1<? super SafetyAlert.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(safetyAlert, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SafetyAlert.Builder builder = safetyAlert.toBuilder();
        block.invoke(builder);
        SafetyAlert safetyAlertBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(safetyAlertBuild, "build(...)");
        return safetyAlertBuild;
    }

    public static final SafetyAlert orDefault(SafetyAlert safetyAlert) {
        if (safetyAlert != null) {
            return safetyAlert;
        }
        SafetyAlert defaultInstance = SafetyAlert.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    public static final SafetyAlert plus(SafetyAlert safetyAlert, SafetyAlert other) {
        Intrinsics.checkNotNullParameter(safetyAlert, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        SafetyAlert safetyAlertBuild = safetyAlert.toBuilder().mergeFrom(other).build();
        Intrinsics.checkNotNullExpressionValue(safetyAlertBuild, "build(...)");
        return safetyAlertBuild;
    }
}
