package com.amazon.rabbit.platform.authentication.ui.utilities;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import com.amazon.rabbit.platform.authentication.ui.R;
import com.amazon.rds.toolbar.RDSToolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/utilities/ViewUtils;", "", "<init>", "()V", "resolveColor", "", "context", "Landroid/content/Context;", "attrRes", "hideToolbar", "", "rootView", "Landroid/view/View;", "setToolbarTransparent", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewUtils {
    public static final ViewUtils INSTANCE = new ViewUtils();

    private ViewUtils() {
    }

    public final void hideToolbar(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ((RDSToolbar) rootView.findViewById(R.id.toolbar)).setVisibility(8);
    }

    public final int resolveColor(Context context, @AttrRes int attrRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(attrRes, typedValue, true);
        return typedValue.data;
    }

    public final void setToolbarTransparent(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }
}
