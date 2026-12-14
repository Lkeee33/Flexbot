package com.amazon.rabbit.android.payments.sdk.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.payments.sdk.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashOnDeliveryPaymentView.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/view/CashOnDeliveryPaymentView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "total", "Lcom/amazon/meridian/text/MeridianText;", "amount", "setLabel", "", "title", "", "setAmount", "text", "inflateView", "initView", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CashOnDeliveryPaymentView extends LinearLayout {
    private MeridianText amount;
    private MeridianText total;

    public CashOnDeliveryPaymentView(Context context) {
        super(context);
        inflateView();
    }

    public CashOnDeliveryPaymentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public CashOnDeliveryPaymentView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private final void inflateView() {
        setOrientation(1);
        View.inflate(getContext(), R.layout.cash_on_delivery_payment_view, this);
        View viewFindViewById = findViewById(R.id.cash_on_delivery_payment_total);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.total = (MeridianText) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.cash_on_delivery_payment_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.amount = (MeridianText) viewFindViewById2;
        initView();
    }

    private final void initView() {
        if (isInEditMode()) {
            MeridianText meridianText = this.total;
            MeridianText meridianText2 = null;
            if (meridianText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("total");
                meridianText = null;
            }
            meridianText.setText("Total");
            MeridianText meridianText3 = this.amount;
            if (meridianText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amount");
            } else {
                meridianText2 = meridianText3;
            }
            meridianText2.setText("$ 1.99");
        }
    }

    public final void setAmount(String text) {
        MeridianText meridianText = this.amount;
        if (meridianText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("amount");
            meridianText = null;
        }
        meridianText.setText(text);
        invalidate();
        requestLayout();
    }

    public final void setLabel(String title) {
        MeridianText meridianText = this.total;
        if (meridianText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("total");
            meridianText = null;
        }
        meridianText.setText(title);
        invalidate();
        requestLayout();
    }
}
