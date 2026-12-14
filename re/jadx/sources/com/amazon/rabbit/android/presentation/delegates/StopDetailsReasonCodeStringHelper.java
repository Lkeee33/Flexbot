package com.amazon.rabbit.android.presentation.delegates;

import com.amazon.rabbit.android.data.ptrs.model.ItemReasonCode;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopDetailsReasonCodeStringHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&J$\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delegates/StopDetailsReasonCodeStringHelper;", "", "itemReasonCodeString", "", "stringResId", "", EzetapConstants.CODE, "", "Lcom/amazon/rabbit/android/data/ptrs/model/ItemReasonCode;", "transportObjectReasonString", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StopDetailsReasonCodeStringHelper {
    String itemReasonCodeString(int stringResId, Map.Entry<? extends ItemReasonCode, Integer> code);

    String transportObjectReasonString(int stringResId, Map.Entry<? extends TransportObjectReason, Integer> code);
}
