package com.amazon.rabbit.doorstepservices.shared.util;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewsUtil.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/shared/util/ViewsUtil;", "", "<init>", "()V", "setListViewHeightInScrollView", "", "listView", "Landroid/widget/ListView;", "prepareSpannableStringForPattern", "Landroid/text/SpannableString;", "fullString", "", "patternString", "patternResource", "", "context", "Landroid/content/Context;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewsUtil {
    public static final ViewsUtil INSTANCE = new ViewsUtil();

    private ViewsUtil() {
    }

    public final SpannableString prepareSpannableStringForPattern(String fullString, String patternString, int patternResource, Context context) {
        Intrinsics.checkNotNullParameter(fullString, "fullString");
        Intrinsics.checkNotNullParameter(patternString, "patternString");
        Intrinsics.checkNotNullParameter(context, "context");
        SpannableString spannableString = new SpannableString(fullString);
        Matcher matcher = Pattern.compile(patternString).matcher(fullString);
        while (matcher.find()) {
            spannableString.setSpan(new TextAppearanceSpan(context, patternResource), matcher.start(), matcher.end(), 33);
        }
        return spannableString;
    }

    public final void setListViewHeightInScrollView(ListView listView) {
        Intrinsics.checkNotNullParameter(listView, "listView");
        int paddingTop = listView.getPaddingTop() + listView.getPaddingBottom();
        int count = listView.getAdapter().getCount();
        for (int i2 = 0; i2 < count; i2++) {
            View view = listView.getAdapter().getView(i2, null, listView);
            view.measure(0, 0);
            paddingTop += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = ((listView.getCount() - 1) * listView.getDividerHeight()) + paddingTop;
        listView.setLayoutParams(layoutParams);
        listView.requestLayout();
    }
}
