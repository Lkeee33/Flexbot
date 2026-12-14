package com.amazon.rabbit.android.presentation.genericstackedcontent;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.text.HtmlCompat;
import androidx.core.view.GravityCompat;
import com.amazon.rabbit.android.shared.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BodyTextContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/BodyTextContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/TextContent;", "stringResourceId", "", "<init>", "(I)V", "text", "", "(Ljava/lang/String;)V", "getView", "Landroid/view/View;", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BodyTextContent extends TextContent {
    public static final int $stable = 8;

    public BodyTextContent(int i2) {
        super(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BodyTextContent(String text) {
        super(text);
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        if (getTextResource() != -1) {
            String string = context.getString(getTextResource());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(HtmlCompat.fromHtml(string, 0));
        } else if (!TextUtils.isEmpty(getTextString())) {
            textView.setText(getTextString());
        }
        textView.setGravity(GravityCompat.START);
        textView.setTextAppearance(R.style.KratosBodyText);
        return textView;
    }
}
