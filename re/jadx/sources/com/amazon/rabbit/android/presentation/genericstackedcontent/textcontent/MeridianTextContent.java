package com.amazon.rabbit.android.presentation.genericstackedcontent.textcontent;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.presentation.genericstackedcontent.TextContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianTextContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/textcontent/MeridianTextContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/TextContent;", "type", "Lcom/amazon/meridian/text/MeridianText$Type;", "stringResourceId", "", "gravity", "<init>", "(Lcom/amazon/meridian/text/MeridianText$Type;ILjava/lang/Integer;)V", "text", "", "(Lcom/amazon/meridian/text/MeridianText$Type;Ljava/lang/String;Ljava/lang/Integer;)V", "getType", "()Lcom/amazon/meridian/text/MeridianText$Type;", "setType", "(Lcom/amazon/meridian/text/MeridianText$Type;)V", "textGravity", "getTextGravity", "()Ljava/lang/Integer;", "setTextGravity", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getView", "Landroid/view/View;", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianTextContent extends TextContent {
    public static final int $stable = 8;
    private Integer textGravity;
    private MeridianText.Type type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianTextContent(MeridianText.Type type, int i2, Integer num) {
        super(i2);
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.textGravity = num;
    }

    public /* synthetic */ MeridianTextContent(MeridianText.Type type, int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, i2, (i3 & 4) != 0 ? null : num);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianTextContent(MeridianText.Type type, String text, Integer num) {
        super(text);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        this.type = type;
        this.textGravity = num;
    }

    public /* synthetic */ MeridianTextContent(MeridianText.Type type, String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, str, (i2 & 4) != 0 ? null : num);
    }

    public final Integer getTextGravity() {
        return this.textGravity;
    }

    public final MeridianText.Type getType() {
        return this.type;
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MeridianText meridianText = new MeridianText(context, null, 0, 6, null);
        Integer num = this.textGravity;
        if (num != null) {
            Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
            meridianText.setGravity(num.intValue());
        }
        if (getTextResource() != -1) {
            setTextString(context.getString(getTextResource()));
        }
        meridianText.setText(getTextString());
        meridianText.setType(this.type);
        return meridianText;
    }

    public final void setTextGravity(Integer num) {
        this.textGravity = num;
    }

    public final void setType(MeridianText.Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.type = type;
    }
}
