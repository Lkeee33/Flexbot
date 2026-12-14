package com.amazon.rabbit.android.shared.browsable;

import androidx.compose.runtime.internal.StabilityInferred;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowsableManagerImpl.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/shared/browsable/BrowsableManagerImpl;", "Lcom/amazon/rabbit/android/shared/browsable/BrowsableManager;", "<init>", "()V", "currentDestination", "Lcom/amazon/rabbit/android/shared/browsable/BrowsableDestination;", "register", "", "destination", "unregister", "getDestination", "()Lcom/amazon/rabbit/android/shared/browsable/BrowsableDestination;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BrowsableManagerImpl implements BrowsableManager {
    public static final int $stable = 8;
    private BrowsableDestination currentDestination;

    @Inject
    public BrowsableManagerImpl() {
    }

    @Override // com.amazon.rabbit.android.shared.browsable.BrowsableManager
    /* JADX INFO: renamed from: getDestination, reason: from getter */
    public BrowsableDestination getCurrentDestination() {
        return this.currentDestination;
    }

    @Override // com.amazon.rabbit.android.shared.browsable.BrowsableManager
    public void register(BrowsableDestination destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.currentDestination = destination;
    }

    @Override // com.amazon.rabbit.android.shared.browsable.BrowsableManager
    public void unregister() {
        this.currentDestination = null;
    }
}
