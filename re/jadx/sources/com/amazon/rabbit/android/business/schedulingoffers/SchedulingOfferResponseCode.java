package com.amazon.rabbit.android.business.schedulingoffers;

import com.amazon.rabbit.R;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SchedulingOfferResponseCode.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/business/schedulingoffers/SchedulingOfferResponseCode;", "", "mError", "", "<init>", "(Ljava/lang/String;II)V", "ACCEPT_SUCCESS", "REJECT_SUCCESS", "SCHEDULING_LIMIT_EXCEEDED", "OFFER_EXPIRED", "OFFER_NOT_AVAILABLE", "TOO_MANY_REQUESTS", "GENERIC_FAILURE", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SchedulingOfferResponseCode {
    ACCEPT_SUCCESS(R.string.scheduling_offer_accept_success),
    REJECT_SUCCESS(R.string.scheduling_offer_reject_success),
    SCHEDULING_LIMIT_EXCEEDED(R.string.Scheduling_offer_scheduling_limit),
    OFFER_EXPIRED(R.string.Scheduling_offer_canceled),
    OFFER_NOT_AVAILABLE(R.string.Scheduling_offer_taken),
    TOO_MANY_REQUESTS(R.string.Scheduling_offer_too_many_requests),
    GENERIC_FAILURE(R.string.notification_tech_error);

    public final int mError;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SchedulingOfferResponseCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/business/schedulingoffers/SchedulingOfferResponseCode$Companion;", "", "<init>", "()V", "getCodeByError", "Lcom/amazon/rabbit/android/business/schedulingoffers/SchedulingOfferResponseCode;", EzetapConstants.CODE, "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SchedulingOfferResponseCode getCodeByError(String code) {
            if (code == null) {
                return SchedulingOfferResponseCode.GENERIC_FAILURE;
            }
            try {
                return SchedulingOfferResponseCode.valueOf(code);
            } catch (Exception unused) {
                return SchedulingOfferResponseCode.GENERIC_FAILURE;
            }
        }
    }

    SchedulingOfferResponseCode(int i2) {
        this.mError = i2;
    }

    @JvmStatic
    public static final SchedulingOfferResponseCode getCodeByError(String str) {
        return INSTANCE.getCodeByError(str);
    }

    public static EnumEntries<SchedulingOfferResponseCode> getEntries() {
        return $ENTRIES;
    }
}
