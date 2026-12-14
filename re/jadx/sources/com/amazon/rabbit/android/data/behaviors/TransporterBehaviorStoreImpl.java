package com.amazon.rabbit.android.data.behaviors;

import androidx.compose.runtime.internal.StabilityInferred;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterBehaviorStoreImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\tH\u0016¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorStoreImpl;", "Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorStore;", "transporterBehaviorsDao", "Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorsDao;", "<init>", "(Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorsDao;)V", "getBehaviorValue", "Value", "behavior", "Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;", "(Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;)Ljava/lang/Object;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransporterBehaviorStoreImpl implements TransporterBehaviorStore {
    public static final int $stable = 8;
    private final TransporterBehaviorsDao transporterBehaviorsDao;

    @Inject
    public TransporterBehaviorStoreImpl(TransporterBehaviorsDao transporterBehaviorsDao) {
        Intrinsics.checkNotNullParameter(transporterBehaviorsDao, "transporterBehaviorsDao");
        this.transporterBehaviorsDao = transporterBehaviorsDao;
    }

    @Override // com.amazon.rabbit.android.data.behaviors.TransporterBehaviorStore
    public <Value> Value getBehaviorValue(RabbitBehavior<? extends Value> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        return (Value) this.transporterBehaviorsDao.getBehaviorValue(behavior);
    }
}
