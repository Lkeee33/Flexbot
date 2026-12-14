package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Aspects.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@JsonAdapter(HelpMenuItemResourceAdapter.class)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/HelpMenuItemResource;", "", "resourceType", "Lcom/amazon/rabbit/platform/aspects/HelpMenuItemResourceType;", "<init>", "(Lcom/amazon/rabbit/platform/aspects/HelpMenuItemResourceType;)V", "getResourceType", "()Lcom/amazon/rabbit/platform/aspects/HelpMenuItemResourceType;", "Lcom/amazon/rabbit/platform/aspects/StateMachineObject;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class HelpMenuItemResource {
    public static final int $stable = 0;

    @SerializedName("ResourceType")
    private final HelpMenuItemResourceType resourceType;

    private HelpMenuItemResource(HelpMenuItemResourceType helpMenuItemResourceType) {
        this.resourceType = helpMenuItemResourceType;
    }

    public /* synthetic */ HelpMenuItemResource(HelpMenuItemResourceType helpMenuItemResourceType, DefaultConstructorMarker defaultConstructorMarker) {
        this(helpMenuItemResourceType);
    }

    public final HelpMenuItemResourceType getResourceType() {
        return this.resourceType;
    }
}
