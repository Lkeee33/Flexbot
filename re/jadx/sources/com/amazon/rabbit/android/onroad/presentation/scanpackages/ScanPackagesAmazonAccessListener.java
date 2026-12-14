package com.amazon.rabbit.android.onroad.presentation.scanpackages;

import com.amazon.rabbit.android.accessinformation.api.oneclickexit.AccessOneClickExitTimerStore;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.amazon.simplex.SimplexListener;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackagesAmazonAccessListener.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesAmazonAccessListener;", "Lcom/amazon/simplex/SimplexListener;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "accessOneClickExitTimerStore", "Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/AccessOneClickExitTimerStore;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/AccessOneClickExitTimerStore;)V", "onCommand", "", LocationCadenceMessageParser.KEY_COMMAND, "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScanPackagesAmazonAccessListener implements SimplexListener<ScanPackagesEvent, ScanPackagesViewState, ScanPackagesCommand> {
    private final AccessOneClickExitTimerStore accessOneClickExitTimerStore;

    @Inject
    public ScanPackagesAmazonAccessListener(AccessOneClickExitTimerStore accessOneClickExitTimerStore) {
        Intrinsics.checkNotNullParameter(accessOneClickExitTimerStore, "accessOneClickExitTimerStore");
        this.accessOneClickExitTimerStore = accessOneClickExitTimerStore;
    }

    @Override // com.amazon.simplex.SimplexListener
    public void onCommand(ScanPackagesCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (command instanceof ScanPackagesCommand.Complete) {
            this.accessOneClickExitTimerStore.clear();
        }
    }

    @Override // com.amazon.simplex.SimplexListener
    public /* bridge */ void onEvent(ScanPackagesEvent scanPackagesEvent) {
        super.onEvent(scanPackagesEvent);
    }

    @Override // com.amazon.simplex.SimplexListener
    public /* bridge */ void onViewState(ScanPackagesViewState scanPackagesViewState) {
        super.onViewState(scanPackagesViewState);
    }
}
