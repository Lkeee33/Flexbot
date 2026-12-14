package com.amazon.rabbit.lmp.earnings.gateway;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.lmp.earnings.gateway.models.GetBlockDetailsResponse;
import com.amazon.rabbit.lmp.earnings.gateway.models.GetEarningsForInvoiceResponse;
import com.amazon.rabbit.lmp.earnings.gateway.models.GetProviderEarningsSummaryResponse;
import java.util.Locale;
import kotlin.Metadata;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: BelizeGateway.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/BelizeGateway;", "", "getProviderEarningsSummary", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/GetProviderEarningsSummaryResponse;", "startDate", "Lorg/joda/time/DateTime;", "endDate", "locale", "Ljava/util/Locale;", "nextPageToken", "", "getBlockDetails", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/GetBlockDetailsResponse;", "blockId", "getEarningsForInvoice", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/GetEarningsForInvoiceResponse;", "earningsId", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BelizeGateway {
    GetBlockDetailsResponse getBlockDetails(String blockId) throws GatewayException;

    GetEarningsForInvoiceResponse getEarningsForInvoice(String earningsId) throws GatewayException;

    GetProviderEarningsSummaryResponse getProviderEarningsSummary(DateTime startDate, DateTime endDate, Locale locale, String nextPageToken) throws GatewayException;
}
