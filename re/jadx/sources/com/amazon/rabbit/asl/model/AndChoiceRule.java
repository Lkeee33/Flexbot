package com.amazon.rabbit.asl.model;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChoiceRules.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/asl/model/AndChoiceRule;", "Lcom/amazon/rabbit/asl/model/ChoiceRule;", "rules", "", "<init>", "(Ljava/util/List;)V", "getRules", "()Ljava/util/List;", "evaluate", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AndChoiceRule extends ChoiceRule {

    @SerializedName("And")
    private final List<ChoiceRule> rules;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AndChoiceRule(List<? extends ChoiceRule> rules) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.rules = rules;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AndChoiceRule copy$default(AndChoiceRule andChoiceRule, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = andChoiceRule.rules;
        }
        return andChoiceRule.copy(list);
    }

    public final List<ChoiceRule> component1() {
        return this.rules;
    }

    public final AndChoiceRule copy(List<? extends ChoiceRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new AndChoiceRule(rules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AndChoiceRule) && Intrinsics.areEqual(this.rules, ((AndChoiceRule) other).rules);
    }

    @Override // com.amazon.rabbit.asl.model.ChoiceRule
    public boolean evaluate(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        while (true) {
            boolean z2 = true;
            for (ChoiceRule choiceRule : this.rules) {
                if (!z2 || !choiceRule.evaluate(input)) {
                    z2 = false;
                }
            }
            return z2;
        }
    }

    public final List<ChoiceRule> getRules() {
        return this.rules;
    }

    public int hashCode() {
        return this.rules.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("AndChoiceRule(rules=", CrashDetailKeys.CLOSED_PARENTHESIS, this.rules);
    }
}
