package com.amazon.rabbit.android.presentation.genericstackedcontent;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.meridian.button.MeridianButton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianButtonContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/MeridianButtonContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "text", "", "listener", "Landroid/view/View$OnClickListener;", "type", "Lcom/amazon/meridian/button/MeridianButton$Type;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/meridian/button/MeridianButton$Size;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;Lcom/amazon/meridian/button/MeridianButton$Type;Lcom/amazon/meridian/button/MeridianButton$Size;)V", "getText", "()Ljava/lang/String;", "viewId", "", "getViewId", "()I", "getView", "Lcom/amazon/meridian/button/MeridianButton;", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianButtonContent implements GenericContent {
    public static final int $stable = 8;
    private final View.OnClickListener listener;
    private final MeridianButton.Size size;
    private final String text;
    private final MeridianButton.Type type;
    private final int viewId;

    public MeridianButtonContent(String text, View.OnClickListener onClickListener, MeridianButton.Type type, MeridianButton.Size size) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(size, "size");
        this.text = text;
        this.listener = onClickListener;
        this.type = type;
        this.size = size;
        this.viewId = View.generateViewId();
    }

    public /* synthetic */ MeridianButtonContent(String str, View.OnClickListener onClickListener, MeridianButton.Type type, MeridianButton.Size size, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : onClickListener, (i2 & 4) != 0 ? MeridianButton.Type.PRIMARY : type, (i2 & 8) != 0 ? MeridianButton.Size.LARGE : size);
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public MeridianButton getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MeridianButton meridianButton = new MeridianButton(context, null, 2, null);
        meridianButton.setId(this.viewId);
        meridianButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        meridianButton.setText(this.text);
        meridianButton.setSize(this.size);
        meridianButton.setType(this.type);
        meridianButton.setOnClickListener(this.listener);
        return meridianButton;
    }

    public final int getViewId() {
        return this.viewId;
    }
}
