package com.withpersona.sdk2.inquiry.permissions;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.withpersona.sdk2.inquiry.permissions.databinding.Pi2RequestPermissionRationaleBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OldBottomSheetDialogView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class OldBottomSheetDialogView$viewFactory$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, Pi2RequestPermissionRationaleBinding> {
    public static final OldBottomSheetDialogView$viewFactory$1 INSTANCE = new OldBottomSheetDialogView$viewFactory$1();

    public OldBottomSheetDialogView$viewFactory$1() {
        super(3, Pi2RequestPermissionRationaleBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/permissions/databinding/Pi2RequestPermissionRationaleBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Pi2RequestPermissionRationaleBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        LayoutInflater p0 = layoutInflater;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Pi2RequestPermissionRationaleBinding.inflate(p0, viewGroup, zBooleanValue);
    }
}
