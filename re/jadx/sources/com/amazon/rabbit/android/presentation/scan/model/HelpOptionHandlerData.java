package com.amazon.rabbit.android.presentation.scan.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.OperationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageScanUIData.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/model/HelpOptionHandlerData;", "", "optionCategory", "Lcom/amazon/rabbit/android/presentation/scan/model/HelpOptionCategory;", "optionTag", "", "operationalLevel", "Lcom/amazon/rabbit/android/presentation/reason/OperationLevel;", "<init>", "(Lcom/amazon/rabbit/android/presentation/scan/model/HelpOptionCategory;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/reason/OperationLevel;)V", "getOptionCategory", "()Lcom/amazon/rabbit/android/presentation/scan/model/HelpOptionCategory;", "getOptionTag", "()Ljava/lang/String;", "getOperationalLevel", "()Lcom/amazon/rabbit/android/presentation/reason/OperationLevel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HelpOptionHandlerData {
    public static final int $stable = 0;
    private final OperationLevel operationalLevel;
    private final HelpOptionCategory optionCategory;
    private final String optionTag;

    public HelpOptionHandlerData(HelpOptionCategory optionCategory, String optionTag, OperationLevel operationalLevel) {
        Intrinsics.checkNotNullParameter(optionCategory, "optionCategory");
        Intrinsics.checkNotNullParameter(optionTag, "optionTag");
        Intrinsics.checkNotNullParameter(operationalLevel, "operationalLevel");
        this.optionCategory = optionCategory;
        this.optionTag = optionTag;
        this.operationalLevel = operationalLevel;
    }

    public static /* synthetic */ HelpOptionHandlerData copy$default(HelpOptionHandlerData helpOptionHandlerData, HelpOptionCategory helpOptionCategory, String str, OperationLevel operationLevel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            helpOptionCategory = helpOptionHandlerData.optionCategory;
        }
        if ((i2 & 2) != 0) {
            str = helpOptionHandlerData.optionTag;
        }
        if ((i2 & 4) != 0) {
            operationLevel = helpOptionHandlerData.operationalLevel;
        }
        return helpOptionHandlerData.copy(helpOptionCategory, str, operationLevel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HelpOptionCategory getOptionCategory() {
        return this.optionCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOptionTag() {
        return this.optionTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OperationLevel getOperationalLevel() {
        return this.operationalLevel;
    }

    public final HelpOptionHandlerData copy(HelpOptionCategory optionCategory, String optionTag, OperationLevel operationalLevel) {
        Intrinsics.checkNotNullParameter(optionCategory, "optionCategory");
        Intrinsics.checkNotNullParameter(optionTag, "optionTag");
        Intrinsics.checkNotNullParameter(operationalLevel, "operationalLevel");
        return new HelpOptionHandlerData(optionCategory, optionTag, operationalLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpOptionHandlerData)) {
            return false;
        }
        HelpOptionHandlerData helpOptionHandlerData = (HelpOptionHandlerData) other;
        return this.optionCategory == helpOptionHandlerData.optionCategory && Intrinsics.areEqual(this.optionTag, helpOptionHandlerData.optionTag) && this.operationalLevel == helpOptionHandlerData.operationalLevel;
    }

    public final OperationLevel getOperationalLevel() {
        return this.operationalLevel;
    }

    public final HelpOptionCategory getOptionCategory() {
        return this.optionCategory;
    }

    public final String getOptionTag() {
        return this.optionTag;
    }

    public int hashCode() {
        return this.operationalLevel.hashCode() + c$$ExternalSyntheticOutline0.m(this.optionCategory.hashCode() * 31, 31, this.optionTag);
    }

    public String toString() {
        return "HelpOptionHandlerData(optionCategory=" + this.optionCategory + ", optionTag=" + this.optionTag + ", operationalLevel=" + this.operationalLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
