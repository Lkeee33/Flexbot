package com.amazon.rabbit.android.dvic.presentation.vehicleinspection;

import android.content.Context;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.dvic.R;
import com.amazon.rabbit.android.dvic.models.PhotoError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoErrorUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00028CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0007¨\u0006\b"}, d2 = {"getErrorMessage", "", "Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "context", "Landroid/content/Context;", "errorMessage", "", "(Lcom/amazon/rabbit/android/dvic/models/PhotoError;)I", "RabbitDriverToVehicle-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PhotoErrorUtilsKt {

    /* JADX INFO: compiled from: PhotoErrorUtils.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoError.values().length];
            try {
                iArr[PhotoError.CaptureError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoError.CameraInitError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoError.OpenPreviewError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoError.SaveError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoError.RemoveError.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @StringRes
    private static final int getErrorMessage(PhotoError photoError) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[photoError.ordinal()];
        if (i2 == 1) {
            return R.string.take_photo_clicking_take_photo_button;
        }
        if (i2 == 2) {
            return R.string.vehicle_inspection_checklist_checking_an_issue;
        }
        if (i2 == 3) {
            return R.string.vehicle_inspection_checklist_thumbnail;
        }
        if (i2 == 4) {
            return R.string.take_photo_clicking_use_photo_button;
        }
        if (i2 == 5) {
            return R.string.vehicle_inspection_checklist_unchecking_an_issue;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String getErrorMessage(PhotoError photoError, Context context) {
        Intrinsics.checkNotNullParameter(photoError, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(getErrorMessage(photoError));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
