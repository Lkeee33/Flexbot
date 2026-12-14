package com.amazon.rabbit.android.motivation.data.model;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterMotivationalContentDataModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0015\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/model/Conditions;", "", "queries", "", "Lcom/amazon/rabbit/android/motivation/data/model/Query;", "stopCompletionConstraint", "Lcom/amazon/rabbit/android/motivation/data/model/StopCompletionConstraint;", "maxRetries", "", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/motivation/data/model/StopCompletionConstraint;Ljava/lang/Integer;)V", "getQueries", "()Ljava/util/List;", "getStopCompletionConstraint", "()Lcom/amazon/rabbit/android/motivation/data/model/StopCompletionConstraint;", "getMaxRetries", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Lcom/amazon/rabbit/android/motivation/data/model/StopCompletionConstraint;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/motivation/data/model/Conditions;", "equals", "", "other", "hashCode", "toString", "", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Conditions {
    private final Integer maxRetries;
    private final List<Query> queries;
    private final StopCompletionConstraint stopCompletionConstraint;

    public Conditions(List<Query> list, StopCompletionConstraint stopCompletionConstraint, Integer num) {
        this.queries = list;
        this.stopCompletionConstraint = stopCompletionConstraint;
        this.maxRetries = num;
    }

    public /* synthetic */ Conditions(List list, StopCompletionConstraint stopCompletionConstraint, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, stopCompletionConstraint, (i2 & 4) != 0 ? null : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Conditions copy$default(Conditions conditions, List list, StopCompletionConstraint stopCompletionConstraint, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = conditions.queries;
        }
        if ((i2 & 2) != 0) {
            stopCompletionConstraint = conditions.stopCompletionConstraint;
        }
        if ((i2 & 4) != 0) {
            num = conditions.maxRetries;
        }
        return conditions.copy(list, stopCompletionConstraint, num);
    }

    public final List<Query> component1() {
        return this.queries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StopCompletionConstraint getStopCompletionConstraint() {
        return this.stopCompletionConstraint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxRetries() {
        return this.maxRetries;
    }

    public final Conditions copy(List<Query> queries, StopCompletionConstraint stopCompletionConstraint, Integer maxRetries) {
        return new Conditions(queries, stopCompletionConstraint, maxRetries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conditions)) {
            return false;
        }
        Conditions conditions = (Conditions) other;
        return Intrinsics.areEqual(this.queries, conditions.queries) && Intrinsics.areEqual(this.stopCompletionConstraint, conditions.stopCompletionConstraint) && Intrinsics.areEqual(this.maxRetries, conditions.maxRetries);
    }

    public final Integer getMaxRetries() {
        return this.maxRetries;
    }

    public final List<Query> getQueries() {
        return this.queries;
    }

    public final StopCompletionConstraint getStopCompletionConstraint() {
        return this.stopCompletionConstraint;
    }

    public int hashCode() {
        List<Query> list = this.queries;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        StopCompletionConstraint stopCompletionConstraint = this.stopCompletionConstraint;
        int iHashCode2 = (iHashCode + (stopCompletionConstraint == null ? 0 : stopCompletionConstraint.hashCode())) * 31;
        Integer num = this.maxRetries;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        List<Query> list = this.queries;
        StopCompletionConstraint stopCompletionConstraint = this.stopCompletionConstraint;
        Integer num = this.maxRetries;
        StringBuilder sb = new StringBuilder("Conditions(queries=");
        sb.append(list);
        sb.append(", stopCompletionConstraint=");
        sb.append(stopCompletionConstraint);
        sb.append(", maxRetries=");
        return Transition$$ExternalSyntheticLambda2.m(sb, num, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
