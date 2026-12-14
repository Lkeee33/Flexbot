package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import com.amazon.lastmile.itinerary.models.Currency;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\bHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ExecutionData;", "", "status", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Decision;", "response", "", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/VerificationResponse;", "vcAmount", "", "vcAmountByOptionMap", "", "Lcom/amazon/lastmile/itinerary/models/Currency;", "<init>", "(Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Decision;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)V", "getStatus", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Decision;", "getResponse", "()Ljava/util/List;", "getVcAmount", "()Ljava/lang/String;", "getVcAmountByOptionMap", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExecutionData {
    private final List<VerificationResponse> response;
    private final Decision status;
    private final String vcAmount;
    private final Map<String, Currency> vcAmountByOptionMap;

    public ExecutionData(Decision decision, List<VerificationResponse> list, String str, Map<String, Currency> map) {
        this.status = decision;
        this.response = list;
        this.vcAmount = str;
        this.vcAmountByOptionMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExecutionData copy$default(ExecutionData executionData, Decision decision, List list, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            decision = executionData.status;
        }
        if ((i2 & 2) != 0) {
            list = executionData.response;
        }
        if ((i2 & 4) != 0) {
            str = executionData.vcAmount;
        }
        if ((i2 & 8) != 0) {
            map = executionData.vcAmountByOptionMap;
        }
        return executionData.copy(decision, list, str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Decision getStatus() {
        return this.status;
    }

    public final List<VerificationResponse> component2() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVcAmount() {
        return this.vcAmount;
    }

    public final Map<String, Currency> component4() {
        return this.vcAmountByOptionMap;
    }

    public final ExecutionData copy(Decision status, List<VerificationResponse> response, String vcAmount, Map<String, Currency> vcAmountByOptionMap) {
        return new ExecutionData(status, response, vcAmount, vcAmountByOptionMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExecutionData)) {
            return false;
        }
        ExecutionData executionData = (ExecutionData) other;
        return this.status == executionData.status && Intrinsics.areEqual(this.response, executionData.response) && Intrinsics.areEqual(this.vcAmount, executionData.vcAmount) && Intrinsics.areEqual(this.vcAmountByOptionMap, executionData.vcAmountByOptionMap);
    }

    public final List<VerificationResponse> getResponse() {
        return this.response;
    }

    public final Decision getStatus() {
        return this.status;
    }

    public final String getVcAmount() {
        return this.vcAmount;
    }

    public final Map<String, Currency> getVcAmountByOptionMap() {
        return this.vcAmountByOptionMap;
    }

    public int hashCode() {
        Decision decision = this.status;
        int iHashCode = (decision == null ? 0 : decision.hashCode()) * 31;
        List<VerificationResponse> list = this.response;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.vcAmount;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Currency> map = this.vcAmountByOptionMap;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ExecutionData(status=" + this.status + ", response=" + this.response + ", vcAmount=" + this.vcAmount + ", vcAmountByOptionMap=" + this.vcAmountByOptionMap + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
