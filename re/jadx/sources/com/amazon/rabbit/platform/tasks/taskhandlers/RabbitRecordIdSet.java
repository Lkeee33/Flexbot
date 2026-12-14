package com.amazon.rabbit.platform.tasks.taskhandlers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeleteTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitRecordIdSet;", "", "metadata", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitRecordSetMetadata;", "ids", "", "", "<init>", "(Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitRecordSetMetadata;Ljava/util/List;)V", "getMetadata", "()Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitRecordSetMetadata;", "getIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RabbitRecordIdSet {
    public static final int $stable = 8;
    private final List<String> ids;
    private final RabbitRecordSetMetadata metadata;

    public RabbitRecordIdSet(RabbitRecordSetMetadata metadata, List<String> ids) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.metadata = metadata;
        this.ids = ids;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RabbitRecordIdSet copy$default(RabbitRecordIdSet rabbitRecordIdSet, RabbitRecordSetMetadata rabbitRecordSetMetadata, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rabbitRecordSetMetadata = rabbitRecordIdSet.metadata;
        }
        if ((i2 & 2) != 0) {
            list = rabbitRecordIdSet.ids;
        }
        return rabbitRecordIdSet.copy(rabbitRecordSetMetadata, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RabbitRecordSetMetadata getMetadata() {
        return this.metadata;
    }

    public final List<String> component2() {
        return this.ids;
    }

    public final RabbitRecordIdSet copy(RabbitRecordSetMetadata metadata, List<String> ids) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(ids, "ids");
        return new RabbitRecordIdSet(metadata, ids);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RabbitRecordIdSet)) {
            return false;
        }
        RabbitRecordIdSet rabbitRecordIdSet = (RabbitRecordIdSet) other;
        return Intrinsics.areEqual(this.metadata, rabbitRecordIdSet.metadata) && Intrinsics.areEqual(this.ids, rabbitRecordIdSet.ids);
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public final RabbitRecordSetMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return this.ids.hashCode() + (this.metadata.hashCode() * 31);
    }

    public String toString() {
        return "RabbitRecordIdSet(metadata=" + this.metadata + ", ids=" + this.ids + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
