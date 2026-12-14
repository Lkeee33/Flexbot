package com.amazon.rabbit.asl.model;

import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChoiceRules.kt */
/* JADX INFO: loaded from: classes14.dex */
@JsonAdapter(ChoiceAdapter.class)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0016\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/asl/model/ChoiceRule;", "", "next", "", "<init>", "(Ljava/lang/String;)V", "getNext", "()Ljava/lang/String;", "evaluate", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "Lcom/amazon/rabbit/asl/model/AndChoiceRule;", "Lcom/amazon/rabbit/asl/model/BooleanEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/IsNullChoiceRule;", "Lcom/amazon/rabbit/asl/model/IsPresentChoiceRule;", "Lcom/amazon/rabbit/asl/model/NotChoiceRule;", "Lcom/amazon/rabbit/asl/model/NumericEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/NumericGreaterThanChoiceRule;", "Lcom/amazon/rabbit/asl/model/NumericGreaterThanEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/NumericLessThanChoiceRule;", "Lcom/amazon/rabbit/asl/model/NumericLessThanEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/OrChoiceRule;", "Lcom/amazon/rabbit/asl/model/StringEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/StringEqualsPathChoiceRule;", "Lcom/amazon/rabbit/asl/model/StringGreaterThanChoiceRule;", "Lcom/amazon/rabbit/asl/model/StringGreaterThanEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/StringLessThanChoiceRule;", "Lcom/amazon/rabbit/asl/model/StringLessThanEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/TimestampEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/TimestampGreaterThanChoiceRule;", "Lcom/amazon/rabbit/asl/model/TimestampGreaterThanEqualsChoiceRule;", "Lcom/amazon/rabbit/asl/model/TimestampLessThanChoiceRule;", "Lcom/amazon/rabbit/asl/model/TimestampLessThanEqualsChoiceRule;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChoiceRule {

    @SerializedName("Next")
    private final String next;

    private ChoiceRule(String str) {
        this.next = str;
    }

    public /* synthetic */ ChoiceRule(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, null);
    }

    public /* synthetic */ ChoiceRule(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public abstract boolean evaluate(JsonElement input);

    public final String getNext() {
        return this.next;
    }
}
