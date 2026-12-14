package com.amazon.flex.scheduling.data.failures;

import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.android.data.gateway.HTTPResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpDataFailureFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/failures/HttpDataFailureFactory;", "Lcom/amazon/flex/scheduling/data/failures/DataFailureFactory;", "Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "Lorg/json/JSONObject;", "handleFailureResponse", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "response", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HttpDataFailureFactory extends DataFailureFactory<HTTPResponse<?, JSONObject>> {

    /* JADX INFO: compiled from: HttpDataFailureFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static DataFailure handleFailureResponse(HttpDataFailureFactory httpDataFailureFactory, HTTPResponse<?, JSONObject> response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return HttpDataFailureFactory.super.handleFailureResponse(response);
        }
    }

    @Override // com.amazon.flex.scheduling.data.failures.DataFailureFactory
    default DataFailure handleFailureResponse(HTTPResponse<?, JSONObject> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return handleFailureCode(response.getStatusCode());
    }
}
