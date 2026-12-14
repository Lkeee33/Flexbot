package com.amazon.lmmaps.poisearch;

import android.util.Log;
import com.amazon.texmexconfig.models.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaServiceImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaEndpoint;", "", "<init>", "()V", "NA_ALPHA", "", "NA_PROD", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "environment", "Lcom/amazon/lmmaps/poisearch/ExecutionEnvironment;", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CdaEndpoint {
    public static final CdaEndpoint INSTANCE = new CdaEndpoint();
    private static final String NA_ALPHA = "na-alpha.realtimemapdata.last-mile.amazon.dev";
    private static final String NA_PROD = "na-prod.realtimemapdata.last-mile.amazon.dev";

    /* JADX INFO: compiled from: CdaServiceImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Stage.values().length];
            try {
                iArr[Stage.BETA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Stage.GAMMA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Stage.PROD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CdaEndpoint() {
    }

    public final String endpoint(ExecutionEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        EnvironmentMetadata metadata = environment.getMetadata();
        if (!Intrinsics.areEqual(metadata != null ? metadata.getCountryCode() : null, "US")) {
            Log.w(UtilityKt.getLOG_TAG(this), "Currently only US is supported!  Defaulting to US/NA endpoint for " + environment + ".countryCode");
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[environment.getStage().ordinal()];
        if (i2 == 1 || i2 == 2) {
            return NA_ALPHA;
        }
        if (i2 == 3) {
            return NA_PROD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
