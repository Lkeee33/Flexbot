package androidx.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.constraintlayout.helper.widget.Carousel;
import com.google.android.material.animation.AnimatableView;
import com.google.android.material.search.SearchViewAnimationHelper;
import com.scandit.datacapture.barcode.internal.module.spark.ui.button.n;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentDialog$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ComponentDialog$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                super/*android.app.Dialog*/.onBackPressed();
                break;
            case 1:
                AndroidComposeView.outOfFrameRunnable$lambda$0((AndroidComposeView) obj);
                break;
            case 2:
                ((Carousel) obj).lambda$updateItems$0();
                break;
            case 3:
                SearchViewAnimationHelper searchViewAnimationHelper = (SearchViewAnimationHelper) obj;
                AnimatorSet expandCollapseAnimatorSet = searchViewAnimationHelper.getExpandCollapseAnimatorSet(true);
                expandCollapseAnimatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.1
                    public AnonymousClass1() {
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        SearchViewAnimationHelper searchViewAnimationHelper2 = SearchViewAnimationHelper.this;
                        if (!searchViewAnimationHelper2.searchView.isAdjustNothingSoftInputMode()) {
                            searchViewAnimationHelper2.searchView.requestFocusAndShowKeyboardIfNeeded();
                        }
                        searchViewAnimationHelper2.searchView.setTransitionState(SearchView.TransitionState.SHOWN, true);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        SearchViewAnimationHelper searchViewAnimationHelper2 = SearchViewAnimationHelper.this;
                        searchViewAnimationHelper2.rootView.setVisibility(0);
                        SearchBar searchBar = searchViewAnimationHelper2.searchBar;
                        searchBar.searchBarAnimationHelper.getClass();
                        View view = searchBar.centerView;
                        if (view instanceof AnimatableView) {
                            ((AnimatableView) view).stopAnimation();
                        }
                        if (view != 0) {
                            view.setAlpha(0.0f);
                        }
                    }
                });
                expandCollapseAnimatorSet.start();
                break;
            default:
                n.a((KFunction) obj);
                break;
        }
    }
}
