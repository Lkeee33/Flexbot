package com.amazon.rabbit.activityhub.standingsV3.category;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standingsV3.model.Severity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CategoryDetailsContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/category/CategoryDetailsContract;", "", "categoryId", "", "expandedFactorTitleKey", "severity", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;)V", "getCategoryId", "()Ljava/lang/String;", "getExpandedFactorTitleKey", "getSeverity", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CategoryDetailsContract {
    public static final int $stable = 0;
    private final String categoryId;
    private final String expandedFactorTitleKey;
    private final Severity severity;

    public CategoryDetailsContract(String categoryId, String str, Severity severity) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.categoryId = categoryId;
        this.expandedFactorTitleKey = str;
        this.severity = severity;
    }

    public static /* synthetic */ CategoryDetailsContract copy$default(CategoryDetailsContract categoryDetailsContract, String str, String str2, Severity severity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = categoryDetailsContract.categoryId;
        }
        if ((i2 & 2) != 0) {
            str2 = categoryDetailsContract.expandedFactorTitleKey;
        }
        if ((i2 & 4) != 0) {
            severity = categoryDetailsContract.severity;
        }
        return categoryDetailsContract.copy(str, str2, severity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpandedFactorTitleKey() {
        return this.expandedFactorTitleKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Severity getSeverity() {
        return this.severity;
    }

    public final CategoryDetailsContract copy(String categoryId, String expandedFactorTitleKey, Severity severity) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new CategoryDetailsContract(categoryId, expandedFactorTitleKey, severity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryDetailsContract)) {
            return false;
        }
        CategoryDetailsContract categoryDetailsContract = (CategoryDetailsContract) other;
        return Intrinsics.areEqual(this.categoryId, categoryDetailsContract.categoryId) && Intrinsics.areEqual(this.expandedFactorTitleKey, categoryDetailsContract.expandedFactorTitleKey) && this.severity == categoryDetailsContract.severity;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getExpandedFactorTitleKey() {
        return this.expandedFactorTitleKey;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public int hashCode() {
        int iHashCode = this.categoryId.hashCode() * 31;
        String str = this.expandedFactorTitleKey;
        return this.severity.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.categoryId;
        String str2 = this.expandedFactorTitleKey;
        Severity severity = this.severity;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CategoryDetailsContract(categoryId=", str, ", expandedFactorTitleKey=", str2, ", severity=");
        sbM.append(severity);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
