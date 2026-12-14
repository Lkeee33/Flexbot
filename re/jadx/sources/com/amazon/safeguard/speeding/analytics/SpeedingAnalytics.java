package com.amazon.safeguard.speeding.analytics;

import com.amazon.eva.core.interfaces.eventTypes.Speeding;
import com.amazon.lastmile.location.Location;
import com.amazon.mobile.attestation.AttestationMetricValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SpeedingAnalytics.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/speeding/analytics/SpeedingAnalytics;", "", "recordSpeeding", "", "speeding", "Lcom/amazon/eva/core/interfaces/eventTypes/Speeding;", "location", "Lcom/amazon/lastmile/location/Location;", "filterApplied", "", "(Lcom/amazon/eva/core/interfaces/eventTypes/Speeding;Lcom/amazon/lastmile/location/Location;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AttestationMetricValue.FLOW_RESET, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SpeedingAnalytics {

    /* JADX INFO: compiled from: SpeedingAnalytics.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object recordSpeeding$default(SpeedingAnalytics speedingAnalytics, Speeding speeding, Location location, String str, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordSpeeding");
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        return speedingAnalytics.recordSpeeding(speeding, location, str, continuation);
    }

    Object recordSpeeding(Speeding speeding, Location location, String str, Continuation<? super Unit> continuation);

    Object reset(Continuation<? super Unit> continuation);
}
