package com.amazon.rabbit.asl.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.JsonPath;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/asl/model/SucceedState;", "Lcom/amazon/rabbit/asl/model/State;", "inputPath", "Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "outputPath", "<init>", "(Lcom/amazon/rabbit/asl/interpreter/JsonPath;Lcom/amazon/rabbit/asl/interpreter/JsonPath;)V", "getInputPath", "()Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "getOutputPath", "isTerminal", "", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SucceedState extends State {

    @SerializedName("InputPath")
    private final JsonPath inputPath;

    @SerializedName("OutputPath")
    private final JsonPath outputPath;

    public SucceedState(JsonPath jsonPath, JsonPath jsonPath2) {
        super("Succeed", null, 2, null);
        this.inputPath = jsonPath;
        this.outputPath = jsonPath2;
    }

    public static /* synthetic */ SucceedState copy$default(SucceedState succeedState, JsonPath jsonPath, JsonPath jsonPath2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonPath = succeedState.inputPath;
        }
        if ((i2 & 2) != 0) {
            jsonPath2 = succeedState.outputPath;
        }
        return succeedState.copy(jsonPath, jsonPath2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonPath getInputPath() {
        return this.inputPath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonPath getOutputPath() {
        return this.outputPath;
    }

    public final SucceedState copy(JsonPath inputPath, JsonPath outputPath) {
        return new SucceedState(inputPath, outputPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SucceedState)) {
            return false;
        }
        SucceedState succeedState = (SucceedState) other;
        return Intrinsics.areEqual(this.inputPath, succeedState.inputPath) && Intrinsics.areEqual(this.outputPath, succeedState.outputPath);
    }

    public final JsonPath getInputPath() {
        return this.inputPath;
    }

    public final JsonPath getOutputPath() {
        return this.outputPath;
    }

    public int hashCode() {
        JsonPath jsonPath = this.inputPath;
        int iHashCode = (jsonPath == null ? 0 : jsonPath.hashCode()) * 31;
        JsonPath jsonPath2 = this.outputPath;
        return iHashCode + (jsonPath2 != null ? jsonPath2.hashCode() : 0);
    }

    @Override // com.amazon.rabbit.asl.model.State
    public boolean isTerminal() {
        return true;
    }

    public String toString() {
        return "SucceedState(inputPath=" + this.inputPath + ", outputPath=" + this.outputPath + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
