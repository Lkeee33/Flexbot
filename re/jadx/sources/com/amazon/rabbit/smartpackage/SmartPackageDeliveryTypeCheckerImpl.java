package com.amazon.rabbit.smartpackage;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TRInstruction;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.data.stops.model.SubstopType;
import com.amazon.rabbit.smartpackage.api.AmzlProgramChecker;
import com.amazon.rabbit.smartpackage.api.SmartPackageDeliveryTypeChecker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartPackageDeliveryTypeCheckerImpl.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0016J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\u00020\u0007*\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/smartpackage/SmartPackageDeliveryTypeCheckerImpl;", "Lcom/amazon/rabbit/smartpackage/api/SmartPackageDeliveryTypeChecker;", "amzlProgramChecker", "Lcom/amazon/rabbit/smartpackage/api/AmzlProgramChecker;", "<init>", "(Lcom/amazon/rabbit/smartpackage/api/AmzlProgramChecker;)V", "isEligibleForSmartPackageDelivery", "", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/android/data/stops/model/Substop;", "transportRequests", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "firstExcludingInstruction", "Lcom/amazon/rabbit/android/data/ptrs/model/TRInstruction;", "isStandardSmartPackageDelivery", "(Lcom/amazon/rabbit/android/data/stops/model/Substop;)Z", "firstNonStandardInstruction", "getFirstNonStandardInstruction", "(Lcom/amazon/rabbit/android/data/stops/model/Substop;)Lcom/amazon/rabbit/android/data/ptrs/model/TRInstruction;", "Companion", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SmartPackageDeliveryTypeCheckerImpl implements SmartPackageDeliveryTypeChecker {
    private final AmzlProgramChecker amzlProgramChecker;
    public static final int $stable = 8;
    private static final List<TRInstruction> NON_STANDARD_DELIVERY_INSTRUCTIONS = CollectionsKt__CollectionsKt.listOf((Object[]) new TRInstruction[]{TRInstruction.VERIFY_AGE, TRInstruction.REQUIRE_SIGNATURE, TRInstruction.REQUIRE_RECIPIENT_NAME, TRInstruction.CASH_ON_DELIVERY, TRInstruction.DELIVER_TO_LOCKER, TRInstruction.SECURE_DELIVERY, TRInstruction.SECURE_DELIVERY_VEHICLE, TRInstruction.DELIVER_TO_PICKUP_POINT, TRInstruction.DELIVER_TO_DDU, TRInstruction.ENHANCED_DELIVERY_VERIFICATION, TRInstruction.EDV_VERIFY_BAG_ID, TRInstruction.BOTTLE_DEPOSIT, TRInstruction.DELIVER_TO_NON_AMAZON_LOCKER, TRInstruction.REMOVE_PACKAGING, TRInstruction.VALUE_COMMENSURATE_ELIGIBLE, TRInstruction.UNKNOWN});

    @Inject
    public SmartPackageDeliveryTypeCheckerImpl(AmzlProgramChecker amzlProgramChecker) {
        Intrinsics.checkNotNullParameter(amzlProgramChecker, "amzlProgramChecker");
        this.amzlProgramChecker = amzlProgramChecker;
    }

    private final TRInstruction getFirstNonStandardInstruction(Substop substop) {
        Object next;
        Iterator<T> it = substop.getTrInstructions().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (NON_STANDARD_DELIVERY_INSTRUCTIONS.contains((TRInstruction) next)) {
                return (TRInstruction) next;
            }
        }
        next = null;
        return (TRInstruction) next;
    }

    private final boolean isStandardSmartPackageDelivery(Substop substop) {
        return substop.getSubstopType() == SubstopType.DELIVERY && getFirstNonStandardInstruction(substop) == null;
    }

    @Override // com.amazon.rabbit.smartpackage.api.SmartPackageDeliveryTypeChecker
    public TRInstruction firstExcludingInstruction(List<Substop> substops) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Iterator<T> it = substops.iterator();
        while (it.hasNext()) {
            TRInstruction firstNonStandardInstruction = getFirstNonStandardInstruction((Substop) it.next());
            if (firstNonStandardInstruction != null) {
                return firstNonStandardInstruction;
            }
        }
        return null;
    }

    @Override // com.amazon.rabbit.smartpackage.api.SmartPackageDeliveryTypeChecker
    public boolean isEligibleForSmartPackageDelivery(List<Substop> substops, List<TransportRequest> transportRequests) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
        if (substops.isEmpty() || !this.amzlProgramChecker.areAllTrsAmzl(transportRequests)) {
            return false;
        }
        List<Substop> list = substops;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!isStandardSmartPackageDelivery((Substop) it.next())) {
                return false;
            }
        }
        return true;
    }
}
