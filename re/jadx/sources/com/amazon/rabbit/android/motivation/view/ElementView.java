package com.amazon.rabbit.android.motivation.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.amazon.rabbit.android.motivation.data.model.MotivationalScreenType;
import com.amazon.rabbit.android.motivation.download.imagecaching.CachedImageProvider;
import com.amazon.rabbit.transportermotivation.R;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ElementView.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0004J\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/motivation/view/ElementView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cachedImageProvider", "Lcom/amazon/rabbit/android/motivation/download/imagecaching/CachedImageProvider;", "getCachedImageProvider", "()Lcom/amazon/rabbit/android/motivation/download/imagecaching/CachedImageProvider;", "getCachedImage", "Landroid/graphics/Bitmap;", Constants.URL_ENCODING, "", "screenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "setupMargin", "", "setupMargin$RabbitTransporterMotivation_Kotlin_release", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ElementView extends LinearLayout {
    private final CachedImageProvider cachedImageProvider;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ElementView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ElementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElementView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cachedImageProvider = new CachedImageProvider(context);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
    }

    public /* synthetic */ ElementView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public final Bitmap getCachedImage(String url, MotivationalScreenType screenType) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.cachedImageProvider.getImage(url, screenType);
    }

    public final CachedImageProvider getCachedImageProvider() {
        return this.cachedImageProvider;
    }

    public final void setupMargin$RabbitTransporterMotivation_Kotlin_release() {
        int dimension = (int) getResources().getDimension(R.dimen.meridianSpacing400);
        setPadding(dimension, 0, dimension, 0);
    }
}
