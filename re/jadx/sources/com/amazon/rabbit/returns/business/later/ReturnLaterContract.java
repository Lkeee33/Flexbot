package com.amazon.rabbit.returns.business.later;

import a.B$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnLaterContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003J`\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/amazon/rabbit/returns/business/later/ReturnLaterContract;", "", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "geocodesLatitude", "", "geocodesLongitude", ReturnsStateMachineInputProviderImpl.KEY_FORMATTED_DEADLINE, "", ReturnsStateMachineInputProviderImpl.KEY_USE_OFFLINE_FALLBACK, "", "<init>", "(Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/util/List;Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Z)V", "getExecutionTime", "()Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "getReturnableItems", "()Ljava/util/List;", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "getGeocodesLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getGeocodesLongitude", "getFormattedDeadline", "()Ljava/lang/String;", "getUseOfflineFallback", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/util/List;Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Z)Lcom/amazon/rabbit/returns/business/later/ReturnLaterContract;", "equals", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnLaterContract {
    private final ExecutionTime executionTime;
    private final String formattedDeadline;
    private final Double geocodesLatitude;
    private final Double geocodesLongitude;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;
    private final boolean useOfflineFallback;

    public ReturnLaterContract(ExecutionTime executionTime, List<ReturnablesListItem> returnableItems, ReturnsVersion returnsVersion, Double d2, Double d3, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        this.executionTime = executionTime;
        this.returnableItems = returnableItems;
        this.returnsVersion = returnsVersion;
        this.geocodesLatitude = d2;
        this.geocodesLongitude = d3;
        this.formattedDeadline = str;
        this.useOfflineFallback = z2;
    }

    public /* synthetic */ ReturnLaterContract(ExecutionTime executionTime, List list, ReturnsVersion returnsVersion, Double d2, Double d3, String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExecutionTime.END_OF_WORK : executionTime, list, returnsVersion, d2, d3, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReturnLaterContract copy$default(ReturnLaterContract returnLaterContract, ExecutionTime executionTime, List list, ReturnsVersion returnsVersion, Double d2, Double d3, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            executionTime = returnLaterContract.executionTime;
        }
        if ((i2 & 2) != 0) {
            list = returnLaterContract.returnableItems;
        }
        if ((i2 & 4) != 0) {
            returnsVersion = returnLaterContract.returnsVersion;
        }
        if ((i2 & 8) != 0) {
            d2 = returnLaterContract.geocodesLatitude;
        }
        if ((i2 & 16) != 0) {
            d3 = returnLaterContract.geocodesLongitude;
        }
        if ((i2 & 32) != 0) {
            str = returnLaterContract.formattedDeadline;
        }
        if ((i2 & 64) != 0) {
            z2 = returnLaterContract.useOfflineFallback;
        }
        String str2 = str;
        boolean z3 = z2;
        Double d4 = d3;
        ReturnsVersion returnsVersion2 = returnsVersion;
        return returnLaterContract.copy(executionTime, list, returnsVersion2, d2, d4, str2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final List<ReturnablesListItem> component2() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getGeocodesLatitude() {
        return this.geocodesLatitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getGeocodesLongitude() {
        return this.geocodesLongitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFormattedDeadline() {
        return this.formattedDeadline;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getUseOfflineFallback() {
        return this.useOfflineFallback;
    }

    public final ReturnLaterContract copy(ExecutionTime executionTime, List<ReturnablesListItem> returnableItems, ReturnsVersion returnsVersion, Double geocodesLatitude, Double geocodesLongitude, String formattedDeadline, boolean useOfflineFallback) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        return new ReturnLaterContract(executionTime, returnableItems, returnsVersion, geocodesLatitude, geocodesLongitude, formattedDeadline, useOfflineFallback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnLaterContract)) {
            return false;
        }
        ReturnLaterContract returnLaterContract = (ReturnLaterContract) other;
        return this.executionTime == returnLaterContract.executionTime && Intrinsics.areEqual(this.returnableItems, returnLaterContract.returnableItems) && this.returnsVersion == returnLaterContract.returnsVersion && Intrinsics.areEqual((Object) this.geocodesLatitude, (Object) returnLaterContract.geocodesLatitude) && Intrinsics.areEqual((Object) this.geocodesLongitude, (Object) returnLaterContract.geocodesLongitude) && Intrinsics.areEqual(this.formattedDeadline, returnLaterContract.formattedDeadline) && this.useOfflineFallback == returnLaterContract.useOfflineFallback;
    }

    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final String getFormattedDeadline() {
        return this.formattedDeadline;
    }

    public final Double getGeocodesLatitude() {
        return this.geocodesLatitude;
    }

    public final Double getGeocodesLongitude() {
        return this.geocodesLongitude;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final boolean getUseOfflineFallback() {
        return this.useOfflineFallback;
    }

    public int hashCode() {
        int iHashCode = (this.returnsVersion.hashCode() + B$$ExternalSyntheticOutline0.m(this.executionTime.hashCode() * 31, 31, this.returnableItems)) * 31;
        Double d2 = this.geocodesLatitude;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.geocodesLongitude;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str = this.formattedDeadline;
        return Boolean.hashCode(this.useOfflineFallback) + ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        ExecutionTime executionTime = this.executionTime;
        List<ReturnablesListItem> list = this.returnableItems;
        ReturnsVersion returnsVersion = this.returnsVersion;
        Double d2 = this.geocodesLatitude;
        Double d3 = this.geocodesLongitude;
        String str = this.formattedDeadline;
        boolean z2 = this.useOfflineFallback;
        StringBuilder sb = new StringBuilder("ReturnLaterContract(executionTime=");
        sb.append(executionTime);
        sb.append(", returnableItems=");
        sb.append(list);
        sb.append(", returnsVersion=");
        sb.append(returnsVersion);
        sb.append(", geocodesLatitude=");
        sb.append(d2);
        sb.append(", geocodesLongitude=");
        sb.append(d3);
        sb.append(", formattedDeadline=");
        sb.append(str);
        sb.append(", useOfflineFallback=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
