package com.amazon.rabbit.platform.tasks.taskhandlers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/taskhandlers/JoinExpression;", "", "complexExpression", "", "type", "predicate", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/Predicate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/platform/tasks/taskhandlers/Predicate;)V", "getComplexExpression", "()Ljava/lang/String;", "getType", "getPredicate", "()Lcom/amazon/rabbit/platform/tasks/taskhandlers/Predicate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JoinExpression {
    public static final int $stable = 8;
    private final String complexExpression;
    private final Predicate predicate;
    private final String type;

    public JoinExpression(String str, String str2, Predicate predicate) {
        this.complexExpression = str;
        this.type = str2;
        this.predicate = predicate;
    }

    public static /* synthetic */ JoinExpression copy$default(JoinExpression joinExpression, String str, String str2, Predicate predicate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = joinExpression.complexExpression;
        }
        if ((i2 & 2) != 0) {
            str2 = joinExpression.type;
        }
        if ((i2 & 4) != 0) {
            predicate = joinExpression.predicate;
        }
        return joinExpression.copy(str, str2, predicate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComplexExpression() {
        return this.complexExpression;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Predicate getPredicate() {
        return this.predicate;
    }

    public final JoinExpression copy(String complexExpression, String type, Predicate predicate) {
        return new JoinExpression(complexExpression, type, predicate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoinExpression)) {
            return false;
        }
        JoinExpression joinExpression = (JoinExpression) other;
        return Intrinsics.areEqual(this.complexExpression, joinExpression.complexExpression) && Intrinsics.areEqual(this.type, joinExpression.type) && Intrinsics.areEqual(this.predicate, joinExpression.predicate);
    }

    public final String getComplexExpression() {
        return this.complexExpression;
    }

    public final Predicate getPredicate() {
        return this.predicate;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.complexExpression;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Predicate predicate = this.predicate;
        return iHashCode2 + (predicate != null ? predicate.hashCode() : 0);
    }

    public String toString() {
        String str = this.complexExpression;
        String str2 = this.type;
        Predicate predicate = this.predicate;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("JoinExpression(complexExpression=", str, ", type=", str2, ", predicate=");
        sbM.append(predicate);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
