package com.amazon.rabbit.android.onroad.core.substops;

import androidx.annotation.StringRes;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.SubstopRequirement;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.icon.RDSIcon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopRequirementsHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002¨\u0006\u0007"}, d2 = {"stringRes", "", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/SubstopRequirement;", ExtendedNewsfeedRow.ICON, "Lcom/amazon/rds/icon/RDSIcon;", "metricAttribute", "", "RabbitAndroidOnRoadCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SubstopRequirementsHelperKt {

    /* JADX INFO: compiled from: SubstopRequirementsHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubstopRequirement.values().length];
            try {
                iArr[SubstopRequirement.NEEDS_ACCESSIBILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubstopRequirement.REQUIRE_BOX_CUTTERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubstopRequirement.VERIFY_AGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubstopRequirement.COLLECT_CASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SubstopRequirement.GET_SIGNATURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SubstopRequirement.VERIFY_OTP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SubstopRequirement.RECIPIENT_REQUIRED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SubstopRequirement.NO_RECIPIENT_REQUIRED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SubstopRequirement.DONT_KNOCK_OR_RING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SubstopRequirement.EDV_VERIFY_BAG_ID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final RDSIcon icon(SubstopRequirement substopRequirement) {
        Intrinsics.checkNotNullParameter(substopRequirement, "<this>");
        if (WhenMappings.$EnumSwitchMapping$0[substopRequirement.ordinal()] == 1) {
            return RDSIcon.ACCESSIBILITY;
        }
        return null;
    }

    public static final String metricAttribute(SubstopRequirement substopRequirement) {
        Intrinsics.checkNotNullParameter(substopRequirement, "<this>");
        if (WhenMappings.$EnumSwitchMapping$0[substopRequirement.ordinal()] == 1) {
            return "accessibility_needs_badge";
        }
        return null;
    }

    @StringRes
    public static final int stringRes(SubstopRequirement substopRequirement) {
        Intrinsics.checkNotNullParameter(substopRequirement, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[substopRequirement.ordinal()]) {
            case 1:
                return R.string.substop_requirement_accessibility_needs;
            case 2:
                return R.string.substop_requirement_require_box_cutters;
            case 3:
                return R.string.substop_requirement_verify_age;
            case 4:
                return R.string.substop_requirement_collect_cash;
            case 5:
                return R.string.substop_requirement_get_signature;
            case 6:
                return R.string.substop_requirement_verify_otp;
            case 7:
                return R.string.substop_requirement_recipient_required;
            case 8:
                return R.string.substop_requirement_no_recipient_required;
            case 9:
                return R.string.substop_requirement_dont_knock_or_ring;
            case 10:
                return R.string.stop_detail_scan_spoo_id;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
