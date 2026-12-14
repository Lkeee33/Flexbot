package com.amazon.rabbit.returns.framework.gating;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsVersion.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"DEFAULT_TOP_VALUE", "", "versionIsMultiTurn", "", "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "RabbitReturnsFramework-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReturnsVersionKt {
    public static final int DEFAULT_TOP_VALUE = 12;

    /* JADX INFO: compiled from: ReturnsVersion.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReturnsVersion.values().length];
            try {
                iArr[ReturnsVersion.HOMECOMING_VERSION_V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReturnsVersion.HOMECOMING_VERSION_V2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReturnsVersion.HOMECOMING_VERSION_V3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V3.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ReturnsVersion.REVY_BACKHAUL_HOMECOMING_V1.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ReturnsVersion.REVY_BACKHAUL_LIGHTHOUSE_V1.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ReturnsVersion.CRETURNS_VERSION_V2.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ReturnsVersion.CRETURNS_VERSION_V3.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ReturnsVersion.ZAZU_VERSION_V6.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ReturnsVersion.CONTROL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ReturnsVersion.MULTI_TURN_V1.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean versionIsMultiTurn(ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(returnsVersion, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[returnsVersion.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return false;
            case 13:
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
