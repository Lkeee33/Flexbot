package com.amazon.rabbit.android.shared.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.shared.databinding.InfoTipOverlayBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InfoTipOverlay.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0016\u001a\u00020\u0017H\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/InfoTipOverlay;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "closeButton", "Landroid/widget/ImageView;", "infoContent", "Landroid/widget/TextView;", "listener", "Lcom/amazon/rabbit/android/shared/view/InfoTipOverlay$Listener;", "getListener", "()Lcom/amazon/rabbit/android/shared/view/InfoTipOverlay$Listener;", "setListener", "(Lcom/amazon/rabbit/android/shared/view/InfoTipOverlay$Listener;)V", "onAttachedToWindow", "", "Listener", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InfoTipOverlay extends LinearLayout {
    public static final int $stable = 8;
    private final ImageView closeButton;
    private final TextView infoContent;
    private Listener listener;

    /* JADX INFO: compiled from: InfoTipOverlay.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/InfoTipOverlay$Listener;", "", "onInfoTipDismissed", "", "onInfoTipClicked", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onInfoTipClicked();

        void onInfoTipDismissed();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfoTipOverlay(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        InfoTipOverlayBinding infoTipOverlayBindingInflate = InfoTipOverlayBinding.inflate(LayoutInflater.from(getContext()), this, true);
        ImageView infoTipClose = infoTipOverlayBindingInflate.infoTipClose;
        Intrinsics.checkNotNullExpressionValue(infoTipClose, "infoTipClose");
        this.closeButton = infoTipClose;
        TextView infoTipContents = infoTipOverlayBindingInflate.infoTipContents;
        Intrinsics.checkNotNullExpressionValue(infoTipContents, "infoTipContents");
        this.infoContent = infoTipContents;
        if (context instanceof Listener) {
            this.listener = (Listener) context;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfoTipOverlay(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        InfoTipOverlayBinding infoTipOverlayBindingInflate = InfoTipOverlayBinding.inflate(LayoutInflater.from(getContext()), this, true);
        ImageView infoTipClose = infoTipOverlayBindingInflate.infoTipClose;
        Intrinsics.checkNotNullExpressionValue(infoTipClose, "infoTipClose");
        this.closeButton = infoTipClose;
        TextView infoTipContents = infoTipOverlayBindingInflate.infoTipContents;
        Intrinsics.checkNotNullExpressionValue(infoTipContents, "infoTipContents");
        this.infoContent = infoTipContents;
        if (context instanceof Listener) {
            this.listener = (Listener) context;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfoTipOverlay(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        InfoTipOverlayBinding infoTipOverlayBindingInflate = InfoTipOverlayBinding.inflate(LayoutInflater.from(getContext()), this, true);
        ImageView infoTipClose = infoTipOverlayBindingInflate.infoTipClose;
        Intrinsics.checkNotNullExpressionValue(infoTipClose, "infoTipClose");
        this.closeButton = infoTipClose;
        TextView infoTipContents = infoTipOverlayBindingInflate.infoTipContents;
        Intrinsics.checkNotNullExpressionValue(infoTipContents, "infoTipContents");
        this.infoContent = infoTipContents;
        if (context instanceof Listener) {
            this.listener = (Listener) context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$0(InfoTipOverlay infoTipOverlay, View view) {
        infoTipOverlay.setVisibility(8);
        Listener listener = infoTipOverlay.listener;
        if (listener != null) {
            listener.onInfoTipDismissed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$1(InfoTipOverlay infoTipOverlay, View view) {
        Listener listener = infoTipOverlay.listener;
        if (listener != null) {
            listener.onInfoTipClicked();
        }
    }

    public final Listener getListener() {
        return this.listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.closeButton.setOnClickListener(new InfoTipOverlay$$ExternalSyntheticLambda0(this, 0));
        setOnClickListener(new InfoTipOverlay$$ExternalSyntheticLambda1(this, 0));
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }
}
