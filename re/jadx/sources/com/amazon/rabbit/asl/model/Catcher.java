package com.amazon.rabbit.asl.model;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.JsonPath;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Catcher.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/asl/model/Catcher;", "", "errorEquals", "", "", "next", "outputPath", "Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "resultPath", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/asl/interpreter/JsonPath;Lcom/amazon/rabbit/asl/interpreter/JsonPath;)V", "getErrorEquals", "()Ljava/util/List;", "getNext", "()Ljava/lang/String;", "getOutputPath", "()Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "getResultPath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Catcher {

    @SerializedName("ErrorEquals")
    private final List<String> errorEquals;

    @SerializedName("Next")
    private final String next;

    @SerializedName("OutputPath")
    private final JsonPath outputPath;

    @SerializedName("ResultPath")
    private final JsonPath resultPath;

    public Catcher(List<String> errorEquals, String next, JsonPath jsonPath, JsonPath jsonPath2) {
        Intrinsics.checkNotNullParameter(errorEquals, "errorEquals");
        Intrinsics.checkNotNullParameter(next, "next");
        this.errorEquals = errorEquals;
        this.next = next;
        this.outputPath = jsonPath;
        this.resultPath = jsonPath2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Catcher copy$default(Catcher catcher, List list, String str, JsonPath jsonPath, JsonPath jsonPath2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = catcher.errorEquals;
        }
        if ((i2 & 2) != 0) {
            str = catcher.next;
        }
        if ((i2 & 4) != 0) {
            jsonPath = catcher.outputPath;
        }
        if ((i2 & 8) != 0) {
            jsonPath2 = catcher.resultPath;
        }
        return catcher.copy(list, str, jsonPath, jsonPath2);
    }

    public final List<String> component1() {
        return this.errorEquals;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNext() {
        return this.next;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonPath getOutputPath() {
        return this.outputPath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonPath getResultPath() {
        return this.resultPath;
    }

    public final Catcher copy(List<String> errorEquals, String next, JsonPath outputPath, JsonPath resultPath) {
        Intrinsics.checkNotNullParameter(errorEquals, "errorEquals");
        Intrinsics.checkNotNullParameter(next, "next");
        return new Catcher(errorEquals, next, outputPath, resultPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Catcher)) {
            return false;
        }
        Catcher catcher = (Catcher) other;
        return Intrinsics.areEqual(this.errorEquals, catcher.errorEquals) && Intrinsics.areEqual(this.next, catcher.next) && Intrinsics.areEqual(this.outputPath, catcher.outputPath) && Intrinsics.areEqual(this.resultPath, catcher.resultPath);
    }

    public final List<String> getErrorEquals() {
        return this.errorEquals;
    }

    public final String getNext() {
        return this.next;
    }

    public final JsonPath getOutputPath() {
        return this.outputPath;
    }

    public final JsonPath getResultPath() {
        return this.resultPath;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.errorEquals.hashCode() * 31, 31, this.next);
        JsonPath jsonPath = this.outputPath;
        int iHashCode = (iM + (jsonPath == null ? 0 : jsonPath.hashCode())) * 31;
        JsonPath jsonPath2 = this.resultPath;
        return iHashCode + (jsonPath2 != null ? jsonPath2.hashCode() : 0);
    }

    public String toString() {
        List<String> list = this.errorEquals;
        String str = this.next;
        JsonPath jsonPath = this.outputPath;
        JsonPath jsonPath2 = this.resultPath;
        StringBuilder sbM = DeviceSetting$Builder$$ExternalSyntheticOutline0.m("Catcher(errorEquals=", ", next=", str, ", outputPath=", list);
        sbM.append(jsonPath);
        sbM.append(", resultPath=");
        sbM.append(jsonPath2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
