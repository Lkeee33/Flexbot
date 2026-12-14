package com.amazon.rabbit.android.onroad.core.managers;

import com.amazon.rabbit.android.data.stops.model.Stop;
import kotlin.Metadata;

/* JADX INFO: compiled from: QcEnhancedVisibilityManager.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/managers/QcEnhancedVisibilityManager;", "", "isQcEnhancedVisibilityEligible", "", "qcElevatedVisibilityTreatment", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "isQcEnhancedVisibilityToastEligible", "isQcEnhancedVisibilityEligibleLHY", "Lcom/amazon/rabbit/lasthundredyards/models/Stop;", "isQcEstimatedVisibilityT1Enabled", "isQcEstimatedVisibilityT2Enabled", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QcEnhancedVisibilityManager {
    boolean isQcEnhancedVisibilityEligible(String qcElevatedVisibilityTreatment, Stop stop);

    boolean isQcEnhancedVisibilityEligibleLHY(com.amazon.rabbit.lasthundredyards.models.Stop stop);

    boolean isQcEnhancedVisibilityToastEligible(String qcElevatedVisibilityTreatment, Stop stop);

    boolean isQcEstimatedVisibilityT1Enabled();

    boolean isQcEstimatedVisibilityT2Enabled();
}
