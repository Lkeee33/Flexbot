package com.amazon.rabbit.android.data.returns.filtering;

import com.amazon.rabbit.android.data.ptrs.model.TRPickupInstruction;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CustomerReturnsFilterStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/returns/filtering/CustomerReturnsFilterStrategy;", "Lcom/amazon/rabbit/android/data/returns/filtering/TrFilterStrategy;", "arePickupInstructionsEligibleForCReturns", "", "trPickupInstruction", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TRPickupInstruction;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CustomerReturnsFilterStrategy extends TrFilterStrategy {
    boolean arePickupInstructionsEligibleForCReturns(List<? extends TRPickupInstruction> trPickupInstruction);
}
