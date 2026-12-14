package com.amazon.rabbit.activityhub.rewards.carousel;

import com.amazon.geo.routingv2.elcamino.locationprovider.NativeLocationProviderAdapterImpl;
import com.amazon.rabbit.activityhub.rewards.model.BannerItem;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class RewardsBannersGatewayImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RewardsBannersGatewayImpl$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(RewardsBannersGatewayImpl.createdMergedList$lambda$0((RewardsBannersGatewayImpl) this.f$0, (Map) this.f$1, (BannerItem) obj));
            default:
                return NativeLocationProviderAdapterImpl.startPermissionChecks$lambda$0$0((NativeLocationProviderAdapterImpl) this.f$0, (Ref$IntRef) this.f$1, (Throwable) obj);
        }
    }
}
