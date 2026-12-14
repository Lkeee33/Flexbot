package com.amazon.rabbit.platform.aspects;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.JsonPathParser;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntegrationPoint.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0001\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018¢\u0006\u0002\u0010\u0019J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u001d\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003JH\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00028\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;", ExifInterface.GPS_DIRECTION_TRUE, "", "stateMachineId", "", "launchId", AspectsInterpreter.INTEGRATION_POINT, HistoryManagerImpl.INPUT_KEY, "parameters", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/google/gson/JsonElement;)V", "getStateMachineId", "()Ljava/lang/String;", "getLaunchId", "getIntegrationPoint", "getInput", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getParameters", "()Lcom/google/gson/JsonElement;", "parseParameters", "P", "classOfT", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/google/gson/JsonElement;)Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IntegrationPointInput<T> {
    public static final int $stable = 8;
    private final T input;
    private final String integrationPoint;
    private final String launchId;
    private final JsonElement parameters;
    private final String stateMachineId;

    public IntegrationPointInput(String stateMachineId, String launchId, String integrationPoint, T t2, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        Intrinsics.checkNotNullParameter(integrationPoint, "integrationPoint");
        this.stateMachineId = stateMachineId;
        this.launchId = launchId;
        this.integrationPoint = integrationPoint;
        this.input = t2;
        this.parameters = jsonElement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IntegrationPointInput copy$default(IntegrationPointInput integrationPointInput, String str, String str2, String str3, Object obj, JsonElement jsonElement, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = integrationPointInput.stateMachineId;
        }
        if ((i2 & 2) != 0) {
            str2 = integrationPointInput.launchId;
        }
        if ((i2 & 4) != 0) {
            str3 = integrationPointInput.integrationPoint;
        }
        if ((i2 & 8) != 0) {
            obj = integrationPointInput.input;
        }
        if ((i2 & 16) != 0) {
            jsonElement = integrationPointInput.parameters;
        }
        JsonElement jsonElement2 = jsonElement;
        String str4 = str3;
        return integrationPointInput.copy(str, str2, str4, obj, jsonElement2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateMachineId() {
        return this.stateMachineId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLaunchId() {
        return this.launchId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIntegrationPoint() {
        return this.integrationPoint;
    }

    public final T component4() {
        return this.input;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JsonElement getParameters() {
        return this.parameters;
    }

    public final IntegrationPointInput<T> copy(String stateMachineId, String launchId, String integrationPoint, T input, JsonElement parameters) {
        Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        Intrinsics.checkNotNullParameter(integrationPoint, "integrationPoint");
        return new IntegrationPointInput<>(stateMachineId, launchId, integrationPoint, input, parameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntegrationPointInput)) {
            return false;
        }
        IntegrationPointInput integrationPointInput = (IntegrationPointInput) other;
        return Intrinsics.areEqual(this.stateMachineId, integrationPointInput.stateMachineId) && Intrinsics.areEqual(this.launchId, integrationPointInput.launchId) && Intrinsics.areEqual(this.integrationPoint, integrationPointInput.integrationPoint) && Intrinsics.areEqual(this.input, integrationPointInput.input) && Intrinsics.areEqual(this.parameters, integrationPointInput.parameters);
    }

    public final T getInput() {
        return this.input;
    }

    public final String getIntegrationPoint() {
        return this.integrationPoint;
    }

    public final String getLaunchId() {
        return this.launchId;
    }

    public final JsonElement getParameters() {
        return this.parameters;
    }

    public final String getStateMachineId() {
        return this.stateMachineId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stateMachineId.hashCode() * 31, 31, this.launchId), 31, this.integrationPoint);
        T t2 = this.input;
        int iHashCode = (iM + (t2 == null ? 0 : t2.hashCode())) * 31;
        JsonElement jsonElement = this.parameters;
        return iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final <P> P parseParameters(Class<P> classOfT) {
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        return (P) JsonPathParser.INSTANCE.getGson().fromJson(this.parameters, (Class) classOfT);
    }

    public String toString() {
        String str = this.stateMachineId;
        String str2 = this.launchId;
        String str3 = this.integrationPoint;
        T t2 = this.input;
        JsonElement jsonElement = this.parameters;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("IntegrationPointInput(stateMachineId=", str, ", launchId=", str2, ", integrationPoint=");
        sbM.append(str3);
        sbM.append(", input=");
        sbM.append(t2);
        sbM.append(", parameters=");
        sbM.append(jsonElement);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
