package com.amazon.rabbit.android.business.disposition;

import com.amazon.rabbit.android.data.ptrs.model.TRPickupInstruction;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.onroad.core.data.disposition.BaseDispositionOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.UnPickupableOption;
import com.amazon.rabbit.android.presentation.reason.OperationLevel;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class UnPickupableOptionValidator implements OptionValidator<UnPickupableOption> {
    private static final String TAG = "UnPickupableOptionValidator";

    @Inject
    public UnPickupableOptionValidator() {
    }

    @Override // com.amazon.rabbit.android.business.disposition.OptionValidator
    public /* bridge */ /* synthetic */ boolean isOptionApplicable(BaseDispositionOption baseDispositionOption, List list, List list2, OperationLevel operationLevel) {
        return isOptionApplicable((UnPickupableOption) baseDispositionOption, (List<TransportRequest>) list, (List<Substop>) list2, operationLevel);
    }

    public boolean isOptionApplicable(UnPickupableOption unPickupableOption, List<TransportRequest> list, List<Substop> list2, OperationLevel operationLevel) {
        if (unPickupableOption == null || unPickupableOption.reasonCode == null) {
            return false;
        }
        if (list != null && !list.isEmpty()) {
            if (unPickupableOption.isItemVerificationOption) {
                return false;
            }
            Set<TRPickupInstruction> trPickupInstructions = TransportRequest.getTrPickupInstructions(list);
            Iterator<String> it = unPickupableOption.hideForTrPickupInstruction.iterator();
            while (it.hasNext()) {
                try {
                    if (trPickupInstructions.contains(TRPickupInstruction.valueOf(it.next()))) {
                        return false;
                    }
                } catch (IllegalArgumentException | NullPointerException unused) {
                }
            }
            if (!unPickupableOption.showForTrPickupInstruction.isEmpty()) {
                Iterator<String> it2 = unPickupableOption.showForTrPickupInstruction.iterator();
                while (it2.hasNext()) {
                    try {
                        if (trPickupInstructions.contains(TRPickupInstruction.valueOf(it2.next()))) {
                        }
                    } catch (IllegalArgumentException | NullPointerException unused2) {
                    }
                }
                return false;
            }
            if (!unPickupableOption.showForOperationLevels.isEmpty() && operationLevel != null) {
                Iterator<String> it3 = unPickupableOption.showForOperationLevels.iterator();
                while (it3.hasNext()) {
                    try {
                        if (operationLevel.equals(OperationLevel.valueOf(it3.next()))) {
                        }
                    } catch (IllegalArgumentException | NullPointerException unused3) {
                    }
                }
                return false;
            }
        }
        return true;
    }
}
