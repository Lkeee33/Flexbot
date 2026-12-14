package com.withpersona.sdk2.inquiry.selfie;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.withpersona.sdk2.inquiry.selfie.databinding.Pi2SelfieReviewItemBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfieReviewCapturesRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class SelfieReviewCapturesRunner$SelfieImageAdapter$adapterHelper$2$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, Pi2SelfieReviewItemBinding> {
    public static final SelfieReviewCapturesRunner$SelfieImageAdapter$adapterHelper$2$1 INSTANCE = new SelfieReviewCapturesRunner$SelfieImageAdapter$adapterHelper$2$1();

    public SelfieReviewCapturesRunner$SelfieImageAdapter$adapterHelper$2$1() {
        super(3, Pi2SelfieReviewItemBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/selfie/databinding/Pi2SelfieReviewItemBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Pi2SelfieReviewItemBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        LayoutInflater p0 = layoutInflater;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Pi2SelfieReviewItemBinding.inflate(p0, viewGroup, zBooleanValue);
    }
}
