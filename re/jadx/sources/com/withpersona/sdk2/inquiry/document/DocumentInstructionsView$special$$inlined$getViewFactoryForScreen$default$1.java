package com.withpersona.sdk2.inquiry.document;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.withpersona.sdk2.inquiry.shared.databinding.Pi2GenericUiStepScreenBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiStepUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class DocumentInstructionsView$special$$inlined$getViewFactoryForScreen$default$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, Pi2GenericUiStepScreenBinding> {
    public static final DocumentInstructionsView$special$$inlined$getViewFactoryForScreen$default$1 INSTANCE = new DocumentInstructionsView$special$$inlined$getViewFactoryForScreen$default$1();

    public DocumentInstructionsView$special$$inlined$getViewFactoryForScreen$default$1() {
        super(3, Pi2GenericUiStepScreenBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepScreenBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Pi2GenericUiStepScreenBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        LayoutInflater p0 = layoutInflater;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Pi2GenericUiStepScreenBinding.inflate(p0, viewGroup, zBooleanValue);
    }
}
