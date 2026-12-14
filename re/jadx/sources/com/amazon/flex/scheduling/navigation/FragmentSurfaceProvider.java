package com.amazon.flex.scheduling.navigation;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import com.amazon.rabbit.brics.Router;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingSurfaceProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR.\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/amazon/flex/scheduling/navigation/FragmentSurfaceProvider;", "Lcom/amazon/flex/scheduling/navigation/SchedulingSurfaceProvider;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "tag", "Lkotlin/Function3;", "", "Landroid/content/Intent;", "", "deliverActivityResult", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "makeFragment", "<init>", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "createSurfaceView", "(Landroid/content/Context;)Landroid/view/View;", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)Z", "", "onSurfaceAttached", "()V", "Landroidx/fragment/app/FragmentManager;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function0;", "Landroidx/fragment/app/FragmentContainerView;", "container", "Landroidx/fragment/app/FragmentContainerView;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FragmentSurfaceProvider implements SchedulingSurfaceProvider {
    public static final int $stable = 8;
    private FragmentContainerView container;
    private final Function3<Integer, Integer, Intent, Boolean> deliverActivityResult;
    private final FragmentManager fragmentManager;
    private final Function0<Fragment> makeFragment;
    private final String tag;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentSurfaceProvider(FragmentManager fragmentManager, String tag, Function3<? super Integer, ? super Integer, ? super Intent, Boolean> deliverActivityResult, Function0<? extends Fragment> makeFragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(deliverActivityResult, "deliverActivityResult");
        Intrinsics.checkNotNullParameter(makeFragment, "makeFragment");
        this.fragmentManager = fragmentManager;
        this.tag = tag;
        this.deliverActivityResult = deliverActivityResult;
        this.makeFragment = makeFragment;
    }

    public /* synthetic */ FragmentSurfaceProvider(FragmentManager fragmentManager, String str, Function3 function3, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, str, (i2 & 4) != 0 ? new FragmentSurfaceProvider$$ExternalSyntheticLambda0() : function3, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(int i2, int i3, Intent intent) {
        return false;
    }

    @Override // com.amazon.flex.scheduling.navigation.SchedulingSurfaceProvider
    public /* bridge */ boolean applyRoute(SchedulingSurfaceRoute schedulingSurfaceRoute) {
        return super.applyRoute(schedulingSurfaceRoute);
    }

    @Override // com.amazon.flex.scheduling.navigation.SchedulingSurfaceProvider
    public /* bridge */ Router<?> childRouter() {
        return super.childRouter();
    }

    @Override // com.amazon.flex.scheduling.navigation.SchedulingSurfaceProvider
    public View createSurfaceView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentContainerView fragmentContainerView = this.container;
        if (fragmentContainerView != null) {
            return fragmentContainerView;
        }
        FragmentContainerView fragmentContainerView2 = new FragmentContainerView(context);
        fragmentContainerView2.setId(View.generateViewId());
        fragmentContainerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.container = fragmentContainerView2;
        return fragmentContainerView2;
    }

    @Override // com.amazon.flex.scheduling.navigation.SchedulingSurfaceProvider
    public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        return this.deliverActivityResult.invoke(Integer.valueOf(requestCode), Integer.valueOf(resultCode), data).booleanValue();
    }

    @Override // com.amazon.flex.scheduling.navigation.SchedulingSurfaceProvider
    public void onSurfaceAttached() {
        FragmentContainerView fragmentContainerView = this.container;
        if (fragmentContainerView != null && this.fragmentManager.findFragmentByTag(this.tag) == null) {
            this.fragmentManager.beginTransaction().add(fragmentContainerView.getId(), this.makeFragment.invoke(), this.tag).commitNow();
        }
    }

    @Override // com.amazon.flex.scheduling.navigation.SchedulingSurfaceProvider
    public /* bridge */ void onSurfaceDetached() {
        super.onSurfaceDetached();
    }
}
