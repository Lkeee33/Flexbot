package software.amazon.app.platform.renderer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: ViewBindingRenderer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0016J-\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u0018R \u0010\t\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0001@BX\u0084.¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lsoftware/amazon/app/platform/renderer/ViewBindingRenderer;", "ModelT", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "ViewBindingT", "Landroidx/viewbinding/ViewBinding;", "Lsoftware/amazon/app/platform/renderer/ViewRenderer;", "<init>", "()V", "value", "binding", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "Landroidx/viewbinding/ViewBinding;", "inflate", "Landroid/view/View;", "activity", "Landroid/app/Activity;", "parent", "Landroid/view/ViewGroup;", "layoutInflater", "Landroid/view/LayoutInflater;", "initialModel", "(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/view/LayoutInflater;Lsoftware/amazon/app/platform/presenter/BaseModel;)Landroid/view/View;", "inflateViewBinding", "(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/view/LayoutInflater;Lsoftware/amazon/app/platform/presenter/BaseModel;)Landroidx/viewbinding/ViewBinding;", "renderer-android-view-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ViewBindingRenderer<ModelT extends BaseModel, ViewBindingT extends ViewBinding> extends ViewRenderer<ModelT> {
    private ViewBindingT binding;

    public final ViewBindingT getBinding() {
        ViewBindingT viewbindingt = this.binding;
        if (viewbindingt != null) {
            return viewbindingt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // software.amazon.app.platform.renderer.ViewRenderer
    public final View inflate(Activity activity, ViewGroup parent, LayoutInflater layoutInflater, ModelT initialModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(initialModel, "initialModel");
        this.binding = (ViewBindingT) inflateViewBinding(activity, parent, layoutInflater, initialModel);
        View root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public abstract ViewBindingT inflateViewBinding(Activity activity, ViewGroup parent, LayoutInflater layoutInflater, ModelT initialModel);
}
