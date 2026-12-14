package com.amazon.rabbit.returns.business.findanassociate;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FindAnAssociateContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\fHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateContract;", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "enteredFromState", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "shouldValidateGeofence", "", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "routeId", "", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;ZLcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Ljava/lang/String;)V", "getReturnableItems", "()Ljava/util/List;", "getEnteredFromState", "()Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "getShouldValidateGeofence", "()Z", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "getRouteId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FindAnAssociateContract {
    private final EnteredFromStateSources enteredFromState;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;
    private final String routeId;
    private final boolean shouldValidateGeofence;

    public FindAnAssociateContract(List<ReturnablesListItem> returnableItems, EnteredFromStateSources enteredFromState, boolean z2, ReturnsVersion returnsVersion, String str) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        this.returnableItems = returnableItems;
        this.enteredFromState = enteredFromState;
        this.shouldValidateGeofence = z2;
        this.returnsVersion = returnsVersion;
        this.routeId = str;
    }

    public /* synthetic */ FindAnAssociateContract(List list, EnteredFromStateSources enteredFromStateSources, boolean z2, ReturnsVersion returnsVersion, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, enteredFromStateSources, z2, returnsVersion, (i2 & 16) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FindAnAssociateContract copy$default(FindAnAssociateContract findAnAssociateContract, List list, EnteredFromStateSources enteredFromStateSources, boolean z2, ReturnsVersion returnsVersion, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = findAnAssociateContract.returnableItems;
        }
        if ((i2 & 2) != 0) {
            enteredFromStateSources = findAnAssociateContract.enteredFromState;
        }
        if ((i2 & 4) != 0) {
            z2 = findAnAssociateContract.shouldValidateGeofence;
        }
        if ((i2 & 8) != 0) {
            returnsVersion = findAnAssociateContract.returnsVersion;
        }
        if ((i2 & 16) != 0) {
            str = findAnAssociateContract.routeId;
        }
        String str2 = str;
        boolean z3 = z2;
        return findAnAssociateContract.copy(list, enteredFromStateSources, z3, returnsVersion, str2);
    }

    public final List<ReturnablesListItem> component1() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShouldValidateGeofence() {
        return this.shouldValidateGeofence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    public final FindAnAssociateContract copy(List<ReturnablesListItem> returnableItems, EnteredFromStateSources enteredFromState, boolean shouldValidateGeofence, ReturnsVersion returnsVersion, String routeId) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        return new FindAnAssociateContract(returnableItems, enteredFromState, shouldValidateGeofence, returnsVersion, routeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindAnAssociateContract)) {
            return false;
        }
        FindAnAssociateContract findAnAssociateContract = (FindAnAssociateContract) other;
        return Intrinsics.areEqual(this.returnableItems, findAnAssociateContract.returnableItems) && this.enteredFromState == findAnAssociateContract.enteredFromState && this.shouldValidateGeofence == findAnAssociateContract.shouldValidateGeofence && this.returnsVersion == findAnAssociateContract.returnsVersion && Intrinsics.areEqual(this.routeId, findAnAssociateContract.routeId);
    }

    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final boolean getShouldValidateGeofence() {
        return this.shouldValidateGeofence;
    }

    public int hashCode() {
        int iHashCode = (this.returnsVersion.hashCode() + J$$ExternalSyntheticOutline0.m((this.enteredFromState.hashCode() + (this.returnableItems.hashCode() * 31)) * 31, 31, this.shouldValidateGeofence)) * 31;
        String str = this.routeId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        List<ReturnablesListItem> list = this.returnableItems;
        EnteredFromStateSources enteredFromStateSources = this.enteredFromState;
        boolean z2 = this.shouldValidateGeofence;
        ReturnsVersion returnsVersion = this.returnsVersion;
        String str = this.routeId;
        StringBuilder sb = new StringBuilder("FindAnAssociateContract(returnableItems=");
        sb.append(list);
        sb.append(", enteredFromState=");
        sb.append(enteredFromStateSources);
        sb.append(", shouldValidateGeofence=");
        sb.append(z2);
        sb.append(", returnsVersion=");
        sb.append(returnsVersion);
        sb.append(", routeId=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
