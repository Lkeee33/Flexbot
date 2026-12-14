package com.amazon.rabbit.android.presentation.keyforbusiness.smartpackage;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.util.TransportRequestProgramHelper;
import com.amazon.rabbit.smartpackage.api.AmzlProgramChecker;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmzlProgramCheckerImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/keyforbusiness/smartpackage/AmzlProgramCheckerImpl;", "Lcom/amazon/rabbit/smartpackage/api/AmzlProgramChecker;", "<init>", "()V", "areAllTrsAmzl", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AmzlProgramCheckerImpl implements AmzlProgramChecker {
    public static final int $stable = 0;

    @Inject
    public AmzlProgramCheckerImpl() {
    }

    @Override // com.amazon.rabbit.smartpackage.api.AmzlProgramChecker
    public boolean areAllTrsAmzl(List<TransportRequest> transportRequests) {
        Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
        return TransportRequestProgramHelper.areAllTRsAMZLProgram(transportRequests);
    }
}
