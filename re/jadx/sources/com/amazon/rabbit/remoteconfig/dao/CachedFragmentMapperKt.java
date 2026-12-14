package com.amazon.rabbit.remoteconfig.dao;

import com.eze.api.EzeAPIConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CachedFragmentMapper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001ad\u0010\u0007\u001a\u00020\b*\u00020\u00042X\u0010\t\u001aT\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\b0\u0001\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u0004H\u0007\"c\u0010\u0000\u001aT\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"cachedFragmentMapper", "Lkotlin/Function10;", "", "", "Lcom/amazon/rabbit/remoteconfig/dao/CachedFragment;", "getCachedFragmentMapper", "()Lkotlin/jvm/functions/Function10;", "invoke", "", "function", EzeAPIConstants.KEY_SUBVENTION_ENTITY, "Lcom/amazon/rabbit/remoteconfig/dao/CachedFragmentEntity;", "appconfig-impl.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CachedFragmentMapperKt {
    private static final Function10<String, String, String, String, Integer, String, String, String, String, String, CachedFragment> cachedFragmentMapper = new CachedFragmentMapperKt$$ExternalSyntheticLambda0();

    /* JADX INFO: Access modifiers changed from: private */
    public static final CachedFragment cachedFragmentMapper$lambda$0(String id, String configType, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(configType, "configType");
        return new CachedFragment(id, configType, str, str2, num, str3, str4, str5, str6, str7);
    }

    @Deprecated
    public static final CachedFragmentEntity entity(CachedFragment cachedFragment) {
        Intrinsics.checkNotNullParameter(cachedFragment, "<this>");
        return new CachedFragmentEntity(cachedFragment.getId(), cachedFragment.getConfigType(), cachedFragment.getLatestVersion(), cachedFragment.getServingVersion(), cachedFragment.getDeploymentPercent(), cachedFragment.getVersionMode(), cachedFragment.getEvaluatorId(), cachedFragment.getForcedReason(), cachedFragment.getForcedBy(), cachedFragment.getPreviousVersion());
    }

    public static final Function10<String, String, String, String, Integer, String, String, String, String, String, CachedFragment> getCachedFragmentMapper() {
        return cachedFragmentMapper;
    }

    public static final void invoke(CachedFragment cachedFragment, Function10<? super String, ? super String, ? super String, ? super String, ? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> function) {
        Intrinsics.checkNotNullParameter(cachedFragment, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        function.invoke(cachedFragment.getId(), cachedFragment.getConfigType(), cachedFragment.getLatestVersion(), cachedFragment.getServingVersion(), cachedFragment.getDeploymentPercent(), cachedFragment.getVersionMode(), cachedFragment.getEvaluatorId(), cachedFragment.getForcedReason(), cachedFragment.getForcedBy(), cachedFragment.getPreviousVersion());
    }
}
