package com.amazon.rabbit.android.data.tcs;

import com.amazon.android.yatagarasu.ServiceInfo;
import com.amazon.flextelephonyauditing.model.GetCallHistoryResponse;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: compiled from: FlexTelephonyAuditingService.kt */
/* JADX INFO: loaded from: classes28.dex */
@ServiceInfo(endpointName = "FlexTelephonyAuditingService")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH'¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/tcs/FlexTelephonyAuditingService;", "", "getCallHistory", "Lretrofit2/Call;", "Lcom/amazon/flextelephonyauditing/model/GetCallHistoryResponse;", "pins", "", "relativeStartTimes", "timePeriod", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FlexTelephonyAuditingService {
    @GET("/callhistory")
    Call<GetCallHistoryResponse> getCallHistory(@Query("pins") String pins, @Query("relativeStartTimes") String relativeStartTimes, @Query("timePeriod") long timePeriod, @Query("timeUnit") TimeUnit timeUnit);
}
