package com.amazon.eva.core.secsv2;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.lastmile.logger.LoggingStrategy;
import com.amazon.lastmile.mobile.http.config.ContextKeysKt;
import com.amazon.lastmile.mobile.http.config.Country;
import com.amazon.lastmile.mobile.http.config.Environment;
import com.amazon.lastmile.mobile.http.config.MutableTypedMap;
import com.amazon.lastmile.mobile.http.config.MutableTypedMapKt;
import com.amazon.lastmile.mobile.http.config.ParameterKeysKt;
import com.amazon.lastmile.mobile.http.config.Region;
import com.amazon.lastmile.mobile.http.config.TypedKey;
import com.amazon.lastmile.mobile.http.config.TypedMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecsV2HttpClientImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"$\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/Function1;", "Lcom/amazon/lastmile/mobile/http/config/TypedMap;", "Lcom/amazon/lastmile/mobile/http/config/HttpConfiguration;", "httpConfiguration", "Lkotlin/jvm/functions/Function1;", "secs-v2-impl.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SecsV2HttpClientImplKt {
    private static final Function1<TypedMap, TypedMap> httpConfiguration = new Function1<TypedMap, MutableTypedMap>() { // from class: com.amazon.eva.core.secsv2.SecsV2HttpClientImplKt$special$$inlined$httpConfiguration$1
        /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:53:0x00db  */
        @Override // kotlin.jvm.functions.Function1
        public final MutableTypedMap invoke(TypedMap typedMap) {
            int i2;
            String str;
            Intrinsics.checkNotNullParameter(typedMap, "<this>");
            MutableTypedMap MutableTypedMap = MutableTypedMapKt.MutableTypedMap(new Pair[0]);
            Region region = (Region) typedMap.getOrNull(ContextKeysKt.getRegionKey());
            if (region == null) {
                Country country = (Country) typedMap.getOrNull(ContextKeysKt.getCountryKey());
                region = country != null ? country.getRegion() : null;
                if (region == null) {
                    region = Region.NA;
                }
            }
            String logger = LogExtensionsKt.getLogger(typedMap);
            LogLevel logLevel = LogLevel.DEBUG;
            int level = logLevel.getLevel();
            Logger.Companion companion = Logger.Companion;
            if (level >= companion.getMinLevel().getLevel()) {
                LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger, "[SecsV2HttpClientImpl] Region: " + region, null, 8, null);
            }
            TypedKey<String> baseUrlKey = ParameterKeysKt.getBaseUrlKey();
            Environment environment = (Environment) typedMap.getOrNull(ContextKeysKt.getEnvironmentKey());
            int i3 = environment == null ? -1 : SecsV2HttpClientImplKt.WhenMappings.$EnumSwitchMapping$1[environment.ordinal()];
            if (i3 == -1) {
                i2 = SecsV2HttpClientImplKt.WhenMappings.$EnumSwitchMapping$0[region.ordinal()];
                if (i2 == 1) {
                    str = "https://gamma.na.safety-enforcement-config.last-mile.amazon.dev";
                } else {
                    if (i2 == 2 && i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "https://gamma.eu.safety-enforcement-config.last-mile.amazon.dev";
                }
            } else if (i3 == 1) {
                int i4 = SecsV2HttpClientImplKt.WhenMappings.$EnumSwitchMapping$0[region.ordinal()];
                if (i4 == 1) {
                    str = "https://prod.na.safety-enforcement-config.last-mile.amazon.dev";
                } else {
                    if (i4 != 2 && i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "https://prod.eu.safety-enforcement-config.last-mile.amazon.dev";
                }
            } else if (i3 != 2) {
                if (i3 != 3 && i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = SecsV2HttpClientImplKt.WhenMappings.$EnumSwitchMapping$0[region.ordinal()];
                if (i2 == 1) {
                    if (i2 == 2) {
                    }
                    str = "https://gamma.eu.safety-enforcement-config.last-mile.amazon.dev";
                } else {
                    str = "https://gamma.na.safety-enforcement-config.last-mile.amazon.dev";
                }
            } else {
                int i5 = SecsV2HttpClientImplKt.WhenMappings.$EnumSwitchMapping$0[region.ordinal()];
                if (i5 == 1) {
                    str = "https://beta.na.safety-enforcement-config.last-mile.amazon.dev";
                } else {
                    if (i5 != 2 && i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "https://beta.eu.safety-enforcement-config.last-mile.amazon.dev";
                }
            }
            MutableTypedMap.put(baseUrlKey, str);
            String logger2 = LogExtensionsKt.getLogger(typedMap);
            if (logLevel.getLevel() >= companion.getMinLevel().getLevel()) {
                LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger2, PendingValue$$ExternalSyntheticOutline0.m(MutableTypedMap.get(ParameterKeysKt.getBaseUrlKey()), "[SecsV2HttpClientImpl] Base key: "), null, 8, null);
            }
            return MutableTypedMap;
        }
    };

    /* JADX INFO: compiled from: SecsV2HttpClientImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Region.values().length];
            try {
                iArr[Region.NA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Region.EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Region.FE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Environment.values().length];
            try {
                iArr2[Environment.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Environment.BETA.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Environment.GAMMA.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Environment.DEVICE_FARM.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }
}
