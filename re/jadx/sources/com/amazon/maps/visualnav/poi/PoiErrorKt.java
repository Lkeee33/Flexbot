package com.amazon.maps.visualnav.poi;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiError.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"getErrorMessage", "", "Lcom/amazon/maps/visualnav/poi/PoiError;", "context", "Landroid/content/Context;", "VisualNavigationAndroidModel_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PoiErrorKt {
    public static final String getErrorMessage(PoiError poiError, Context context) {
        Intrinsics.checkNotNullParameter(poiError, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer messageResId = poiError.getMessageResId();
        if (messageResId != null) {
            return context.getString(messageResId.intValue());
        }
        return null;
    }
}
