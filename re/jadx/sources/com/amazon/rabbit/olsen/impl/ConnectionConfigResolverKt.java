package com.amazon.rabbit.olsen.impl;

import com.amazon.lastmile.mobile.http.config.Environment;
import com.amazon.lastmile.mobile.http.config.Region;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: ConnectionConfigResolver.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"olsenDefaultEndpoint", "", "env", "Lcom/amazon/lastmile/mobile/http/config/Environment;", "region", "Lcom/amazon/lastmile/mobile/http/config/Region;", "client-impl.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConnectionConfigResolverKt {

    /* JADX INFO: compiled from: ConnectionConfigResolver.kt */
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

    public static final String olsenDefaultEndpoint(Environment environment, Region region) {
        if (region == null) {
            region = Region.NA;
        }
        int i2 = environment == null ? -1 : WhenMappings.$EnumSwitchMapping$1[environment.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                int i3 = WhenMappings.$EnumSwitchMapping$0[region.ordinal()];
                if (i3 == 1) {
                    return "wss://us-east-1.prod.olsen.last-mile.amazon.dev";
                }
                if (i3 == 2) {
                    return "wss://eu-central-1.prod.olsen.last-mile.amazon.dev";
                }
                if (i3 == 3) {
                    return "wss://us-east-1.prod.olsen.last-mile.amazon.dev";
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i2 != 2 && i2 != 3 && i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[region.ordinal()];
        if (i4 == 1) {
            return "wss://us-east-1.integ.olsen.last-mile.amazon.dev";
        }
        if (i4 == 2) {
            return "wss://eu-central-1.integ.olsen.last-mile.amazon.dev";
        }
        if (i4 == 3) {
            return "wss://us-east-1.integ.olsen.last-mile.amazon.dev";
        }
        throw new NoWhenBranchMatchedException();
    }
}
