package com.amazon.eva.core.interfaces;

import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: EVAFeature.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/EVAFeature;", "", "refreshPeriod", "Lkotlin/time/Duration;", "getRefreshPeriod-UwyO8pc", "()J", "requiredEventTypes", "", "Lkotlin/reflect/KClass;", "getRequiredEventTypes", "()Ljava/util/Set;", "optionalEventTypes", "getOptionalEventTypes", "process", "Lcom/amazon/eva/core/interfaces/EVAEvent;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/eva/core/interfaces/FeatureInput;", "featureConfiguration", "Lcom/amazon/eva/core/interfaces/EVAFeatureConfiguration;", "(Lcom/amazon/eva/core/interfaces/FeatureInput;Lcom/amazon/eva/core/interfaces/EVAFeatureConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "featureName", "", "getFeatureName", "()Ljava/lang/String;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EVAFeature {

    /* JADX INFO: compiled from: EVAFeature.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getFeatureName(EVAFeature eVAFeature) {
            return EVAFeature.super.getFeatureName();
        }

        @Deprecated
        public static Set<KClass<?>> getOptionalEventTypes(EVAFeature eVAFeature) {
            return EVAFeature.super.getOptionalEventTypes();
        }
    }

    default String getFeatureName() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "EVAFeature" : simpleName;
    }

    default Set<KClass<?>> getOptionalEventTypes() {
        return SetsKt__SetsKt.emptySet();
    }

    /* JADX INFO: renamed from: getRefreshPeriod-UwyO8pc, reason: not valid java name */
    long m11589getRefreshPeriodUwyO8pc();

    Set<KClass<?>> getRequiredEventTypes();

    Object process(FeatureInput featureInput, EVAFeatureConfiguration eVAFeatureConfiguration, Continuation<? super EVAEvent<?>> continuation);
}
