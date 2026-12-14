package com.amazon.rabbit.android.presentation.scan.barcode;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualPackageValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/barcode/ManualPackageValidator;", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "", "<init>", "(Ljava/util/Set;)V", "validate", "Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome;", HistoryManagerImpl.INPUT_KEY, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManualPackageValidator {
    public static final int $stable = 8;
    private final Set<String> scannableIds;

    public ManualPackageValidator(Set<String> scannableIds) {
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        this.scannableIds = scannableIds;
    }

    public final ValidationOutcome validate(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.scannableIds.contains(input) ? new ValidationOutcome.Success(input) : ValidationOutcome.Fail.INSTANCE;
    }
}
