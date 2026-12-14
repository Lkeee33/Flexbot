package com.amazon.rabbit.remoteconfig.evaluator.model;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrCondition.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/model/OrCondition;", "", "conditions", "", "Lcom/amazon/rabbit/remoteconfig/evaluator/model/Condition;", "<init>", "(Ljava/util/List;)V", "getConditions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OrCondition {
    private final List<Condition> conditions;

    public OrCondition(List<Condition> conditions) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        this.conditions = conditions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrCondition copy$default(OrCondition orCondition, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = orCondition.conditions;
        }
        return orCondition.copy(list);
    }

    public final List<Condition> component1() {
        return this.conditions;
    }

    public final OrCondition copy(List<Condition> conditions) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        return new OrCondition(conditions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrCondition) && Intrinsics.areEqual(this.conditions, ((OrCondition) other).conditions);
    }

    public final List<Condition> getConditions() {
        return this.conditions;
    }

    public int hashCode() {
        return this.conditions.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("OrCondition(conditions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.conditions);
    }
}
