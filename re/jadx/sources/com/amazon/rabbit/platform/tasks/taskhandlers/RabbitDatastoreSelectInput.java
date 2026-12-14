package com.amazon.rabbit.platform.tasks.taskhandlers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitDatastoreSelectInput;", "", "queries", "", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/Query;", "compoundSelectOperator", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/CompoundSelectOperator;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/platform/tasks/taskhandlers/CompoundSelectOperator;)V", "getQueries", "()Ljava/util/List;", "getCompoundSelectOperator", "()Lcom/amazon/rabbit/platform/tasks/taskhandlers/CompoundSelectOperator;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RabbitDatastoreSelectInput {
    public static final int $stable = 8;
    private final CompoundSelectOperator compoundSelectOperator;
    private final List<Query> queries;

    public RabbitDatastoreSelectInput(List<Query> queries, CompoundSelectOperator compoundSelectOperator) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        this.queries = queries;
        this.compoundSelectOperator = compoundSelectOperator;
    }

    public /* synthetic */ RabbitDatastoreSelectInput(List list, CompoundSelectOperator compoundSelectOperator, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : compoundSelectOperator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RabbitDatastoreSelectInput copy$default(RabbitDatastoreSelectInput rabbitDatastoreSelectInput, List list, CompoundSelectOperator compoundSelectOperator, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = rabbitDatastoreSelectInput.queries;
        }
        if ((i2 & 2) != 0) {
            compoundSelectOperator = rabbitDatastoreSelectInput.compoundSelectOperator;
        }
        return rabbitDatastoreSelectInput.copy(list, compoundSelectOperator);
    }

    public final List<Query> component1() {
        return this.queries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CompoundSelectOperator getCompoundSelectOperator() {
        return this.compoundSelectOperator;
    }

    public final RabbitDatastoreSelectInput copy(List<Query> queries, CompoundSelectOperator compoundSelectOperator) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        return new RabbitDatastoreSelectInput(queries, compoundSelectOperator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RabbitDatastoreSelectInput)) {
            return false;
        }
        RabbitDatastoreSelectInput rabbitDatastoreSelectInput = (RabbitDatastoreSelectInput) other;
        return Intrinsics.areEqual(this.queries, rabbitDatastoreSelectInput.queries) && this.compoundSelectOperator == rabbitDatastoreSelectInput.compoundSelectOperator;
    }

    public final CompoundSelectOperator getCompoundSelectOperator() {
        return this.compoundSelectOperator;
    }

    public final List<Query> getQueries() {
        return this.queries;
    }

    public int hashCode() {
        int iHashCode = this.queries.hashCode() * 31;
        CompoundSelectOperator compoundSelectOperator = this.compoundSelectOperator;
        return iHashCode + (compoundSelectOperator == null ? 0 : compoundSelectOperator.hashCode());
    }

    public String toString() {
        return "RabbitDatastoreSelectInput(queries=" + this.queries + ", compoundSelectOperator=" + this.compoundSelectOperator + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
