package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda18;
import androidx.core.app.NotificationCompat;
import com.amazon.lastmile.mobile.cache.AssetQueries$$ExternalSyntheticLambda10;
import com.amazon.rabbit.breaks.business.BreaksMetricsHelper;
import com.facebook.react.uimanager.ViewProps;
import com.reactcommunity.rndatetimepicker.Common;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\u0006\u001a\u00020\u0005*\u00020\b2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\n\u001a9\u0010\u0013\u001a\u00020\u0012*\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\u00012\b\b\u0003\u0010\r\u001a\u00020\u00012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0013\u0010\u0014\u001a1\u0010\u0018\u001a\u00020\u0016*\u00020\u000f2\b\b\u0001\u0010\u0015\u001a\u00020\u00012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u000e¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\u0016*\u00020\u000f2\b\b\u0001\u0010\u0015\u001a\u00020\u00012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u000e¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroid/view/ViewGroup;", "", "layoutId", "", "attachToRoot", "Landroid/view/View;", "inflate", "(Landroid/view/ViewGroup;IZ)Landroid/view/View;", "Landroid/view/LayoutInflater;", "container", "(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;Z)Landroid/view/View;", "Landroid/content/Context;", "title", NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Function1;", "Landroidx/appcompat/app/AlertDialog$Builder;", "", "setActions", "Landroidx/appcompat/app/AlertDialog;", BreaksMetricsHelper.ALERT_METRIC_TAG, "(Landroid/content/Context;IILkotlin/jvm/functions/Function1;)Landroidx/appcompat/app/AlertDialog;", "stringId", "", ViewProps.ON_CLICK, Common.POSITIVE, "(Landroidx/appcompat/app/AlertDialog$Builder;ILkotlin/jvm/functions/Function1;)V", Common.NEGATIVE, "RabbitAndroidCommon_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewExtensionsKt {
    public static final AlertDialog alert(Context context, @StringRes int i2, @StringRes int i3, Function1<? super AlertDialog.Builder, ? extends Object> setActions) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(setActions, "setActions");
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        if (i2 != 0) {
            builder.setTitle(i2);
        }
        if (i3 != 0) {
            builder.setMessage(i3);
        }
        setActions.invoke(builder);
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        return alertDialogCreate;
    }

    public static /* synthetic */ AlertDialog alert$default(Context context, int i2, int i3, Function1 function1, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return alert(context, i2, i3, function1);
    }

    public static final View inflate(LayoutInflater layoutInflater, @LayoutRes int i2, ViewGroup viewGroup, boolean z2) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        View viewInflate = layoutInflater.inflate(i2, viewGroup, z2);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final View inflate(ViewGroup viewGroup, @LayoutRes int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, z2);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* synthetic */ View inflate$default(LayoutInflater layoutInflater, int i2, ViewGroup viewGroup, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return inflate(layoutInflater, i2, viewGroup, z2);
    }

    public static /* synthetic */ View inflate$default(ViewGroup viewGroup, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return inflate(viewGroup, i2, z2);
    }

    public static final void negative(AlertDialog.Builder builder, @StringRes int i2, final Function1<? super Integer, Unit> onClick) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        builder.setNegativeButton(i2, new DialogInterface.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.view.ViewExtensionsKt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                ViewExtensionsKt.negative$lambda$1(onClick, dialogInterface, i3);
            }
        });
    }

    public static /* synthetic */ void negative$default(AlertDialog.Builder builder, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new TimePickerKt$$ExternalSyntheticLambda18(8);
        }
        negative(builder, i2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit negative$lambda$0(int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void negative$lambda$1(Function1 function1, DialogInterface dialogInterface, int i2) {
        function1.invoke(Integer.valueOf(i2));
    }

    public static final void positive(AlertDialog.Builder builder, @StringRes int i2, final Function1<? super Integer, Unit> onClick) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        builder.setPositiveButton(i2, new DialogInterface.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.view.ViewExtensionsKt$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                ViewExtensionsKt.positive$lambda$1(onClick, dialogInterface, i3);
            }
        });
    }

    public static /* synthetic */ void positive$default(AlertDialog.Builder builder, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new AssetQueries$$ExternalSyntheticLambda10(6);
        }
        positive(builder, i2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit positive$lambda$0(int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void positive$lambda$1(Function1 function1, DialogInterface dialogInterface, int i2) {
        function1.invoke(Integer.valueOf(i2));
    }
}
