package com.amazon.rds;

import android.content.Context;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSExtensions.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0002\u001a%\u0010\b\u001a\u00020\t*\u00020\n2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\u0010\u000e\u001a\u0014\u0010\u000f\u001a\u00020\t*\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¨\u0006\u0011"}, d2 = {"themeColor", "", "Landroid/content/Context;", "attrRes", "isRTLModeEnabled", "", "setTextDirection", "context", "setBackgroundColorByResourceId", "", "Landroid/view/View;", "colorId", CrashDetailKeys.CLASS_NAME, "", "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/String;)V", "enableDisableView", "enabled", "RDSCustomComponentsAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RDSExtensionsKt {
    public static final void enableDisableView(View view, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setEnabled(z2);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                enableDisableView(childAt, z2);
            }
        }
    }

    public static final boolean isRTLModeEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static final void setBackgroundColorByResourceId(View view, @ColorRes Integer num, String className) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(className, "className");
        if (num != null) {
            try {
                view.setBackgroundColor(view.getContext().getColor(num.intValue()));
            } catch (Exception unused) {
                Log.e(className, "Invalid color resource Id: " + num);
            }
        }
    }

    public static final int setTextDirection(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isRTLModeEnabled(context) ? 4 : 3;
    }

    public static final int themeColor(Context context, @AttrRes int i2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.data;
    }
}
