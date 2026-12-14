package com.withpersona.sdk2.inquiry.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.amazon.visualnav.internal.ui.MapConsumerV2$$ExternalSyntheticLambda5;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.withpersona.sdk2.inquiry.steps.ui.view.SignatureView;
import com.withpersona.sdk2.inquiry.ui.databinding.Pi2SignatureBottomSheetBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignatureBottomSheetController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SignatureBottomSheetController {
    public final ViewGroup contentView;
    public UiScreenRunner$$ExternalSyntheticLambda12 currentOnCompleteListener;
    public final Lazy<Pi2SignatureBottomSheetBinding> lazyBinding;
    public boolean setup;

    public SignatureBottomSheetController(ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
        this.lazyBinding = LazyKt.lazy(new MapConsumerV2$$ExternalSyntheticLambda5(this, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pi2SignatureBottomSheetBinding lazyBinding$lambda$0(SignatureBottomSheetController signatureBottomSheetController) {
        return Pi2SignatureBottomSheetBinding.inflate(LayoutInflater.from(signatureBottomSheetController.contentView.getContext()), signatureBottomSheetController.contentView, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupIfNeeded$lambda$11(SignatureBottomSheetController signatureBottomSheetController) {
        UiScreenRunner$$ExternalSyntheticLambda12 uiScreenRunner$$ExternalSyntheticLambda12 = signatureBottomSheetController.currentOnCompleteListener;
        if (uiScreenRunner$$ExternalSyntheticLambda12 != null) {
            uiScreenRunner$$ExternalSyntheticLambda12.invoke(Boolean.TRUE, null);
        }
        signatureBottomSheetController.currentOnCompleteListener = null;
        signatureBottomSheetController.getBinding().signatureCanvas.clearCanvas();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupIfNeeded$lambda$13(SignatureBottomSheetController signatureBottomSheetController, View view) {
        signatureBottomSheetController.getBinding().signatureCanvas.clearCanvas();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupIfNeeded$lambda$14(SignatureBottomSheetController signatureBottomSheetController, BottomSheetBehavior bottomSheetBehavior, View view) {
        Bitmap bitmapCreateBitmap;
        UiScreenRunner$$ExternalSyntheticLambda12 uiScreenRunner$$ExternalSyntheticLambda12 = signatureBottomSheetController.currentOnCompleteListener;
        if (uiScreenRunner$$ExternalSyntheticLambda12 != null) {
            Boolean bool = Boolean.FALSE;
            SignatureView signatureView = signatureBottomSheetController.getBinding().signatureCanvas;
            Bitmap bitmap = signatureView.signatureBitmap;
            if (signatureView.signatureRectF.isEmpty() || bitmap == null) {
                bitmapCreateBitmap = null;
            } else {
                signatureView.updateSignatureRectF();
                float f2 = signatureView.signatureRectF.left;
                Paint paint = signatureView.paint;
                RectF rectF = new RectF(f2 - paint.getStrokeWidth(), signatureView.signatureRectF.top - paint.getStrokeWidth(), paint.getStrokeWidth() + signatureView.signatureRectF.right, paint.getStrokeWidth() + signatureView.signatureRectF.bottom);
                Rect rect = new Rect();
                rectF.roundOut(rect);
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                bitmapCreateBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(0);
                canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
            }
            uiScreenRunner$$ExternalSyntheticLambda12.invoke(bool, bitmapCreateBitmap);
        }
        signatureBottomSheetController.currentOnCompleteListener = null;
        bottomSheetBehavior.setState(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$2(SignatureBottomSheetController signatureBottomSheetController) {
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(signatureBottomSheetController.getBinding().bottomSheet);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
    }

    public final Pi2SignatureBottomSheetBinding getBinding() {
        return this.lazyBinding.getValue();
    }
}
