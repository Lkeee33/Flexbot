package com.amazon.rabbit.android.securedelivery.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.securedelivery.R;
import com.amazon.rabbit.android.securedelivery.databinding.SecureDeliveryBannerBinding;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryBannerView.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryBannerView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/amazon/rabbit/android/securedelivery/databinding/SecureDeliveryBannerBinding;", ExtendedNewsfeedRow.ICON, "Landroid/widget/ImageView;", "text", "Lcom/amazon/meridian/text/MeridianText;", "setBanner", "", "banner", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryNotification;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureDeliveryBannerView extends LinearLayout {
    private final SecureDeliveryBannerBinding binding;
    private final ImageView icon;
    private final MeridianText text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureDeliveryBannerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        SecureDeliveryBannerBinding secureDeliveryBannerBindingInflate = SecureDeliveryBannerBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerBindingInflate, "inflate(...)");
        this.binding = secureDeliveryBannerBindingInflate;
        ImageView secureDeliveryBannerIcon = secureDeliveryBannerBindingInflate.secureDeliveryBannerIcon;
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerIcon, "secureDeliveryBannerIcon");
        this.icon = secureDeliveryBannerIcon;
        MeridianText secureDeliveryBannerText = secureDeliveryBannerBindingInflate.secureDeliveryBannerText;
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerText, "secureDeliveryBannerText");
        this.text = secureDeliveryBannerText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureDeliveryBannerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        SecureDeliveryBannerBinding secureDeliveryBannerBindingInflate = SecureDeliveryBannerBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerBindingInflate, "inflate(...)");
        this.binding = secureDeliveryBannerBindingInflate;
        ImageView secureDeliveryBannerIcon = secureDeliveryBannerBindingInflate.secureDeliveryBannerIcon;
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerIcon, "secureDeliveryBannerIcon");
        this.icon = secureDeliveryBannerIcon;
        MeridianText secureDeliveryBannerText = secureDeliveryBannerBindingInflate.secureDeliveryBannerText;
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerText, "secureDeliveryBannerText");
        this.text = secureDeliveryBannerText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureDeliveryBannerView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        SecureDeliveryBannerBinding secureDeliveryBannerBindingInflate = SecureDeliveryBannerBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerBindingInflate, "inflate(...)");
        this.binding = secureDeliveryBannerBindingInflate;
        ImageView secureDeliveryBannerIcon = secureDeliveryBannerBindingInflate.secureDeliveryBannerIcon;
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerIcon, "secureDeliveryBannerIcon");
        this.icon = secureDeliveryBannerIcon;
        MeridianText secureDeliveryBannerText = secureDeliveryBannerBindingInflate.secureDeliveryBannerText;
        Intrinsics.checkNotNullExpressionValue(secureDeliveryBannerText, "secureDeliveryBannerText");
        this.text = secureDeliveryBannerText;
    }

    public final void setBanner(SecureDeliveryNotification banner) {
        int identifier;
        Intrinsics.checkNotNullParameter(banner, "banner");
        String icon = banner.getIcon();
        if (icon != null && (identifier = getResources().getIdentifier(icon, R.drawable.class.getSimpleName(), getContext().getPackageName())) > 0) {
            this.icon.setImageResource(identifier);
        }
        String message = banner.getMessage();
        if (message != null) {
            this.text.setText(message);
        }
        invalidate();
        requestLayout();
    }
}
