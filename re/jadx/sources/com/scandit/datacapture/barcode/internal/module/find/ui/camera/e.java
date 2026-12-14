package com.scandit.datacapture.barcode.internal.module.find.ui.camera;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.LinearLayout;
import com.scandit.datacapture.barcode.R$string;
import com.withpersona.sdk2.inquiry.steps.ui.UiStepBottomSheet$$ExternalSyntheticLambda3;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class e extends LinearLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4989g = Color.parseColor("#59595966");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f4990h = LazyKt.lazy(a.f4985a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f4991i = LazyKt.lazy(b.f4986a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f4992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4993b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f4995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f4996f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4992a = CollectionsKt__CollectionsKt.emptyList();
        a();
        this.f4995e = new c(this);
        this.f4996f = new d(this);
    }

    public static final void a(Function1 tmp0, View view) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    public static final void b(Function1 tmp0, View view) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    public final void a() {
        setHorizontalGravity(17);
        setVerticalGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (this.f4994d) {
            gradientDrawable.setColor(0);
        } else {
            gradientDrawable.setColor(f4989g);
        }
        gradientDrawable.setCornerRadius(90.0f);
        setBackground(gradientDrawable);
        setShowDividers(2);
        setContentDescription(getContext().getString(R$string.sc_barcode_find_zoom_content_description));
        if (this.f4994d) {
            a(this.f4993b);
            return;
        }
        List list = this.f4992a;
        float f2 = this.f4993b;
        removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            i iVar = new i(context);
            addView(iVar, new LinearLayout.LayoutParams(0, 0));
            iVar.setOnClickListener(new UiStepBottomSheet$$ExternalSyntheticLambda3(this.f4996f, 5));
            iVar.f5005b = fFloatValue;
            iVar.a(fFloatValue);
            boolean z2 = Math.abs(fFloatValue - f2) < 0.001f;
            iVar.setSelected(z2);
            if (z2 && this.f4993b != fFloatValue) {
                this.f4993b = fFloatValue;
                a();
            }
        }
        int iIntValue = list.size() == 2 ? ((Number) f4990h.getValue()).intValue() : ((Number) f4991i.getValue()).intValue();
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setAlpha(0);
        shapeDrawable.setIntrinsicWidth(iIntValue);
        shapeDrawable.setIntrinsicHeight(iIntValue);
        setDividerDrawable(shapeDrawable);
    }

    public final void a(float f2) {
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        i iVar = new i(context);
        addView(iVar, new LinearLayout.LayoutParams(0, 0));
        iVar.setOnClickListener(new e$$ExternalSyntheticLambda0(this.f4995e, 0));
        iVar.f5005b = f2;
        iVar.a(f2);
        iVar.setSelected(true);
        if (this.f4993b == f2) {
            return;
        }
        this.f4993b = f2;
        a();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable state) {
        List<Float> zoomLevels;
        Intrinsics.checkNotNullParameter(state, "state");
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState((Parcelable) bundle.getParcelable("superState", Parcelable.class));
        float[] floatArray = bundle.getFloatArray("zoomLevels");
        if (floatArray != null) {
            Intrinsics.checkNotNull(floatArray);
            zoomLevels = ArraysKt___ArraysKt.toList(floatArray);
        } else {
            zoomLevels = null;
        }
        float f2 = bundle.getFloat("currentZoomLevel");
        if (zoomLevels != null) {
            Intrinsics.checkNotNullParameter(zoomLevels, "zoomLevels");
            this.f4992a = CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.distinct(zoomLevels));
            if (this.f4993b == f2) {
                return;
            }
            this.f4993b = f2;
            a();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        bundle.putFloatArray("zoomLevels", CollectionsKt___CollectionsKt.toFloatArray(this.f4992a));
        bundle.putFloat("currentZoomLevel", this.f4993b);
        return bundle;
    }
}
