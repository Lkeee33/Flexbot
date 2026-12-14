package com.amazon.rabbit.returns.business.dialog;

import com.amazon.rabbit.android.presentation.dialog.FirstTimeExperience;
import com.amazon.rabbit.returns.business.dialog.ftux.CReturnsDebriefWithStationAssociateFtuxDialog;
import com.amazon.rabbit.returns.business.dialog.ftux.ZazuDebriefWithStationAssociateFtuxDialog;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReturnsMultipleTimesDialogStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/dialog/ReturnsMultipleTimesDialogStore;", "", "<init>", "()V", "canShowAgain", "", "firstTimeExperience", "Lcom/amazon/rabbit/android/presentation/dialog/FirstTimeExperience;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnsMultipleTimesDialogStore {
    @Inject
    public ReturnsMultipleTimesDialogStore() {
    }

    public final boolean canShowAgain(FirstTimeExperience firstTimeExperience) {
        return (firstTimeExperience instanceof ZazuDebriefWithStationAssociateFtuxDialog) || (firstTimeExperience instanceof CReturnsDebriefWithStationAssociateFtuxDialog);
    }
}
