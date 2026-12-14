package com.amazon.rabbit.android.dvic.business.avi.utils;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextSelectorAVI.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/avi/utils/TextSelectorAVI;", "", "<init>", "()V", "headerTextSelector", "", "stateAVI", "Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;", "context", "Landroid/content/Context;", "subTextSelector", "btnTextSelector", "secondBtnTextSelector", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TextSelectorAVI {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: TextSelectorAVI.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanStateAVI.values().length];
            try {
                iArr[ScanStateAVI.SCAN_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanStateAVI.SCAN_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanStateAVI.SCAN_DRIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScanStateAVI.PARK_FIRST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String btnTextSelector(ScanStateAVI stateAVI, Context context) {
        Intrinsics.checkNotNullParameter(stateAVI, "stateAVI");
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = WhenMappings.$EnumSwitchMapping$0[stateAVI.ordinal()];
        if (i2 == 1) {
            String string = context.getString(R.string.AVI_scanned_scan_complete_btn);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i2 == 2) {
            String string2 = context.getString(R.string.AVI_button_yes);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i2 == 3) {
            String string3 = context.getString(R.string.AVI_button_i_drive_through);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R.string.AVI_finish_all_work_and_park_confirmation_button);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    public final String headerTextSelector(ScanStateAVI stateAVI, Context context) {
        Intrinsics.checkNotNullParameter(stateAVI, "stateAVI");
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = WhenMappings.$EnumSwitchMapping$0[stateAVI.ordinal()];
        if (i2 == 1) {
            String string = context.getString(R.string.AVI_scanned_main_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i2 == 2) {
            String string2 = context.getString(R.string.AVI_no_scan_main_text);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i2 == 3) {
            String string3 = context.getString(R.string.AVI_modal_scanner_drive_now_main);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R.string.AVI_finish_all_work_and_park);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    public final String secondBtnTextSelector(ScanStateAVI stateAVI, Context context) {
        Intrinsics.checkNotNullParameter(stateAVI, "stateAVI");
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = WhenMappings.$EnumSwitchMapping$0[stateAVI.ordinal()];
        if (i2 == 1) {
            return "";
        }
        if (i2 == 2) {
            String string = context.getString(R.string.AVI_button_no);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        String string2 = context.getString(R.string.AVI_button_tunnel_is_unavailable);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final String subTextSelector(ScanStateAVI stateAVI, Context context) {
        Intrinsics.checkNotNullParameter(stateAVI, "stateAVI");
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = WhenMappings.$EnumSwitchMapping$0[stateAVI.ordinal()];
        if (i2 == 1) {
            String string = context.getString(R.string.AVI_scanned_sub_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i2 == 2) {
            return "";
        }
        if (i2 == 3) {
            String string2 = context.getString(R.string.AVI_modal_scanner_drive_now_sub);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = context.getString(R.string.AVI_finish_all_work_and_park_sub);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }
}
