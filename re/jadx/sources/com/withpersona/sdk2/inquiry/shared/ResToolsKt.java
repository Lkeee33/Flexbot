package com.withpersona.sdk2.inquiry.shared;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResTools.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ResToolsKt {
    public static final boolean boolFromAttr(Context context, @AttrRes int i2, TypedValue typedValue, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(typedValue, "typedValue");
        if (context.getTheme().resolveAttribute(i2, typedValue, z2) && typedValue.type == 18) {
            return typedValue.data != 0;
        }
        return z3;
    }

    public static /* synthetic */ boolean boolFromAttr$default(Context context, int i2, TypedValue typedValue, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            typedValue = new TypedValue();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            z3 = false;
        }
        return boolFromAttr(context, i2, typedValue, z2, z3);
    }

    @ColorInt
    public static final int getColorFromAttr(Context context, @AttrRes int i2, TypedValue typedValue, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(typedValue, "typedValue");
        context.getTheme().resolveAttribute(i2, typedValue, z2);
        return typedValue.data;
    }

    public static /* synthetic */ int getColorFromAttr$default(Context context, int i2, TypedValue typedValue, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            typedValue = new TypedValue();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return getColorFromAttr(context, i2, typedValue, z2);
    }

    @AnyRes
    public static final Integer resourceIdFromAttr(Context context, @AttrRes int i2, TypedValue typedValue, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(typedValue, "typedValue");
        context.getTheme().resolveAttribute(i2, typedValue, z2);
        if (typedValue.type == 0) {
            return null;
        }
        return Integer.valueOf(typedValue.resourceId);
    }

    public static /* synthetic */ Integer resourceIdFromAttr$default(Context context, int i2, TypedValue typedValue, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            typedValue = new TypedValue();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return resourceIdFromAttr(context, i2, typedValue, z2);
    }

    public static final Integer resourceIdFromName(Context context, String resourceName, ResourceType resourceType) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        String formattedResourceName = ExtensionsKt.getFormattedResourceName(resourceName);
        String resourcePackageName = context.getResources().getResourcePackageName(R$id.pi2_dummy_package_resource);
        int identifier = context.getResources().getIdentifier(formattedResourceName, resourceType.name(), resourcePackageName);
        if (identifier <= 0) {
            Resources resources = context.getResources();
            String lowerCase = resourceType.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            identifier = resources.getIdentifier(formattedResourceName, lowerCase, resourcePackageName);
        }
        if (identifier > 0) {
            return Integer.valueOf(identifier);
        }
        return null;
    }
}
