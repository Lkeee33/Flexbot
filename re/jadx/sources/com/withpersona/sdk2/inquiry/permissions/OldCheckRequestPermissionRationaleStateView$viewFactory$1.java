package com.withpersona.sdk2.inquiry.permissions;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.withpersona.sdk2.inquiry.permissions.databinding.Pi2CheckRequestPermissionRationaleStateBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OldCheckRequestPermissionRationaleStateView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class OldCheckRequestPermissionRationaleStateView$viewFactory$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, Pi2CheckRequestPermissionRationaleStateBinding> {
    public static final OldCheckRequestPermissionRationaleStateView$viewFactory$1 INSTANCE = new OldCheckRequestPermissionRationaleStateView$viewFactory$1();

    public OldCheckRequestPermissionRationaleStateView$viewFactory$1() {
        super(3, Pi2CheckRequestPermissionRationaleStateBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/permissions/databinding/Pi2CheckRequestPermissionRationaleStateBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Pi2CheckRequestPermissionRationaleStateBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        LayoutInflater p0 = layoutInflater;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Pi2CheckRequestPermissionRationaleStateBinding.inflate(p0, viewGroup, zBooleanValue);
    }
}
