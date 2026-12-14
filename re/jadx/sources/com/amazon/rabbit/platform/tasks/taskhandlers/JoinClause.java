package com.amazon.rabbit.platform.tasks.taskhandlers;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/taskhandlers/JoinClause;", "", "joinOperator", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/JoinOperator;", "joinConstraint", "", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/JoinExpression;", "table", "", "<init>", "(Lcom/amazon/rabbit/platform/tasks/taskhandlers/JoinOperator;Ljava/util/List;Ljava/lang/String;)V", "getJoinOperator", "()Lcom/amazon/rabbit/platform/tasks/taskhandlers/JoinOperator;", "getJoinConstraint", "()Ljava/util/List;", "getTable", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JoinClause {
    public static final int $stable = 8;
    private final List<JoinExpression> joinConstraint;
    private final JoinOperator joinOperator;
    private final String table;

    public JoinClause(JoinOperator joinOperator, List<JoinExpression> joinConstraint, String table) {
        Intrinsics.checkNotNullParameter(joinOperator, "joinOperator");
        Intrinsics.checkNotNullParameter(joinConstraint, "joinConstraint");
        Intrinsics.checkNotNullParameter(table, "table");
        this.joinOperator = joinOperator;
        this.joinConstraint = joinConstraint;
        this.table = table;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JoinClause copy$default(JoinClause joinClause, JoinOperator joinOperator, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            joinOperator = joinClause.joinOperator;
        }
        if ((i2 & 2) != 0) {
            list = joinClause.joinConstraint;
        }
        if ((i2 & 4) != 0) {
            str = joinClause.table;
        }
        return joinClause.copy(joinOperator, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JoinOperator getJoinOperator() {
        return this.joinOperator;
    }

    public final List<JoinExpression> component2() {
        return this.joinConstraint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTable() {
        return this.table;
    }

    public final JoinClause copy(JoinOperator joinOperator, List<JoinExpression> joinConstraint, String table) {
        Intrinsics.checkNotNullParameter(joinOperator, "joinOperator");
        Intrinsics.checkNotNullParameter(joinConstraint, "joinConstraint");
        Intrinsics.checkNotNullParameter(table, "table");
        return new JoinClause(joinOperator, joinConstraint, table);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoinClause)) {
            return false;
        }
        JoinClause joinClause = (JoinClause) other;
        return this.joinOperator == joinClause.joinOperator && Intrinsics.areEqual(this.joinConstraint, joinClause.joinConstraint) && Intrinsics.areEqual(this.table, joinClause.table);
    }

    public final List<JoinExpression> getJoinConstraint() {
        return this.joinConstraint;
    }

    public final JoinOperator getJoinOperator() {
        return this.joinOperator;
    }

    public final String getTable() {
        return this.table;
    }

    public int hashCode() {
        return this.table.hashCode() + B$$ExternalSyntheticOutline0.m(this.joinOperator.hashCode() * 31, 31, this.joinConstraint);
    }

    public String toString() {
        JoinOperator joinOperator = this.joinOperator;
        List<JoinExpression> list = this.joinConstraint;
        String str = this.table;
        StringBuilder sb = new StringBuilder("JoinClause(joinOperator=");
        sb.append(joinOperator);
        sb.append(", joinConstraint=");
        sb.append(list);
        sb.append(", table=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
