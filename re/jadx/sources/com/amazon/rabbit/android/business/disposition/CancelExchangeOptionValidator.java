package com.amazon.rabbit.android.business.disposition;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.onroad.core.data.disposition.BaseDispositionOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.CancelExchangeOption;
import com.amazon.rabbit.android.presentation.pickup.UnpickupableReasonListFragment;
import com.amazon.rabbit.android.presentation.reason.OperationLevel;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CancelExchangeOptionValidator.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J:\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/business/disposition/CancelExchangeOptionValidator;", "Lcom/amazon/rabbit/android/business/disposition/OptionValidator;", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/CancelExchangeOption;", "<init>", "()V", "isOptionApplicable", "", "option", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "Lcom/amazon/rabbit/android/data/stops/model/Substop;", UnpickupableReasonListFragment.OPERATION_LEVEL, "Lcom/amazon/rabbit/android/presentation/reason/OperationLevel;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CancelExchangeOptionValidator implements OptionValidator<CancelExchangeOption> {
    public static final int $stable = 0;

    @Inject
    public CancelExchangeOptionValidator() {
    }

    @Override // com.amazon.rabbit.android.business.disposition.OptionValidator
    public /* bridge */ /* synthetic */ boolean isOptionApplicable(BaseDispositionOption baseDispositionOption, List list, List list2, OperationLevel operationLevel) {
        return isOptionApplicable((CancelExchangeOption) baseDispositionOption, (List<TransportRequest>) list, (List<Substop>) list2, operationLevel);
    }

    public boolean isOptionApplicable(CancelExchangeOption option, List<TransportRequest> transportRequests, List<Substop> substops, OperationLevel operationLevel) {
        Intrinsics.checkNotNullParameter(option, "option");
        return option.showOption;
    }
}
