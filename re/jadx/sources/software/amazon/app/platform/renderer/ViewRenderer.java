package software.amazon.app.platform.renderer;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.text.BasicTextFieldKt$$ExternalSyntheticLambda10;
import androidx.compose.material3.ProgressIndicatorKt$$ExternalSyntheticLambda27;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import k.Y$$ExternalSyntheticLambda39;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: ViewRenderer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0016\b&\u0018\u0000 +*\n\b\u0000\u0010\u0001 \u0000*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001+B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0013\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00028\u0000¢\u0006\u0002\u0010 J-\u0010!\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00028\u0000H$¢\u0006\u0002\u0010%J\u0015\u0010&\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010 J\u001f\u0010&\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00028\u00002\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0019H\u0016J\b\u0010)\u001a\u00020*H\u0014R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0084.¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b@BX\u0084.¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006,"}, d2 = {"Lsoftware/amazon/app/platform/renderer/ViewRenderer;", "ModelT", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "Lsoftware/amazon/app/platform/renderer/BaseAndroidViewRenderer;", "<init>", "()V", "value", "Landroid/app/Activity;", "activity", "getActivity", "()Landroid/app/Activity;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "parent", "Landroid/view/ViewGroup;", "view", "Landroid/view/View;", "lastModel", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "onAttachListener", "software/amazon/app/platform/renderer/ViewRenderer$onAttachListener$1", "Lsoftware/amazon/app/platform/renderer/ViewRenderer$onAttachListener$1;", "init", "", "createView", "model", "(Lsoftware/amazon/app/platform/presenter/BaseModel;)Landroid/view/View;", "onViewAttached", "resetView", "render", "(Lsoftware/amazon/app/platform/presenter/BaseModel;)V", "inflate", "layoutInflater", "Landroid/view/LayoutInflater;", "initialModel", "(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/view/LayoutInflater;Lsoftware/amazon/app/platform/presenter/BaseModel;)Landroid/view/View;", "renderModel", "(Lsoftware/amazon/app/platform/presenter/BaseModel;Lsoftware/amazon/app/platform/presenter/BaseModel;)V", "onDetach", "releaseViewOnDetach", "", "Companion", "renderer-android-view-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ViewRenderer<ModelT extends BaseModel> implements BaseAndroidViewRenderer<ModelT> {
    private static final Companion Companion = new Companion(0);
    private Activity activity;
    private CoroutineScope coroutineScope;
    private ModelT lastModel;
    private final ViewRenderer$onAttachListener$1 onAttachListener = new View.OnAttachStateChangeListener(this) { // from class: software.amazon.app.platform.renderer.ViewRenderer$onAttachListener$1
        public final /* synthetic */ ViewRenderer<ModelT> this$0;

        /* JADX WARN: Multi-variable type inference failed */
        {
            this.this$0 = this;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v2) {
            Intrinsics.checkNotNullParameter(v2, "v");
            v2.removeOnAttachStateChangeListener(this);
            this.this$0.onViewAttached(v2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v2) {
            Intrinsics.checkNotNullParameter(v2, "v");
        }
    };
    private ViewGroup parent;
    private View view;

    /* JADX INFO: compiled from: ViewRenderer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsoftware/amazon/app/platform/renderer/ViewRenderer$Companion;", "", "<init>", "()V", "renderer-android-view-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    private final View createView(ModelT model) {
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        this.coroutineScope = coroutineScopeMainScope;
        Companion companion = Companion;
        final Activity activity = getActivity();
        final BasicTextFieldKt$$ExternalSyntheticLambda10 block = new BasicTextFieldKt$$ExternalSyntheticLambda10(coroutineScopeMainScope, 5);
        companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (activity.isDestroyed()) {
            block.invoke(activity);
        } else {
            activity.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: software.amazon.app.platform.renderer.ViewRenderer$Companion$doOnDestroy$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity2, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Activity activity3 = activity;
                    if (Intrinsics.areEqual(activity2, activity3)) {
                        activity3.getApplication().unregisterActivityLifecycleCallbacks(this);
                        block.invoke(activity3);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }
            });
        }
        Activity activity2 = getActivity();
        ViewGroup viewGroup = this.parent;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            viewGroup = null;
        }
        LayoutInflater layoutInflater = getActivity().getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        View viewInflate = inflate(activity2, viewGroup, layoutInflater, model);
        this.view = viewInflate;
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createView$lambda$1(CoroutineScope coroutineScope, Activity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onViewAttached(final View view) {
        this.lastModel = null;
        if (view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: software.amazon.app.platform.renderer.ViewRenderer$onViewAttached$$inlined$doOnDetach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                    view.removeOnAttachStateChangeListener(this);
                    ViewRenderer viewRenderer = this;
                    if (viewRenderer.releaseViewOnDetach()) {
                        viewRenderer.onDetach();
                        viewRenderer.resetView(view);
                    }
                }
            });
        } else if (releaseViewOnDetach()) {
            onDetach();
            resetView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewGroup releaseViewOnDetach$lambda$0(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        ViewParent parent = viewGroup.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean releaseViewOnDetach$lambda$1(ViewGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() != 16908290;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetView(final View view) {
        CoroutineScopeKt.cancel$default(getCoroutineScope(), null, 1, null);
        this.view = null;
        this.lastModel = null;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: software.amazon.app.platform.renderer.ViewRenderer$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ViewRenderer.resetView$lambda$0(view, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetView$lambda$0(View view, ViewRenderer viewRenderer) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = viewRenderer.parent;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            viewGroup = null;
        }
        if (parent == viewGroup) {
            ViewGroup viewGroup3 = viewRenderer.parent;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parent");
            } else {
                viewGroup2 = viewGroup3;
            }
            viewGroup2.removeView(view);
        }
    }

    public final Activity getActivity() {
        Activity activity = this.activity;
        if (activity != null) {
            return activity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    public final CoroutineScope getCoroutineScope() {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
        return null;
    }

    public abstract View inflate(Activity activity, ViewGroup parent, LayoutInflater layoutInflater, ModelT initialModel);

    @Override // software.amazon.app.platform.renderer.BaseAndroidViewRenderer
    public final void init(Activity activity, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.activity == null) {
            this.activity = activity;
            this.parent = parent;
        }
        if (this.view == null) {
            this.parent = parent;
        }
        ViewGroup viewGroup = null;
        if (Intrinsics.areEqual(getActivity(), activity)) {
            ViewGroup viewGroup2 = this.parent;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parent");
                viewGroup2 = null;
            }
            if (Intrinsics.areEqual(viewGroup2, parent)) {
                return;
            }
        }
        ViewGroup viewGroup3 = this.parent;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
        } else {
            viewGroup = viewGroup3;
        }
        throw new IllegalStateException(("A ViewRenderer should ever be only attached to one parent view. Current parent is " + viewGroup + ", new parent is " + parent).toString());
    }

    public void onDetach() {
    }

    public boolean releaseViewOnDetach() {
        ViewGroup viewGroup = this.parent;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            viewGroup = null;
        }
        Iterator it = SequencesKt___SequencesKt.takeWhile(SequencesKt__SequencesKt.generateSequence(viewGroup, new Y$$ExternalSyntheticLambda39(11)), new ProgressIndicatorKt$$ExternalSyntheticLambda27(6)).iterator();
        while (it.hasNext()) {
            if (((ViewGroup) it.next()) instanceof RecyclerView) {
                return false;
            }
        }
        return true;
    }

    @Override // software.amazon.app.platform.renderer.Renderer
    /* JADX INFO: renamed from: render */
    public final void mo23456render(ModelT model) {
        Intrinsics.checkNotNullParameter(model, "model");
        View viewCreateView = this.view;
        if (viewCreateView == null) {
            viewCreateView = createView(model);
        }
        ViewGroup viewGroup = this.parent;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            viewGroup = null;
        }
        Iterator<View> it = ViewGroupKt.getChildren(viewGroup).iterator();
        do {
            if (!it.hasNext()) {
                ViewGroup viewGroup3 = this.parent;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parent");
                } else {
                    viewGroup2 = viewGroup3;
                }
                viewGroup2.addView(viewCreateView);
                viewCreateView.removeOnAttachStateChangeListener(this.onAttachListener);
                if (!viewCreateView.isAttachedToWindow()) {
                    viewCreateView.addOnAttachStateChangeListener(this.onAttachListener);
                    break;
                } else {
                    onViewAttached(viewCreateView);
                    break;
                }
            }
        } while (it.next() != viewCreateView);
        if (Intrinsics.areEqual(model, this.lastModel)) {
            return;
        }
        renderModel(model, this.lastModel);
        this.lastModel = model;
    }

    public void renderModel(ModelT model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void renderModel(ModelT model, ModelT lastModel) {
        Intrinsics.checkNotNullParameter(model, "model");
        renderModel(model);
    }
}
