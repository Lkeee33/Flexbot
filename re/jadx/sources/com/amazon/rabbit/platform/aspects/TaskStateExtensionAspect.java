package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Aspects.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@JsonAdapter(TaskStateExtensionAspectAdapter.class)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001BE\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/TaskStateExtensionAspect;", "Lcom/amazon/rabbit/platform/aspects/Aspect;", "extensionType", "Lcom/amazon/rabbit/platform/aspects/TaskStateExtensionType;", "states", "", "", "resource", ExtendedNewsfeedRow.PRIORITY, "", "parameters", "Lcom/google/gson/JsonObject;", "<init>", "(Lcom/amazon/rabbit/platform/aspects/TaskStateExtensionType;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Lcom/google/gson/JsonObject;)V", "getExtensionType", "()Lcom/amazon/rabbit/platform/aspects/TaskStateExtensionType;", "getStates", "()Ljava/util/List;", "getResource", "()Ljava/lang/String;", "getPriority", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getParameters", "()Lcom/google/gson/JsonObject;", "applyToAllStates", "", "getStateNames", "Lcom/amazon/rabbit/platform/aspects/HeadlessTaskStateExtensionAspect;", "Lcom/amazon/rabbit/platform/aspects/ViewTaskStateExtensionAspect;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TaskStateExtensionAspect extends Aspect {
    public static final int $stable = 8;

    @SerializedName("ExtensionType")
    private final TaskStateExtensionType extensionType;

    @SerializedName("Parameters")
    private final JsonObject parameters;

    @SerializedName("Priority")
    private final Double priority;

    @SerializedName(JsonDocumentFields.RESOURCE)
    private final String resource;

    @SerializedName("States")
    private final List<String> states;

    /* JADX WARN: Multi-variable type inference failed */
    private TaskStateExtensionAspect(TaskStateExtensionType taskStateExtensionType, List<String> list, String str, Double d2, JsonObject jsonObject) {
        super(AspectType.TaskExtension, null, 2, 0 == true ? 1 : 0);
        this.extensionType = taskStateExtensionType;
        this.states = list;
        this.resource = str;
        this.priority = d2;
        this.parameters = jsonObject;
    }

    public /* synthetic */ TaskStateExtensionAspect(TaskStateExtensionType taskStateExtensionType, List list, String str, Double d2, JsonObject jsonObject, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(taskStateExtensionType, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : d2, (i2 & 16) != 0 ? null : jsonObject, null);
    }

    public /* synthetic */ TaskStateExtensionAspect(TaskStateExtensionType taskStateExtensionType, List list, String str, Double d2, JsonObject jsonObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(taskStateExtensionType, list, str, d2, jsonObject);
    }

    @Override // com.amazon.rabbit.platform.aspects.Aspect
    public boolean applyToAllStates() {
        List<String> list = this.states;
        return list == null || list.isEmpty();
    }

    public final TaskStateExtensionType getExtensionType() {
        return this.extensionType;
    }

    public final JsonObject getParameters() {
        return this.parameters;
    }

    public final Double getPriority() {
        return this.priority;
    }

    public final String getResource() {
        return this.resource;
    }

    @Override // com.amazon.rabbit.platform.aspects.Aspect
    public List<String> getStateNames() {
        List<String> list = this.states;
        return list != null ? list : CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<String> getStates() {
        return this.states;
    }
}
