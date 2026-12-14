package com.amazon.rabbit.android.presentation.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawableUtil.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"lookupDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", ExtendedNewsfeedRow.RESOURCE_NAME, "", "RabbitAndroidCommon_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DrawableUtilKt {
    public static final Drawable lookupDrawable(Context context, String resourceName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(resourceName, R.drawable.class.getSimpleName(), context.getPackageName()));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return context.getDrawable(numValueOf.intValue());
        }
        return null;
    }
}
