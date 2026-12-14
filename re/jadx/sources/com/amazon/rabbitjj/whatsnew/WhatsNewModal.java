package com.amazon.rabbitjj.whatsnew;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.amazon.jackjack.whatsnew.R;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import com.amazon.rds.modal.RDSModal;
import com.amazon.rds.modal.RDSModalContentView;
import com.amazon.rds.modal.RDSModalFooterView;
import e.X0$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhatsNewModal.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r*\u0001\u001a\u0018\u0000 )2\u00020\u0001:\u0002()B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0016H\u0002J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0016H\u0002J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u0014H\u0002J\u0006\u0010&\u001a\u00020\u001dJ\u0006\u0010'\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001b¨\u0006*"}, d2 = {"Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal;", "", "context", "Landroid/content/Context;", "pages", "", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewPage;", "listener", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal$Listener;", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal$Listener;)V", "modal", "Lcom/amazon/rds/modal/RDSModal;", "pager", "Landroidx/viewpager2/widget/ViewPager2;", "dotsContainer", "Landroid/widget/LinearLayout;", "buttonLayout", "Lcom/amazon/rds/buttonlayout/RDSButtonLayout;", "dismissReported", "", "lastReportedPage", "", "shownAtMs", "", "pageChangeCallback", "com/amazon/rabbitjj/whatsnew/WhatsNewModal$pageChangeCallback$1", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal$pageChangeCallback$1;", "buildAndShow", "", "fitPagerHeightToCurrentPage", "buildDots", "onPageShown", "index", "updateDots", "selectedIndex", "reportDismissed", "completed", "dismiss", "isShowing", "Listener", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WhatsNewModal {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "WhatsNewModal";
    private RDSButtonLayout buttonLayout;
    private final Context context;
    private boolean dismissReported;
    private LinearLayout dotsContainer;
    private int lastReportedPage;
    private final Listener listener;
    private RDSModal modal;
    private final WhatsNewModal$pageChangeCallback$1 pageChangeCallback;
    private ViewPager2 pager;
    private final List<WhatsNewPage> pages;
    private long shownAtMs;

    /* JADX INFO: compiled from: WhatsNewModal.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal$Companion;", "", "<init>", "()V", "TAG", "", "show", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal;", "context", "Landroid/content/Context;", "pages", "", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewPage;", "listener", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal$Listener;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WhatsNewModal show(Context context, List<WhatsNewPage> pages, Listener listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pages, "pages");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (pages.isEmpty()) {
                return null;
            }
            try {
                WhatsNewModal whatsNewModal = new WhatsNewModal(context, pages, listener, defaultConstructorMarker);
                whatsNewModal.buildAndShow();
                return whatsNewModal;
            } catch (Exception e2) {
                Log.e(WhatsNewModal.TAG, "Failed to show What's new modal", e2);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: WhatsNewModal.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/whatsnew/WhatsNewModal$Listener;", "", "onWhatsNewShown", "", "pageCount", "", "onWhatsNewPageViewed", "pageIndex", "onWhatsNewDismissed", "lastPageIndex", "totalPages", "completed", "", "dwellMs", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onWhatsNewDismissed(int lastPageIndex, int totalPages, boolean completed, long dwellMs);

        void onWhatsNewPageViewed(int pageIndex);

        void onWhatsNewShown(int pageCount);
    }

    private WhatsNewModal(Context context, List<WhatsNewPage> list, Listener listener) {
        this.context = context;
        this.pages = list;
        this.listener = listener;
        this.lastReportedPage = -1;
        this.pageChangeCallback = new WhatsNewModal$pageChangeCallback$1(this);
    }

    public /* synthetic */ WhatsNewModal(Context context, List list, Listener listener, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, list, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void buildAndShow() {
        RDSModal rDSModal = new RDSModal(this.context);
        rDSModal.setType(RDSModal.Type.BASE);
        rDSModal.showCloseButton(true);
        RDSButtonLayout rDSButtonLayout = null;
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.view_whats_new_content, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.whats_new_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.pager = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.whats_new_dots);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.dotsContainer = (LinearLayout) viewFindViewById2;
        ViewPager2 viewPager2 = this.pager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(new WhatsNewPagerAdapter(this.pages));
        ViewPager2 viewPager3 = this.pager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager3 = null;
        }
        viewPager3.registerOnPageChangeCallback(this.pageChangeCallback);
        ViewPager2 viewPager4 = this.pager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager4 = null;
        }
        viewPager4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.amazon.rabbitjj.whatsnew.WhatsNewModal$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                WhatsNewModal.buildAndShow$lambda$0(this.f$0, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        buildDots();
        RDSModalContentView rDSModalContentView = new RDSModalContentView(this.context);
        Intrinsics.checkNotNull(viewInflate);
        rDSModalContentView.setCustomView(viewInflate);
        rDSModal.setContentView(rDSModalContentView);
        RDSModalFooterView rDSModalFooterView = new RDSModalFooterView(this.context, RDSModalFooterView.FooterViewType.BUTTON_LAYOUT);
        RDSButtonLayout rDSButtonLayout2 = new RDSButtonLayout(this.context, null, 0, false, false, null, null, false, null, 508, null);
        this.buttonLayout = rDSButtonLayout2;
        rDSButtonLayout2.enablePrimaryButton(true);
        RDSButtonLayout rDSButtonLayout3 = this.buttonLayout;
        if (rDSButtonLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonLayout");
            rDSButtonLayout3 = null;
        }
        rDSButtonLayout3.setPrimaryButtonOnClickListener(new WhatsNewModal$$ExternalSyntheticLambda2(this, rDSModal, 0));
        RDSButtonLayout rDSButtonLayout4 = this.buttonLayout;
        if (rDSButtonLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonLayout");
        } else {
            rDSButtonLayout = rDSButtonLayout4;
        }
        rDSModalFooterView.setButtonLayout(rDSButtonLayout);
        rDSModal.setFooterView(rDSModalFooterView);
        rDSModal.setOnDismissDelegate(new X0$$ExternalSyntheticLambda0(this, 6));
        this.modal = rDSModal;
        this.shownAtMs = SystemClock.elapsedRealtime();
        rDSModal.show();
        onPageShown(0);
        Listener listener = this.listener;
        if (listener != null) {
            listener.onWhatsNewShown(this.pages.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildAndShow$lambda$0(WhatsNewModal whatsNewModal, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i4 - i2 != i8 - i6) {
            ViewPager2 viewPager2 = whatsNewModal.pager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pager");
                viewPager2 = null;
            }
            viewPager2.post(new WhatsNewModal$$ExternalSyntheticLambda4(whatsNewModal, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildAndShow$lambda$1(WhatsNewModal whatsNewModal, RDSModal rDSModal, View view) {
        ViewPager2 viewPager2 = whatsNewModal.pager;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager2 = null;
        }
        if (viewPager2.getCurrentItem() >= CollectionsKt__CollectionsKt.getLastIndex(whatsNewModal.pages)) {
            whatsNewModal.reportDismissed(true);
            rDSModal.dismiss();
            return;
        }
        ViewPager2 viewPager4 = whatsNewModal.pager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager4 = null;
        }
        ViewPager2 viewPager5 = whatsNewModal.pager;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
        } else {
            viewPager3 = viewPager5;
        }
        viewPager4.setCurrentItem(viewPager3.getCurrentItem() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildAndShow$lambda$2(WhatsNewModal whatsNewModal) {
        whatsNewModal.reportDismissed(false);
        ViewPager2 viewPager2 = whatsNewModal.pager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager2 = null;
        }
        viewPager2.unregisterOnPageChangeCallback(whatsNewModal.pageChangeCallback);
        whatsNewModal.modal = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [kotlin.collections.IntIterator, kotlin.ranges.IntProgressionIterator] */
    private final void buildDots() {
        LinearLayout linearLayout = this.dotsContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dotsContainer");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        if (this.pages.size() <= 1) {
            return;
        }
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.whats_new_dot_size);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.whats_new_dot_margin);
        ?? it = CollectionsKt__CollectionsKt.getIndices(this.pages).iterator();
        while (it.hasNext) {
            final int iNextInt = it.nextInt();
            View imageView = new ImageView(this.context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.setMarginStart(dimensionPixelSize2);
            layoutParams.setMarginEnd(dimensionPixelSize2);
            imageView.setLayoutParams(layoutParams);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbitjj.whatsnew.WhatsNewModal$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WhatsNewModal.buildDots$lambda$0$1(this.f$0, iNextInt, view);
                }
            });
            LinearLayout linearLayout2 = this.dotsContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dotsContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildDots$lambda$0$1(WhatsNewModal whatsNewModal, int i2, View view) {
        ViewPager2 viewPager2 = whatsNewModal.pager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fitPagerHeightToCurrentPage() {
        RecyclerView.LayoutManager layoutManager;
        ViewPager2 viewPager2 = this.pager;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager2 = null;
        }
        if (viewPager2.getWidth() == 0) {
            return;
        }
        ViewPager2 viewPager4 = this.pager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager4 = null;
        }
        View childAt = viewPager4.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        ViewPager2 viewPager5 = this.pager;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager5 = null;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(viewPager5.getCurrentItem());
        if (viewFindViewByPosition == null) {
            return;
        }
        ViewPager2 viewPager6 = this.pager;
        if (viewPager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pager");
            viewPager6 = null;
        }
        viewFindViewByPosition.measure(View.MeasureSpec.makeMeasureSpec(viewPager6.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = viewFindViewByPosition.getMeasuredHeight();
        if (measuredHeight > 0) {
            ViewPager2 viewPager7 = this.pager;
            if (viewPager7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pager");
                viewPager7 = null;
            }
            if (viewPager7.getLayoutParams().height != measuredHeight) {
                ViewPager2 viewPager8 = this.pager;
                if (viewPager8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pager");
                    viewPager8 = null;
                }
                ViewPager2 viewPager9 = this.pager;
                if (viewPager9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pager");
                } else {
                    viewPager3 = viewPager9;
                }
                ViewGroup.LayoutParams layoutParams = viewPager3.getLayoutParams();
                layoutParams.height = measuredHeight;
                viewPager8.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPageShown(int index) {
        boolean z2 = index == CollectionsKt__CollectionsKt.getLastIndex(this.pages);
        RDSButtonLayout rDSButtonLayout = this.buttonLayout;
        if (rDSButtonLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonLayout");
            rDSButtonLayout = null;
        }
        String string = this.context.getString(z2 ? R.string.jj_whats_new_done : R.string.jj_whats_new_continue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rDSButtonLayout.setPrimaryButtonText(string);
        updateDots(index);
        if (index != this.lastReportedPage) {
            this.lastReportedPage = index;
            Listener listener = this.listener;
            if (listener != null) {
                listener.onWhatsNewPageViewed(index);
            }
        }
    }

    private final void reportDismissed(boolean completed) {
        int currentItem;
        if (this.dismissReported) {
            return;
        }
        this.dismissReported = true;
        ViewPager2 viewPager2 = this.pager;
        if (viewPager2 != null) {
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pager");
                viewPager2 = null;
            }
            currentItem = viewPager2.getCurrentItem();
        } else {
            currentItem = 0;
        }
        int i2 = currentItem;
        long jElapsedRealtime = this.shownAtMs != 0 ? SystemClock.elapsedRealtime() - this.shownAtMs : 0L;
        Listener listener = this.listener;
        if (listener != null) {
            listener.onWhatsNewDismissed(i2, this.pages.size(), completed, jElapsedRealtime);
        }
    }

    private final void updateDots(int selectedIndex) {
        LinearLayout linearLayout = this.dotsContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dotsContainer");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            LinearLayout linearLayout2 = this.dotsContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dotsContainer");
                linearLayout2 = null;
            }
            View childAt = linearLayout2.getChildAt(i2);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.ImageView");
            ((ImageView) childAt).setImageResource(i2 == selectedIndex ? R.drawable.whats_new_dot_selected : R.drawable.whats_new_dot_unselected);
            i2++;
        }
    }

    public final void dismiss() {
        RDSModal rDSModal = this.modal;
        if (rDSModal != null) {
            rDSModal.dismiss();
        }
    }

    public final boolean isShowing() {
        RDSModal rDSModal = this.modal;
        return rDSModal != null && rDSModal.isShowing();
    }
}
