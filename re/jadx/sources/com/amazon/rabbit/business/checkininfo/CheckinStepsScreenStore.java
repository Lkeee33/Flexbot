package com.amazon.rabbit.business.checkininfo;

import com.amazon.rabbit.android.presentation.dialog.ftux.FirstTimeDialogStore;
import com.amazon.rabbit.nfcscan.NFCScanGatingManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckinStepsScreenStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/business/checkininfo/CheckinStepsScreenStore;", "", "firstTimeDialogStore", "Lcom/amazon/rabbit/android/presentation/dialog/ftux/FirstTimeDialogStore;", "nfcScanGatingManager", "Lcom/amazon/rabbit/nfcscan/NFCScanGatingManager;", "<init>", "(Lcom/amazon/rabbit/android/presentation/dialog/ftux/FirstTimeDialogStore;Lcom/amazon/rabbit/nfcscan/NFCScanGatingManager;)V", "shouldShow", "", "markSuppressed", "", "Companion", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CheckinStepsScreenStore {
    public static final String SUPPRESSED_KEY = "checkin_info_screen_suppressed";
    private final FirstTimeDialogStore firstTimeDialogStore;
    private final NFCScanGatingManager nfcScanGatingManager;

    @Inject
    public CheckinStepsScreenStore(FirstTimeDialogStore firstTimeDialogStore, NFCScanGatingManager nfcScanGatingManager) {
        Intrinsics.checkNotNullParameter(firstTimeDialogStore, "firstTimeDialogStore");
        Intrinsics.checkNotNullParameter(nfcScanGatingManager, "nfcScanGatingManager");
        this.firstTimeDialogStore = firstTimeDialogStore;
        this.nfcScanGatingManager = nfcScanGatingManager;
    }

    public void markSuppressed() {
        this.firstTimeDialogStore.setFirstTimeFor(SUPPRESSED_KEY);
    }

    public boolean shouldShow() {
        if (this.nfcScanGatingManager.isNFCCheckInUXEnhancementsEnabled()) {
            return this.firstTimeDialogStore.isFirstTimeFor(SUPPRESSED_KEY);
        }
        return false;
    }
}
