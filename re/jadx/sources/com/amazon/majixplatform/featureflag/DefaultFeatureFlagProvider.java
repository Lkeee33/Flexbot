package com.amazon.majixplatform.featureflag;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlagProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/majixplatform/featureflag/DefaultFeatureFlagProvider;", "Lcom/amazon/majixplatform/featureflag/FeatureFlagProvider;", "<init>", "()V", "isFeatureEnabled", "", "featureFlag", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultFeatureFlagProvider implements FeatureFlagProvider {
    @Override // com.amazon.majixplatform.featureflag.FeatureFlagProvider
    public String isFeatureEnabled(String featureFlag) {
        Intrinsics.checkNotNullParameter(featureFlag, "featureFlag");
        return "C";
    }
}
