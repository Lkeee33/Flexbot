package com.amazon.rabbit.asl.model;

import com.amazon.rabbit.asl.interpreter.JsonPath;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@JsonAdapter(WaitStateAdapter.class)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B!\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/asl/model/WaitState;", "Lcom/amazon/rabbit/asl/model/TransitionState;", "inputPath", "Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "outputPath", "<init>", "(Lcom/amazon/rabbit/asl/interpreter/JsonPath;Lcom/amazon/rabbit/asl/interpreter/JsonPath;)V", "getInputPath", "()Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "getOutputPath", "Lcom/amazon/rabbit/asl/model/WaitStateSeconds;", "Lcom/amazon/rabbit/asl/model/WaitStateSecondsPath;", "Lcom/amazon/rabbit/asl/model/WaitStateTimestamp;", "Lcom/amazon/rabbit/asl/model/WaitStateTimestampPath;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WaitState extends TransitionState {

    @SerializedName("InputPath")
    private final JsonPath inputPath;

    @SerializedName("OutputPath")
    private final JsonPath outputPath;

    private WaitState(JsonPath jsonPath, JsonPath jsonPath2) {
        super("Wait", null, false, 6, null);
        this.inputPath = jsonPath;
        this.outputPath = jsonPath2;
    }

    public /* synthetic */ WaitState(JsonPath jsonPath, JsonPath jsonPath2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : jsonPath, (i2 & 2) != 0 ? null : jsonPath2, null);
    }

    public /* synthetic */ WaitState(JsonPath jsonPath, JsonPath jsonPath2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonPath, jsonPath2);
    }

    public final JsonPath getInputPath() {
        return this.inputPath;
    }

    public final JsonPath getOutputPath() {
        return this.outputPath;
    }
}
