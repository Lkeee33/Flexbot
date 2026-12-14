package com.scandit.datacapture.core.internal.sdk.ui.cardscarousel;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002)*B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010R0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/ExpandedCardsView;", "Landroid/widget/ListView;", "Landroid/widget/AbsListView$OnScrollListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/CardData;", "newData", "", "setData", "(Ljava/util/List;)V", "Lkotlin/Function1;", "a", "Lkotlin/jvm/functions/Function1;", "getOnScrolled", "()Lkotlin/jvm/functions/Function1;", "setOnScrolled", "(Lkotlin/jvm/functions/Function1;)V", "onScrolled", "Lkotlin/Function0;", "b", "Lkotlin/jvm/functions/Function0;", "getOnSwipeDownFromTop", "()Lkotlin/jvm/functions/Function0;", "setOnSwipeDownFromTop", "(Lkotlin/jvm/functions/Function0;)V", "onSwipeDownFromTop", "Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/CardsCarouselView$Listener;", "e", "Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/CardsCarouselView$Listener;", "getCardEventListener", "()Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/CardsCarouselView$Listener;", "setCardEventListener", "(Lcom/scandit/datacapture/core/internal/sdk/ui/cardscarousel/CardsCarouselView$Listener;)V", "cardEventListener", "com/scandit/datacapture/core/internal/sdk/ui/cardscarousel/w", "CardListenerForwarder", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class ExpandedCardsView extends ListView implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public Function1 onScrolled;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Function0 onSwipeDownFromTop;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f7155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f7156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public CardsCarouselView.Listener cardEventListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CardListenerForwarder f7158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExpandedCardsView$gestureListener$1 f7160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f7161i;

    public final class CardListenerForwarder implements CardsCarouselView.Listener {
        public CardListenerForwarder() {
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView.Listener
        public final Integer iconResForTextChange(String oldText, String newText) {
            Intrinsics.checkNotNullParameter(oldText, "oldText");
            Intrinsics.checkNotNullParameter(newText, "newText");
            CardsCarouselView.Listener listener = ExpandedCardsView.this.cardEventListener;
            if (listener != null) {
                return listener.iconResForTextChange(oldText, newText);
            }
            return null;
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView.Listener
        public final void onCardIconTapped(CardData cardData, Integer num, String str) {
            Intrinsics.checkNotNullParameter(cardData, "cardData");
            CardsCarouselView.Listener listener = ExpandedCardsView.this.cardEventListener;
            if (listener != null) {
                listener.onCardIconTapped(cardData, num, str);
            }
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView.Listener
        public final void onCardTapped(CardData cardData) {
            Intrinsics.checkNotNullParameter(cardData, "cardData");
            CardsCarouselView.Listener listener = ExpandedCardsView.this.cardEventListener;
            if (listener != null) {
                listener.onCardTapped(cardData);
            }
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView.Listener
        public final void onEditableFieldFinishedEditing(CardData cardData, EditText editText) {
            Intrinsics.checkNotNullParameter(cardData, "cardData");
            Intrinsics.checkNotNullParameter(editText, "editText");
            CardsCarouselView.Listener listener = ExpandedCardsView.this.cardEventListener;
            if (listener != null) {
                listener.onEditableFieldFinishedEditing(cardData, editText);
            }
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView.Listener
        public final void onEditableFieldTapped(CardData cardData, EditText editText) {
            Intrinsics.checkNotNullParameter(cardData, "cardData");
            Intrinsics.checkNotNullParameter(editText, "editText");
            CardsCarouselView.Listener listener = ExpandedCardsView.this.cardEventListener;
            if (listener != null) {
                listener.onEditableFieldTapped(cardData, editText);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandedCardsView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandedCardsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.ExpandedCardsView$gestureListener$1] */
    public ExpandedCardsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7155c = new ArrayList();
        w wVar = new w(this);
        this.f7156d = wVar;
        this.f7158f = new CardListenerForwarder();
        setAdapter((ListAdapter) wVar);
        setVerticalFadingEdgeEnabled(true);
        setClipChildren(false);
        setClipToPadding(false);
        setStackFromBottom(true);
        setVerticalScrollBarEnabled(false);
        setDivider(null);
        CardsCarouselView.INSTANCE.getClass();
        setDividerHeight(CardsCarouselView.Companion.getSEPARATOR_HEIGHT$scandit_capture_core());
        setSelector(context.getDrawable(R.color.transparent));
        setFadingEdgeLength(CardsCarouselView.Companion.getSEPARATOR_HEIGHT$scandit_capture_core());
        setPadding(CardsCarouselView.Companion.getSEPARATOR_HEIGHT$scandit_capture_core(), CardsCarouselView.Companion.getSEPARATOR_HEIGHT$scandit_capture_core(), CardsCarouselView.Companion.getSEPARATOR_HEIGHT$scandit_capture_core(), CardsCarouselView.Companion.getSEPARATOR_HEIGHT$scandit_capture_core());
        setOnScrollListener(this);
        this.f7160h = new GestureDetector.SimpleOnGestureListener() { // from class: com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.ExpandedCardsView$gestureListener$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f2, float f3) {
                Function0 function0;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    float x2 = e2.getX() - motionEvent.getX();
                    float y2 = e2.getY() - motionEvent.getY();
                    if (Math.abs(y2) > Math.abs(x2 * 2) && y2 > 0.0f) {
                        ExpandedCardsView expandedCardsView = this.f7163a;
                        if (expandedCardsView.f7159g && (function0 = expandedCardsView.onSwipeDownFromTop) != null) {
                            function0.invoke();
                        }
                    }
                }
                return super.onFling(motionEvent, e2, f2, f3);
            }
        };
        this.f7161i = LazyKt.lazy(new x(context, this));
    }

    public /* synthetic */ ExpandedCardsView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    public static final void access$bind(ExpandedCardsView expandedCardsView, CardView cardView, CardData cardData) {
        expandedCardsView.getClass();
        cardView.setCardData(cardData);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (((int) r4.getY()) < r0.getTop()) goto L10;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy r0 = r3.f7161i
            java.lang.Object r0 = r0.getValue()
            android.view.GestureDetector r0 = (android.view.GestureDetector) r0
            r0.onTouchEvent(r4)
            int r0 = r3.getChildCount()
            r1 = 0
            if (r0 != 0) goto L18
            goto L33
        L18:
            int r0 = r3.getFirstVisiblePosition()
            if (r0 <= 0) goto L1f
            goto L34
        L1f:
            android.view.View r0 = r3.getChildAt(r1)
            java.lang.String r2 = "getChildAt(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            float r2 = r4.getY()
            int r2 = (int) r2
            int r0 = r0.getTop()
            if (r2 >= r0) goto L34
        L33:
            return r1
        L34:
            boolean r3 = super.dispatchTouchEvent(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.ExpandedCardsView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.AbsListView, android.view.View
    public final void onOverScrolled(int i2, int i3, boolean z2, boolean z3) {
        super.onOverScrolled(i2, i3, z2, z3);
        this.f7159g = i3 == 0 && z3;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        Function1 function1 = this.onScrolled;
        if (function1 != null) {
            int paddingTop = 0;
            if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                paddingTop = getPaddingTop() + ((childAt.getHeight() * getFirstVisiblePosition()) - childAt.getTop());
            }
            function1.invoke(Integer.valueOf(paddingTop));
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i2) {
    }

    public final void setCardEventListener(CardsCarouselView.Listener listener) {
        this.cardEventListener = listener;
    }

    public final void setData(List<? extends CardData> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        ArrayList arrayList = this.f7155c;
        arrayList.clear();
        arrayList.addAll(newData);
        this.f7156d.notifyDataSetChanged();
    }

    public final void setOnScrolled(Function1<? super Integer, Unit> function1) {
        this.onScrolled = function1;
    }

    public final void setOnSwipeDownFromTop(Function0<Unit> function0) {
        this.onSwipeDownFromTop = function0;
    }
}
