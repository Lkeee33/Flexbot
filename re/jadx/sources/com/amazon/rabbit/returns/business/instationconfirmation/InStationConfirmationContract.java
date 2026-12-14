package com.amazon.rabbit.returns.business.instationconfirmation;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InStationConfirmationContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J_\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0014\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationContract;", "", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "titleText", "", "bodyText", "btnText", "isPartialConfirmation", "", "requireScan", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "<init>", "(Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Ljava/util/List;)V", "getExecutionTime", "()Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "getTitleText", "()Ljava/lang/String;", "getBodyText", "getBtnText", "()Z", "getRequireScan", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "getReturnableItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InStationConfirmationContract {
    private final String bodyText;
    private final String btnText;
    private final ExecutionTime executionTime;
    private final boolean isPartialConfirmation;
    private final boolean requireScan;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;
    private final String titleText;

    public InStationConfirmationContract(ExecutionTime executionTime, String titleText, String bodyText, String btnText, boolean z2, boolean z3, ReturnsVersion returnsVersion, List<ReturnablesListItem> returnableItems) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        this.executionTime = executionTime;
        this.titleText = titleText;
        this.bodyText = bodyText;
        this.btnText = btnText;
        this.isPartialConfirmation = z2;
        this.requireScan = z3;
        this.returnsVersion = returnsVersion;
        this.returnableItems = returnableItems;
    }

    public /* synthetic */ InStationConfirmationContract(ExecutionTime executionTime, String str, String str2, String str3, boolean z2, boolean z3, ReturnsVersion returnsVersion, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExecutionTime.END_OF_WORK : executionTime, str, str2, str3, z2, z3, returnsVersion, (i2 & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InStationConfirmationContract copy$default(InStationConfirmationContract inStationConfirmationContract, ExecutionTime executionTime, String str, String str2, String str3, boolean z2, boolean z3, ReturnsVersion returnsVersion, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            executionTime = inStationConfirmationContract.executionTime;
        }
        if ((i2 & 2) != 0) {
            str = inStationConfirmationContract.titleText;
        }
        if ((i2 & 4) != 0) {
            str2 = inStationConfirmationContract.bodyText;
        }
        if ((i2 & 8) != 0) {
            str3 = inStationConfirmationContract.btnText;
        }
        if ((i2 & 16) != 0) {
            z2 = inStationConfirmationContract.isPartialConfirmation;
        }
        if ((i2 & 32) != 0) {
            z3 = inStationConfirmationContract.requireScan;
        }
        if ((i2 & 64) != 0) {
            returnsVersion = inStationConfirmationContract.returnsVersion;
        }
        if ((i2 & 128) != 0) {
            list = inStationConfirmationContract.returnableItems;
        }
        ReturnsVersion returnsVersion2 = returnsVersion;
        List list2 = list;
        boolean z4 = z2;
        boolean z5 = z3;
        return inStationConfirmationContract.copy(executionTime, str, str2, str3, z4, z5, returnsVersion2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBodyText() {
        return this.bodyText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBtnText() {
        return this.btnText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPartialConfirmation() {
        return this.isPartialConfirmation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRequireScan() {
        return this.requireScan;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final List<ReturnablesListItem> component8() {
        return this.returnableItems;
    }

    public final InStationConfirmationContract copy(ExecutionTime executionTime, String titleText, String bodyText, String btnText, boolean isPartialConfirmation, boolean requireScan, ReturnsVersion returnsVersion, List<ReturnablesListItem> returnableItems) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        return new InStationConfirmationContract(executionTime, titleText, bodyText, btnText, isPartialConfirmation, requireScan, returnsVersion, returnableItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InStationConfirmationContract)) {
            return false;
        }
        InStationConfirmationContract inStationConfirmationContract = (InStationConfirmationContract) other;
        return this.executionTime == inStationConfirmationContract.executionTime && Intrinsics.areEqual(this.titleText, inStationConfirmationContract.titleText) && Intrinsics.areEqual(this.bodyText, inStationConfirmationContract.bodyText) && Intrinsics.areEqual(this.btnText, inStationConfirmationContract.btnText) && this.isPartialConfirmation == inStationConfirmationContract.isPartialConfirmation && this.requireScan == inStationConfirmationContract.requireScan && this.returnsVersion == inStationConfirmationContract.returnsVersion && Intrinsics.areEqual(this.returnableItems, inStationConfirmationContract.returnableItems);
    }

    public final String getBodyText() {
        return this.bodyText;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final boolean getRequireScan() {
        return this.requireScan;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public int hashCode() {
        return this.returnableItems.hashCode() + ((this.returnsVersion.hashCode() + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.executionTime.hashCode() * 31, 31, this.titleText), 31, this.bodyText), 31, this.btnText), 31, this.isPartialConfirmation), 31, this.requireScan)) * 31);
    }

    public final boolean isPartialConfirmation() {
        return this.isPartialConfirmation;
    }

    public String toString() {
        ExecutionTime executionTime = this.executionTime;
        String str = this.titleText;
        String str2 = this.bodyText;
        String str3 = this.btnText;
        boolean z2 = this.isPartialConfirmation;
        boolean z3 = this.requireScan;
        ReturnsVersion returnsVersion = this.returnsVersion;
        List<ReturnablesListItem> list = this.returnableItems;
        StringBuilder sb = new StringBuilder("InStationConfirmationContract(executionTime=");
        sb.append(executionTime);
        sb.append(", titleText=");
        sb.append(str);
        sb.append(", bodyText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", btnText=", str3, ", isPartialConfirmation=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z2, ", requireScan=", z3, ", returnsVersion=");
        sb.append(returnsVersion);
        sb.append(", returnableItems=");
        sb.append(list);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
