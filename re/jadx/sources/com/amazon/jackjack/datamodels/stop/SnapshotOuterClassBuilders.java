package com.amazon.jackjack.datamodels.stop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.jackjack.datamodels.stop.-SnapshotOuterClassBuilders, reason: invalid class name */
/* JADX INFO: compiled from: SnapshotOuterClassBuilders.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/amazon/jackjack/datamodels/stop/Snapshot;", "Lkotlin/Function1;", "Lcom/amazon/jackjack/datamodels/stop/Snapshot$Builder;", "", "block", "copy", "(Lcom/amazon/jackjack/datamodels/stop/Snapshot;Lkotlin/jvm/functions/Function1;)Lcom/amazon/jackjack/datamodels/stop/Snapshot;", "other", "plus", "(Lcom/amazon/jackjack/datamodels/stop/Snapshot;Lcom/amazon/jackjack/datamodels/stop/Snapshot;)Lcom/amazon/jackjack/datamodels/stop/Snapshot;", "orDefault", "(Lcom/amazon/jackjack/datamodels/stop/Snapshot;)Lcom/amazon/jackjack/datamodels/stop/Snapshot;", "Snapshot", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/jackjack/datamodels/stop/Snapshot;", "JackJackDataModelsAndroid"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SnapshotOuterClassBuilders {
    public static final Snapshot Snapshot(Function1<? super Snapshot.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Snapshot.Builder builderNewBuilder = Snapshot.newBuilder();
        block.invoke(builderNewBuilder);
        Snapshot snapshotBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(snapshotBuild, "build(...)");
        return snapshotBuild;
    }

    public static final Snapshot copy(Snapshot snapshot, Function1<? super Snapshot.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(snapshot, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Snapshot.Builder builder = snapshot.toBuilder();
        block.invoke(builder);
        Snapshot snapshotBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(snapshotBuild, "build(...)");
        return snapshotBuild;
    }

    public static final Snapshot orDefault(Snapshot snapshot) {
        if (snapshot != null) {
            return snapshot;
        }
        Snapshot defaultInstance = Snapshot.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    public static final Snapshot plus(Snapshot snapshot, Snapshot other) {
        Intrinsics.checkNotNullParameter(snapshot, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Snapshot snapshotBuild = snapshot.toBuilder().mergeFrom(other).build();
        Intrinsics.checkNotNullExpressionValue(snapshotBuild, "build(...)");
        return snapshotBuild;
    }
}
