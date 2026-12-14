package com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator;

import a.F$$ExternalSyntheticOutline0;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.input.TextInputServiceAndroid$$ExternalSyntheticLambda0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.amazon.driversafety.telematics.DataCollection$$ExternalSyntheticLambda10;
import com.amazon.rabbit.android.data.sync.SyncSchedulerImpl$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.shared.ExtensionsKt;
import com.withpersona.sdk2.inquiry.shared.R$color;
import com.withpersona.sdk2.inquiry.shared.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pi2DotsTabIndicator.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 \u00162\u00020\u0001:\u0002\u0016\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bR*\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/dotsIndicator/Pi2DotsTabIndicator;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "dotsColor", "I", "getDotsColor", "()I", "setDotsColor", "(I)V", "selectedDotColor", "getSelectedDotColor", "setSelectedDotColor", "Companion", "Dot", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Pi2DotsTabIndicator extends FrameLayout {
    public static final double DEFAULT_DOTS_SIZE_DP = 9.0d;
    public static final double DEFAULT_SPACE_BETWEEN_DOTS_DP = 3.0d;
    public final ArgbEvaluator argbEvaluator;
    public float contentWidth;
    public final ArrayList<Dot> dots;
    public int dotsColor;
    public final float dotsCornerRadius;
    public final float dotsSize;
    public Pager pager;
    public final Paint paint;
    public int selectedDotColor;
    public final float selectedDotWidth;
    public final float spaceBetweenDots;

    /* JADX INFO: compiled from: Pi2DotsTabIndicator.kt */
    public static final class Dot {
        public int color;
        public final boolean isSelected;
        public int width;

        public Dot(int i2, int i3, boolean z2) {
            this.width = i2;
            this.color = i3;
            this.isSelected = z2;
        }

        public static Dot copy$default(Dot dot, int i2, int i3, boolean z2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = dot.width;
            }
            if ((i4 & 2) != 0) {
                i3 = dot.color;
            }
            if ((i4 & 4) != 0) {
                z2 = dot.isSelected;
            }
            dot.getClass();
            return new Dot(i2, i3, z2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Dot)) {
                return false;
            }
            Dot dot = (Dot) obj;
            return this.width == dot.width && this.color == dot.color && this.isSelected == dot.isSelected;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isSelected) + F$$ExternalSyntheticOutline0.m(this.color, Integer.hashCode(this.width) * 31, 31);
        }

        public final String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Dot(width=", this.width, ", color=", this.color, ", isSelected="), this.isSelected, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2DotsTabIndicator(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2DotsTabIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pi2DotsTabIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dots = new ArrayList<>();
        this.dotsColor = getContext().getColor(R$color.pi2_dots_tab_indicator);
        this.selectedDotColor = getContext().getColor(R$color.pi2_dots_tab_indicator_fog_700);
        float dpToPx = (float) ExtensionsKt.getDpToPx(9.0d);
        this.dotsSize = dpToPx;
        this.dotsCornerRadius = dpToPx / 2.0f;
        this.spaceBetweenDots = (float) ExtensionsKt.getDpToPx(3.0d);
        this.selectedDotWidth = (float) ExtensionsKt.getDpToPx(23.0d);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.paint = paint;
        this.argbEvaluator = new ArgbEvaluator();
        setWillNotDraw(false);
        if (isInEditMode()) {
            for (int i3 = 0; i3 < 5; i3++) {
                this.dots.add(new Dot((int) this.dotsSize, this.dotsColor, false));
            }
            refreshDots();
        }
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Pi2DotsTabIndicator);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.Pi2DotsTabIndicator_pi2EqualDotsSize, false)) {
                this.selectedDotWidth = dpToPx;
            }
            this.spaceBetweenDots = (float) ExtensionsKt.getDpToPx(typedArrayObtainStyledAttributes.getFloat(R$styleable.Pi2DotsTabIndicator_pi2SpaceBetweenDotsDp, 3.0f));
            setDotsColor(typedArrayObtainStyledAttributes.getColor(R$styleable.Pi2DotsTabIndicator_pi2DotsColor, this.dotsColor));
            setSelectedDotColor(typedArrayObtainStyledAttributes.getColor(R$styleable.Pi2DotsTabIndicator_pi2SelectedDotColor, this.selectedDotColor));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attach$lambda$5(Pi2DotsTabIndicator pi2DotsTabIndicator) {
        pi2DotsTabIndicator.post(new TextInputServiceAndroid$$ExternalSyntheticLambda0(pi2DotsTabIndicator, 3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.OnPageChangeListenerHelper, com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pi2DotsTabIndicator$createOnPageChangedListener$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback, com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pager$addOnPageChangeListener$onPageChangeCallback$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void refreshDots$lambda$2(final Pi2DotsTabIndicator pi2DotsTabIndicator) {
        ArrayList<Dot> arrayList = pi2DotsTabIndicator.dots;
        float f2 = pi2DotsTabIndicator.dotsSize;
        ArrayList<Dot> arrayList2 = pi2DotsTabIndicator.dots;
        Pager pager = pi2DotsTabIndicator.pager;
        if (pager != null) {
            ViewPager2 viewPager2 = pager.viewPager;
            int size = arrayList.size();
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (size < (adapter != null ? adapter.getItemCount() : 0)) {
                RecyclerView.Adapter adapter2 = viewPager2.getAdapter();
                int itemCount = (adapter2 != null ? adapter2.getItemCount() : 0) - arrayList.size();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    arrayList2.add(new Dot((int) f2, pi2DotsTabIndicator.dotsColor, false));
                }
            } else {
                int size2 = arrayList.size();
                RecyclerView.Adapter adapter3 = viewPager2.getAdapter();
                if (size2 > (adapter3 != null ? adapter3.getItemCount() : 0)) {
                    int size3 = arrayList.size();
                    RecyclerView.Adapter adapter4 = viewPager2.getAdapter();
                    int itemCount2 = size3 - (adapter4 != null ? adapter4.getItemCount() : 0);
                    for (int i3 = 0; i3 < itemCount2; i3++) {
                        arrayList.remove(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
                    }
                }
            }
            pi2DotsTabIndicator.requestLayout();
        }
        pi2DotsTabIndicator.refreshDotsColors();
        Iterator<Dot> it = arrayList2.iterator();
        while (it.hasNext()) {
            it.next().width = (int) f2;
        }
        Pager pager2 = pi2DotsTabIndicator.pager;
        if (pager2 == null) {
            return;
        }
        ViewPager2 viewPager3 = pager2.viewPager;
        RecyclerView.Adapter adapter5 = viewPager3.getAdapter();
        if ((adapter5 != null ? adapter5.getItemCount() : 0) > 0) {
            Pager$addOnPageChangeListener$onPageChangeCallback$1 pager$addOnPageChangeListener$onPageChangeCallback$1 = pager2.onPageChangeCallback;
            if (pager$addOnPageChangeListener$onPageChangeCallback$1 != null) {
                viewPager3.unregisterOnPageChangeCallback(pager$addOnPageChangeListener$onPageChangeCallback$1);
            }
            final ?? onPageChangeListenerHelper = new OnPageChangeListenerHelper() { // from class: com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pi2DotsTabIndicator$createOnPageChangedListener$1
                @Override // com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.OnPageChangeListenerHelper
                public final int getPageCount$shared_release() {
                    return this.this$0.dots.size();
                }

                @Override // com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.OnPageChangeListenerHelper
                public final void onPageScrolled$shared_release(float f3, int i4, int i5) {
                    float f4;
                    Pi2DotsTabIndicator pi2DotsTabIndicator2 = this.this$0;
                    Pi2DotsTabIndicator.Dot dot = (Pi2DotsTabIndicator.Dot) CollectionsKt___CollectionsKt.getOrNull(pi2DotsTabIndicator2.dots, i4);
                    if (dot == null) {
                        return;
                    }
                    float f5 = 1;
                    float f6 = pi2DotsTabIndicator2.dotsSize + ((f5 - f3) * (pi2DotsTabIndicator2.selectedDotWidth - pi2DotsTabIndicator2.dotsSize));
                    dot.width = (int) f6;
                    if (i5 < 0 || i5 >= pi2DotsTabIndicator2.dots.size()) {
                        f4 = 0.0f;
                    } else {
                        Object obj = pi2DotsTabIndicator2.dots.get(i5);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        Pi2DotsTabIndicator.Dot dot2 = (Pi2DotsTabIndicator.Dot) obj;
                        f4 = pi2DotsTabIndicator2.dotsSize + ((pi2DotsTabIndicator2.selectedDotWidth - pi2DotsTabIndicator2.dotsSize) * f3);
                        dot2.width = (int) f4;
                        Object objEvaluate = pi2DotsTabIndicator2.argbEvaluator.evaluate(f3, Integer.valueOf(pi2DotsTabIndicator2.selectedDotColor), Integer.valueOf(pi2DotsTabIndicator2.dotsColor));
                        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) objEvaluate).intValue();
                        Object objEvaluate2 = pi2DotsTabIndicator2.argbEvaluator.evaluate(f3, Integer.valueOf(pi2DotsTabIndicator2.dotsColor), Integer.valueOf(pi2DotsTabIndicator2.selectedDotColor));
                        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                        dot2.color = ((Integer) objEvaluate2).intValue();
                        dot.color = iIntValue;
                    }
                    if (pi2DotsTabIndicator2.contentWidth > pi2DotsTabIndicator2.getMeasuredWidth()) {
                        float f7 = pi2DotsTabIndicator2.spaceBetweenDots + pi2DotsTabIndicator2.dotsSize;
                        float f8 = i4 + f3;
                        float f9 = ((pi2DotsTabIndicator2.spaceBetweenDots + pi2DotsTabIndicator2.dotsSize) * (f8 - f5)) + f6 + f4;
                        float f10 = (pi2DotsTabIndicator2.spaceBetweenDots + pi2DotsTabIndicator2.dotsSize) * f8;
                        float measuredWidth = (f9 - pi2DotsTabIndicator2.getMeasuredWidth()) + f7;
                        float f11 = f10 - f7;
                        if (pi2DotsTabIndicator2.getScrollX() < measuredWidth) {
                            pi2DotsTabIndicator2.setScrollX((int) Math.min(Math.max(measuredWidth, 0.0f), pi2DotsTabIndicator2.contentWidth - pi2DotsTabIndicator2.getMeasuredWidth()));
                        } else if (pi2DotsTabIndicator2.getScrollX() > f11) {
                            pi2DotsTabIndicator2.setScrollX((int) Math.min(Math.max(f11, 0.0f), pi2DotsTabIndicator2.contentWidth - pi2DotsTabIndicator2.getMeasuredWidth()));
                        }
                    } else {
                        pi2DotsTabIndicator2.setScrollX(0);
                    }
                    pi2DotsTabIndicator2.invalidate();
                }

                @Override // com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.OnPageChangeListenerHelper
                public final void resetPosition$shared_release(int i4) {
                    Pi2DotsTabIndicator pi2DotsTabIndicator2 = this.this$0;
                    ((Pi2DotsTabIndicator.Dot) pi2DotsTabIndicator2.dots.get(i4)).width = (int) pi2DotsTabIndicator2.dotsSize;
                    ((Pi2DotsTabIndicator.Dot) pi2DotsTabIndicator2.dots.get(i4)).color = pi2DotsTabIndicator2.dotsColor;
                    pi2DotsTabIndicator2.invalidate();
                }
            };
            Intrinsics.checkNotNullParameter(onPageChangeListenerHelper, "onPageChangeListenerHelper");
            ?? r8 = new ViewPager2.OnPageChangeCallback() { // from class: com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pager$addOnPageChangeListener$onPageChangeCallback$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrolled(int i4, float f3, int i5) {
                    super.onPageScrolled(i4, f3, i5);
                    onPageScrolled(f3, i4);
                }
            };
            pager2.onPageChangeCallback = r8;
            viewPager3.registerOnPageChangeCallback(r8);
            onPageChangeListenerHelper.onPageScrolled(0.0f, viewPager3.getCurrentItem());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new DataCollection$$ExternalSyntheticLambda10(this, 3));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float measuredWidth = this.contentWidth >= ((float) getMeasuredWidth()) ? 0.0f : (getMeasuredWidth() - this.contentWidth) / 2.0f;
        Iterator<Dot> it = this.dots.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        float f2 = measuredWidth;
        while (it.hasNext()) {
            Dot next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Dot dot = next;
            int i2 = dot.color;
            Paint paint = this.paint;
            paint.setColor(i2);
            float f3 = f2 + dot.width;
            float f4 = this.dotsSize;
            float f5 = this.dotsCornerRadius;
            Canvas canvas2 = canvas;
            canvas2.drawRoundRect(f2, 0.0f, f3, f4, f5, f5, paint);
            f2 += dot.width + this.spaceBetweenDots;
            canvas = canvas2;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        if (getLayoutDirection() == 1) {
            setRotation(180.0f);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        float size;
        super.onMeasure(i2, i3);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingEnd = getPaddingEnd() + getPaddingStart();
        ArrayList<Dot> arrayList = this.dots;
        boolean zIsEmpty = arrayList.isEmpty();
        float f2 = this.dotsSize;
        if (zIsEmpty) {
            size = paddingEnd;
        } else {
            size = paddingEnd + ((arrayList.size() - 1) * f2) + this.selectedDotWidth + (this.spaceBetweenDots * (arrayList.size() - 1));
        }
        this.contentWidth = size;
        setMeasuredDimension(Math.min((int) size, size2), (int) f2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new SyncSchedulerImpl$$ExternalSyntheticLambda0(this, 3));
    }

    public final void refreshDots() {
        if (this.pager == null) {
            return;
        }
        post(new Runnable() { // from class: com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pi2DotsTabIndicator$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Pi2DotsTabIndicator.refreshDots$lambda$2(this.f$0);
            }
        });
    }

    public final void refreshDotsColors() {
        ArrayList<Dot> arrayList = this.dots;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Pager pager = this.pager;
            if (pager != null) {
                arrayList.get(i2).color = i2 == pager.viewPager.getCurrentItem() ? this.selectedDotColor : this.dotsColor;
                invalidate();
            }
            i2++;
        }
    }

    public final void setDotsColor(int i2) {
        this.dotsColor = i2;
        refreshDotsColors();
    }

    public final void setSelectedDotColor(int i2) {
        this.selectedDotColor = i2;
        refreshDotsColors();
    }
}
