package com.amazon.flex.scheduling.data.failures;

import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: DataFailureFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/failures/DataFailureFactory;", "Response", "", "handleFailureCode", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", EzetapConstants.CODE, "", "handleFailureResponse", "response", "(Ljava/lang/Object;)Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "handleException", "throwable", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataFailureFactory<Response> {
    DataFailure handleException(Throwable throwable);

    DataFailure handleFailureCode(int code);

    DataFailure handleFailureResponse(Response response);
}
