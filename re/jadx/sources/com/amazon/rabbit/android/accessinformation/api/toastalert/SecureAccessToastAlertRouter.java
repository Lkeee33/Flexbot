package com.amazon.rabbit.android.accessinformation.api.toastalert;

import android.view.View;
import com.amazon.rabbit.brics.Interactor;
import com.amazon.rabbit.brics.ViewRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessToastAlertRouter.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertRouter;", "I", "Lcom/amazon/rabbit/brics/Interactor;", "Lcom/amazon/rabbit/brics/ViewRouter;", "Landroid/view/View;", "builder", "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertBuilder;", "interactor", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertBuilder;Lcom/amazon/rabbit/brics/Interactor;)V", "onToastClosed", "", "onToastCtaClicked", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SecureAccessToastAlertRouter<I extends Interactor> extends ViewRouter<View, I> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureAccessToastAlertRouter(SecureAccessToastAlertBuilder builder, I interactor) {
        super(interactor, builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(interactor, "interactor");
    }

    public abstract void onToastClosed();

    public abstract void onToastCtaClicked();
}
