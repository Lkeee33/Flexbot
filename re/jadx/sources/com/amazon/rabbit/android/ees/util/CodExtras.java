package com.amazon.rabbit.android.ees.util;

import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceMetricsHelper;
import kotlin.Metadata;

/* JADX INFO: compiled from: CodExtras.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/ees/util/CodExtras;", "", "<init>", "()V", "CASH_ON_DELIVERY", "", LoadingGuidanceMetricsHelper.SWIPE_TO_FINISH, "PAYMENT_LOCATION", "CUSTOMER_ID_NULL", "PAYMENT_METHOD_NULL", "COLLECTED_AMOUNT_NULL", "CURRENCY_INVALID", "COLLECTION_EMPTY", "RabbitExecutionEventsService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodExtras {
    public static final String CASH_ON_DELIVERY = "cash_on_delivery";
    public static final String COLLECTED_AMOUNT_NULL = "collected_amount_null";
    public static final String COLLECTION_EMPTY = "collections_empty";
    public static final String CURRENCY_INVALID = "currency_invalid";
    public static final String CUSTOMER_ID_NULL = "customerDirectedId_null";
    public static final CodExtras INSTANCE = new CodExtras();
    public static final String PAYMENT_LOCATION = "payment_location";
    public static final String PAYMENT_METHOD_NULL = "payment_method_null";
    public static final String SWIPE_TO_FINISH = "swipe_to_finish_location";

    private CodExtras() {
    }
}
