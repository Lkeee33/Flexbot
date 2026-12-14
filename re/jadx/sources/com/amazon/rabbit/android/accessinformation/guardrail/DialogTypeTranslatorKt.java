package com.amazon.rabbit.android.accessinformation.guardrail;

import com.amazon.rabbit.android.accessinformation.api.guardrail.AccessDialogType;
import com.amazon.rabbit.android.accessinformation.api.guardrail.modal.data.AccessGuardrailRDSModalType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DialogTypeTranslator.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toAccessGuardrailRDSModalType", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/data/AccessGuardrailRDSModalType;", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/AccessDialogType;", "RabbitAndroidAccessInformation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DialogTypeTranslatorKt {

    /* JADX INFO: compiled from: DialogTypeTranslator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccessDialogType.values().length];
            try {
                iArr[AccessDialogType.CODES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccessDialogType.AMAZON_ACCESS_WITHOUT_IVE_ALREADY_TRIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccessDialogType.AMAZON_ACCESS_WITH_IVE_ALREADY_TRIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final AccessGuardrailRDSModalType toAccessGuardrailRDSModalType(AccessDialogType accessDialogType) {
        Intrinsics.checkNotNullParameter(accessDialogType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[accessDialogType.ordinal()];
        if (i2 == 1) {
            return AccessGuardrailRDSModalType.CODES;
        }
        if (i2 == 2) {
            return AccessGuardrailRDSModalType.AMAZON_ACCESS_WITHOUT_IVE_ALREADY_TRIED;
        }
        if (i2 != 3) {
            return null;
        }
        return AccessGuardrailRDSModalType.AMAZON_ACCESS_WITH_IVE_ALREADY_TRIED;
    }
}
