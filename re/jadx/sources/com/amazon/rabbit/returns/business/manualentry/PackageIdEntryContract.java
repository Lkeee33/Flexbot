package com.amazon.rabbit.returns.business.manualentry;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageIdEntryContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryContract;", "", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "enteredFromState", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "validatesItineraryPresence", "", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "<init>", "(Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/util/List;Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;ZLcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;)V", "getExecutionTime", "()Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "getReturnableItems", "()Ljava/util/List;", "getEnteredFromState", "()Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "getValidatesItineraryPresence", "()Z", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageIdEntryContract {
    private final EnteredFromStateSources enteredFromState;
    private final ExecutionTime executionTime;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;
    private final boolean validatesItineraryPresence;

    public PackageIdEntryContract(ExecutionTime executionTime, List<ReturnablesListItem> returnableItems, EnteredFromStateSources enteredFromState, boolean z2, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        this.executionTime = executionTime;
        this.returnableItems = returnableItems;
        this.enteredFromState = enteredFromState;
        this.validatesItineraryPresence = z2;
        this.returnsVersion = returnsVersion;
    }

    public /* synthetic */ PackageIdEntryContract(ExecutionTime executionTime, List list, EnteredFromStateSources enteredFromStateSources, boolean z2, ReturnsVersion returnsVersion, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExecutionTime.END_OF_WORK : executionTime, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, enteredFromStateSources, (i2 & 8) != 0 ? true : z2, returnsVersion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackageIdEntryContract copy$default(PackageIdEntryContract packageIdEntryContract, ExecutionTime executionTime, List list, EnteredFromStateSources enteredFromStateSources, boolean z2, ReturnsVersion returnsVersion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            executionTime = packageIdEntryContract.executionTime;
        }
        if ((i2 & 2) != 0) {
            list = packageIdEntryContract.returnableItems;
        }
        if ((i2 & 4) != 0) {
            enteredFromStateSources = packageIdEntryContract.enteredFromState;
        }
        if ((i2 & 8) != 0) {
            z2 = packageIdEntryContract.validatesItineraryPresence;
        }
        if ((i2 & 16) != 0) {
            returnsVersion = packageIdEntryContract.returnsVersion;
        }
        ReturnsVersion returnsVersion2 = returnsVersion;
        EnteredFromStateSources enteredFromStateSources2 = enteredFromStateSources;
        return packageIdEntryContract.copy(executionTime, list, enteredFromStateSources2, z2, returnsVersion2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final List<ReturnablesListItem> component2() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getValidatesItineraryPresence() {
        return this.validatesItineraryPresence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final PackageIdEntryContract copy(ExecutionTime executionTime, List<ReturnablesListItem> returnableItems, EnteredFromStateSources enteredFromState, boolean validatesItineraryPresence, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        return new PackageIdEntryContract(executionTime, returnableItems, enteredFromState, validatesItineraryPresence, returnsVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageIdEntryContract)) {
            return false;
        }
        PackageIdEntryContract packageIdEntryContract = (PackageIdEntryContract) other;
        return this.executionTime == packageIdEntryContract.executionTime && Intrinsics.areEqual(this.returnableItems, packageIdEntryContract.returnableItems) && this.enteredFromState == packageIdEntryContract.enteredFromState && this.validatesItineraryPresence == packageIdEntryContract.validatesItineraryPresence && this.returnsVersion == packageIdEntryContract.returnsVersion;
    }

    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final boolean getValidatesItineraryPresence() {
        return this.validatesItineraryPresence;
    }

    public int hashCode() {
        return this.returnsVersion.hashCode() + J$$ExternalSyntheticOutline0.m((this.enteredFromState.hashCode() + B$$ExternalSyntheticOutline0.m(this.executionTime.hashCode() * 31, 31, this.returnableItems)) * 31, 31, this.validatesItineraryPresence);
    }

    public String toString() {
        return "PackageIdEntryContract(executionTime=" + this.executionTime + ", returnableItems=" + this.returnableItems + ", enteredFromState=" + this.enteredFromState + ", validatesItineraryPresence=" + this.validatesItineraryPresence + ", returnsVersion=" + this.returnsVersion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
