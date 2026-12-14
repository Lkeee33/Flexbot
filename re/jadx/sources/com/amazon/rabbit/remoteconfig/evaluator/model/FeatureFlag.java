package com.amazon.rabbit.remoteconfig.evaluator.model;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlag.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/model/FeatureFlag;", "", "name", "", "defaultValue", "rules", "", "Lcom/amazon/rabbit/remoteconfig/evaluator/model/TargetingRule;", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getDefaultValue", "()Ljava/lang/Object;", "getRules", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeatureFlag {
    private final Object defaultValue;
    private final String name;
    private final List<TargetingRule> rules;

    public FeatureFlag(String name, Object obj, List<TargetingRule> rules) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.name = name;
        this.defaultValue = obj;
        this.rules = rules;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeatureFlag copy$default(FeatureFlag featureFlag, String str, Object obj, List list, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = featureFlag.name;
        }
        if ((i2 & 2) != 0) {
            obj = featureFlag.defaultValue;
        }
        if ((i2 & 4) != 0) {
            list = featureFlag.rules;
        }
        return featureFlag.copy(str, obj, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final List<TargetingRule> component3() {
        return this.rules;
    }

    public final FeatureFlag copy(String name, Object defaultValue, List<TargetingRule> rules) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new FeatureFlag(name, defaultValue, rules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlag)) {
            return false;
        }
        FeatureFlag featureFlag = (FeatureFlag) other;
        return Intrinsics.areEqual(this.name, featureFlag.name) && Intrinsics.areEqual(this.defaultValue, featureFlag.defaultValue) && Intrinsics.areEqual(this.rules, featureFlag.rules);
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final String getName() {
        return this.name;
    }

    public final List<TargetingRule> getRules() {
        return this.rules;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Object obj = this.defaultValue;
        return this.rules.hashCode() + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31);
    }

    public String toString() {
        String str = this.name;
        Object obj = this.defaultValue;
        List<TargetingRule> list = this.rules;
        StringBuilder sb = new StringBuilder("FeatureFlag(name=");
        sb.append(str);
        sb.append(", defaultValue=");
        sb.append(obj);
        sb.append(", rules=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
