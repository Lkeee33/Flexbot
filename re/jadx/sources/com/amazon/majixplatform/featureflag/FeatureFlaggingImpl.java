package com.amazon.majixplatform.featureflag;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FeatureFlaggingImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/majixplatform/featureflag/FeatureFlaggingImpl;", "Lcom/amazon/majixplatform/featureflag/FeatureFlagging;", "Lcom/amazon/majixplatform/featureflag/FeatureFlagProviderDelegate;", "<init>", "()V", "featureFlagProvider", "Lcom/amazon/majixplatform/featureflag/FeatureFlagProvider;", "featureFlagMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "environment", "isFeatureEnabled", "Lcom/amazon/majixplatform/featureflag/FeatureTreatment;", "featureFlag", "Lcom/amazon/majixplatform/featureflag/FeatureFlag;", "setFeatureFlagProvider", "", "setFeatureFlagAndEmitMetric", "newTreatment", "getFeatureFlagMap", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeatureFlaggingImpl implements FeatureFlagging, FeatureFlagProviderDelegate {
    public static final String GAMMA_ENVIRONMENT = "GAMMA";
    private static final String METRIC_TAG = "FeatureFlag";
    public static final String PRODUCTION_ENVIRONMENT = "PRODUCTION";
    private FeatureFlagProvider featureFlagProvider = new DefaultFeatureFlagProvider();
    private final ConcurrentHashMap<String, String> featureFlagMap = new ConcurrentHashMap<>();
    private final String environment = PRODUCTION_ENVIRONMENT;

    /* JADX WARN: Type inference failed for: r2v0, types: [com.amazon.majixplatform.featureflag.FeatureFlaggingImpl$$ExternalSyntheticLambda0] */
    private final void setFeatureFlagAndEmitMetric(final FeatureFlag featureFlag, final String newTreatment) {
        ConcurrentHashMap<String, String> concurrentHashMap = this.featureFlagMap;
        String strName = featureFlag.name();
        final ?? r2 = new Function2() { // from class: com.amazon.majixplatform.featureflag.FeatureFlaggingImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FeatureFlaggingImpl.setFeatureFlagAndEmitMetric$lambda$0(newTreatment, this, featureFlag, (String) obj, (String) obj2);
            }
        };
        concurrentHashMap.compute(strName, new BiFunction() { // from class: com.amazon.majixplatform.featureflag.FeatureFlaggingImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return FeatureFlaggingImpl.setFeatureFlagAndEmitMetric$lambda$1(r2, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setFeatureFlagAndEmitMetric$lambda$0(String str, FeatureFlaggingImpl featureFlaggingImpl, FeatureFlag featureFlag, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        if (Intrinsics.areEqual(str3, str)) {
            return str3;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new FeatureFlaggingImpl$setFeatureFlagAndEmitMetric$1$1(featureFlaggingImpl, featureFlag, str, str3, null), 3, null);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setFeatureFlagAndEmitMetric$lambda$1(Function2 function2, Object obj, Object obj2) {
        return (String) function2.invoke(obj, obj2);
    }

    public final ConcurrentHashMap<String, String> getFeatureFlagMap() {
        return this.featureFlagMap;
    }

    @Override // com.amazon.majixplatform.featureflag.FeatureFlagging
    public FeatureTreatment isFeatureEnabled(FeatureFlag featureFlag) {
        Intrinsics.checkNotNullParameter(featureFlag, "featureFlag");
        String strIsFeatureEnabled = this.featureFlagProvider.isFeatureEnabled(featureFlag.name());
        setFeatureFlagAndEmitMetric(featureFlag, strIsFeatureEnabled);
        return FeatureTreatment.INSTANCE.getValueOf(strIsFeatureEnabled);
    }

    @Override // com.amazon.majixplatform.featureflag.FeatureFlagProviderDelegate
    public void setFeatureFlagProvider(FeatureFlagProvider featureFlagProvider) {
        Intrinsics.checkNotNullParameter(featureFlagProvider, "featureFlagProvider");
        this.featureFlagProvider = featureFlagProvider;
    }
}
