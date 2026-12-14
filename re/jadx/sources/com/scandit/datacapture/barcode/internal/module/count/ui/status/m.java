package com.scandit.datacapture.barcode.internal.module.count.ui.status;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.core.internal.sdk.common.async.MainThreadHelperImpl;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class m extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4694d = PixelExtensionsKt.pxFromDp$default(16, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MainThreadHelperImpl f4695e = new MainThreadHelperImpl();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4696a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f4697c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, n statusShowingMode) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(statusShowingMode, "statusShowingMode");
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R$drawable.sc_ic_status_none);
        imageView.setAdjustViewBounds(true);
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        int i2 = f4694d;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 17;
        addView(imageView, layoutParams);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R$drawable.sc_ic_status_none);
        imageView2.setAdjustViewBounds(true);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.0f);
        imageView2.setScaleY(0.0f);
        Intrinsics.checkNotNullParameter(imageView2, "<set-?>");
        this.f4697c = imageView2;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        addView(a(), layoutParams2);
        int iOrdinal = statusShowingMode.ordinal();
        if (iOrdinal == 0) {
            imageView.setVisibility(0);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            imageView.setVisibility(8);
        }
        a(false);
    }

    public final ImageView a() {
        ImageView imageView = this.f4697c;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusIcon");
        return null;
    }

    public final void a(boolean z2) {
        if (this.f4696a) {
            this.f4696a = false;
            f4695e.runOnMainThread(new j(this, false, z2, i.f4684a));
            a(false, z2);
        }
    }

    public final void a(boolean z2, boolean z3) {
        if (z2 && a().getAlpha() == 1.0f) {
            return;
        }
        if (z2 || a().getAlpha() != 0.0f) {
            ImageView imageViewA = a();
            i iVar = i.f4684a;
            MainThreadHelperImpl mainThreadHelperImpl = f4695e;
            mainThreadHelperImpl.runOnMainThread(new j(imageViewA, z2, z3, iVar));
            mainThreadHelperImpl.runOnMainThread(new l(a(), z2, z3, k.f4689a));
        }
    }
}
