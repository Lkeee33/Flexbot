package com.amazon.rabbit.android.taskhandlers.itineraryoverview.createitineraryoverview;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.data.DriverGuidanceStateMachineDataSynchronizer;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.ItineraryOverviewGuidance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateItineraryOverviewContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/createitineraryoverview/CreateItineraryOverviewContract;", "", DriverGuidanceStateMachineDataSynchronizer.DRIVER_GUIDANCE_STATE_MACHINE_PATH, "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance;", "itinerary", "Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/createitineraryoverview/GuidanceItinerary;", "workflowType", "", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance;Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/createitineraryoverview/GuidanceItinerary;Ljava/lang/String;)V", "getGuidance", "()Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance;", "getItinerary", "()Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/createitineraryoverview/GuidanceItinerary;", "getWorkflowType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateItineraryOverviewContract {
    private final ItineraryOverviewGuidance guidance;
    private final GuidanceItinerary itinerary;
    private final String workflowType;

    public CreateItineraryOverviewContract(ItineraryOverviewGuidance guidance, GuidanceItinerary itinerary, String workflowType) {
        Intrinsics.checkNotNullParameter(guidance, "guidance");
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.guidance = guidance;
        this.itinerary = itinerary;
        this.workflowType = workflowType;
    }

    public static /* synthetic */ CreateItineraryOverviewContract copy$default(CreateItineraryOverviewContract createItineraryOverviewContract, ItineraryOverviewGuidance itineraryOverviewGuidance, GuidanceItinerary guidanceItinerary, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            itineraryOverviewGuidance = createItineraryOverviewContract.guidance;
        }
        if ((i2 & 2) != 0) {
            guidanceItinerary = createItineraryOverviewContract.itinerary;
        }
        if ((i2 & 4) != 0) {
            str = createItineraryOverviewContract.workflowType;
        }
        return createItineraryOverviewContract.copy(itineraryOverviewGuidance, guidanceItinerary, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryOverviewGuidance getGuidance() {
        return this.guidance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuidanceItinerary getItinerary() {
        return this.itinerary;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    public final CreateItineraryOverviewContract copy(ItineraryOverviewGuidance guidance, GuidanceItinerary itinerary, String workflowType) {
        Intrinsics.checkNotNullParameter(guidance, "guidance");
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new CreateItineraryOverviewContract(guidance, itinerary, workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateItineraryOverviewContract)) {
            return false;
        }
        CreateItineraryOverviewContract createItineraryOverviewContract = (CreateItineraryOverviewContract) other;
        return Intrinsics.areEqual(this.guidance, createItineraryOverviewContract.guidance) && Intrinsics.areEqual(this.itinerary, createItineraryOverviewContract.itinerary) && Intrinsics.areEqual(this.workflowType, createItineraryOverviewContract.workflowType);
    }

    public final ItineraryOverviewGuidance getGuidance() {
        return this.guidance;
    }

    public final GuidanceItinerary getItinerary() {
        return this.itinerary;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.workflowType.hashCode() + ((this.itinerary.hashCode() + (this.guidance.hashCode() * 31)) * 31);
    }

    public String toString() {
        ItineraryOverviewGuidance itineraryOverviewGuidance = this.guidance;
        GuidanceItinerary guidanceItinerary = this.itinerary;
        String str = this.workflowType;
        StringBuilder sb = new StringBuilder("CreateItineraryOverviewContract(guidance=");
        sb.append(itineraryOverviewGuidance);
        sb.append(", itinerary=");
        sb.append(guidanceItinerary);
        sb.append(", workflowType=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
