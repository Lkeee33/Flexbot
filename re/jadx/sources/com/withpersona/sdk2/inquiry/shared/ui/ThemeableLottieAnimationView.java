package com.withpersona.sdk2.inquiry.shared.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ThemeableLottieAnimationView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/ThemeableLottieAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ThemeableLottieAnimationView extends LottieAnimationView {
    public final CoroutineScope scope;
    public final LinkedHashMap srcColorToDestColor;

    public ThemeableLottieAnimationView(Context context) {
        super(context);
        this.srcColorToDestColor = new LinkedHashMap();
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
        setFailureListener(new ThemeableLottieAnimationView$$ExternalSyntheticLambda0());
        addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$$ExternalSyntheticLambda1
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                ThemeableLottieAnimationView._init_$lambda$1(this.f$0, lottieComposition);
            }
        });
    }

    public ThemeableLottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.srcColorToDestColor = new LinkedHashMap();
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
        setFailureListener(new ThemeableLottieAnimationView$$ExternalSyntheticLambda0());
        addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$$ExternalSyntheticLambda1
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                ThemeableLottieAnimationView._init_$lambda$1(this.f$0, lottieComposition);
            }
        });
    }

    public ThemeableLottieAnimationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.srcColorToDestColor = new LinkedHashMap();
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
        setFailureListener(new ThemeableLottieAnimationView$$ExternalSyntheticLambda0());
        addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$$ExternalSyntheticLambda1
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                ThemeableLottieAnimationView._init_$lambda$1(this.f$0, lottieComposition);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Throwable th) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(final ThemeableLottieAnimationView themeableLottieAnimationView, LottieComposition lottieComposition) {
        themeableLottieAnimationView.lottieDrawable.addValueCallback(new KeyPath("**"), LottieProperty.COLOR, new LottieValueCallback<Integer>() { // from class: com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$2$1
            @Override // com.airbnb.lottie.value.LottieValueCallback
            public final Integer getValue(LottieFrameInfo<Integer> lottieFrameInfo) {
                Integer num = (Integer) this.this$0.srcColorToDestColor.get(lottieFrameInfo != null ? lottieFrameInfo.startValue : null);
                if (num != null) {
                    return num;
                }
                if (lottieFrameInfo != null) {
                    return lottieFrameInfo.endValue;
                }
                return null;
            }
        });
        themeableLottieAnimationView.lottieDrawable.addValueCallback(new KeyPath("**"), LottieProperty.STROKE_COLOR, new LottieValueCallback<Integer>() { // from class: com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$2$2
            @Override // com.airbnb.lottie.value.LottieValueCallback
            public final Integer getValue(LottieFrameInfo<Integer> lottieFrameInfo) {
                Integer num = (Integer) this.this$0.srcColorToDestColor.get(lottieFrameInfo != null ? lottieFrameInfo.startValue : null);
                if (num != null) {
                    return num;
                }
                if (lottieFrameInfo != null) {
                    return lottieFrameInfo.endValue;
                }
                return null;
            }
        });
    }

    public final void addColorReplacement(int i2, int i3) {
        this.srcColorToDestColor.put(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }
}
