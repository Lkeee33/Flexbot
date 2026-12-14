package com.withpersona.sdk2.inquiry.governmentid.captureTips;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.withpersona.sdk2.inquiry.governmentid.databinding.Pi2GovernmentidStaticCaptureTipsBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StaticCaptureTipsView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/captureTips/StaticCaptureTipsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StaticCaptureTipsView extends LinearLayout {
    public final Pi2GovernmentidStaticCaptureTipsBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StaticCaptureTipsView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StaticCaptureTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticCaptureTipsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Pi2GovernmentidStaticCaptureTipsBinding pi2GovernmentidStaticCaptureTipsBindingInflate = Pi2GovernmentidStaticCaptureTipsBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(pi2GovernmentidStaticCaptureTipsBindingInflate, "inflate(...)");
        this.binding = pi2GovernmentidStaticCaptureTipsBindingInflate;
    }

    public /* synthetic */ StaticCaptureTipsView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}
