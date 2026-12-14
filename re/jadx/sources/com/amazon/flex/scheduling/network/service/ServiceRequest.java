package com.amazon.flex.scheduling.network.service;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.util.JsonUtils;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0016\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J<\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/amazon/flex/scheduling/network/service/ServiceRequest;", "Input", "", "apiUrl", "", HistoryManagerImpl.INPUT_KEY, "metricEvent", "Lcom/amazon/client/metrics/thirdparty/MetricEvent;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Lcom/amazon/client/metrics/thirdparty/MetricEvent;Lcom/google/gson/Gson;)V", "getApiUrl", "()Ljava/lang/String;", "getInput", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getMetricEvent", "()Lcom/amazon/client/metrics/thirdparty/MetricEvent;", "getGson", "()Lcom/google/gson/Gson;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Object;Lcom/amazon/client/metrics/thirdparty/MetricEvent;Lcom/google/gson/Gson;)Lcom/amazon/flex/scheduling/network/service/ServiceRequest;", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceRequest<Input> {
    public static final int $stable = 8;
    private final String apiUrl;
    private final Gson gson;
    private final Input input;
    private final MetricEvent metricEvent;

    public ServiceRequest(String apiUrl, Input input, MetricEvent metricEvent, Gson gson) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(metricEvent, "metricEvent");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.apiUrl = apiUrl;
        this.input = input;
        this.metricEvent = metricEvent;
        this.gson = gson;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ServiceRequest(String str, Object obj, MetricEvent metricEvent, Gson GSON, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 8) != 0) {
            GSON = JsonUtils.GSON;
            Intrinsics.checkNotNullExpressionValue(GSON, "GSON");
        }
        this(str, obj, metricEvent, GSON);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceRequest copy$default(ServiceRequest serviceRequest, String str, Object obj, MetricEvent metricEvent, Gson gson, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = serviceRequest.apiUrl;
        }
        if ((i2 & 2) != 0) {
            obj = serviceRequest.input;
        }
        if ((i2 & 4) != 0) {
            metricEvent = serviceRequest.metricEvent;
        }
        if ((i2 & 8) != 0) {
            gson = serviceRequest.gson;
        }
        return serviceRequest.copy(str, obj, metricEvent, gson);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiUrl() {
        return this.apiUrl;
    }

    public final Input component2() {
        return this.input;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MetricEvent getMetricEvent() {
        return this.metricEvent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Gson getGson() {
        return this.gson;
    }

    public final ServiceRequest<Input> copy(String apiUrl, Input input, MetricEvent metricEvent, Gson gson) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(metricEvent, "metricEvent");
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new ServiceRequest<>(apiUrl, input, metricEvent, gson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceRequest)) {
            return false;
        }
        ServiceRequest serviceRequest = (ServiceRequest) other;
        return Intrinsics.areEqual(this.apiUrl, serviceRequest.apiUrl) && Intrinsics.areEqual(this.input, serviceRequest.input) && Intrinsics.areEqual(this.metricEvent, serviceRequest.metricEvent) && Intrinsics.areEqual(this.gson, serviceRequest.gson);
    }

    public final String getApiUrl() {
        return this.apiUrl;
    }

    public final Gson getGson() {
        return this.gson;
    }

    public final Input getInput() {
        return this.input;
    }

    public final MetricEvent getMetricEvent() {
        return this.metricEvent;
    }

    public int hashCode() {
        int iHashCode = this.apiUrl.hashCode() * 31;
        Input input = this.input;
        return this.gson.hashCode() + ((this.metricEvent.hashCode() + ((iHashCode + (input == null ? 0 : input.hashCode())) * 31)) * 31);
    }

    public String toString() {
        return "ServiceRequest(apiUrl=" + this.apiUrl + ", input=" + this.input + ", metricEvent=" + this.metricEvent + ", gson=" + this.gson + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
