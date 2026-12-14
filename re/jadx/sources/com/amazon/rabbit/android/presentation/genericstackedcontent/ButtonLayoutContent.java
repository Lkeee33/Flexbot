package com.amazon.rabbit.android.presentation.genericstackedcontent;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ButtonLayoutContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/ButtonLayoutContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "primaryButtonString", "", "primaryCallback", "Landroid/view/View$OnClickListener;", "secondaryString", "secondaryCallback", "isPrimaryButtonSwipe", "", "isHorizontal", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;Ljava/lang/String;Landroid/view/View$OnClickListener;ZZ)V", "getView", "Landroid/view/View;", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ButtonLayoutContent implements GenericContent {
    public static final int $stable = 8;
    private final boolean isHorizontal;
    private final boolean isPrimaryButtonSwipe;
    private final String primaryButtonString;
    private final View.OnClickListener primaryCallback;
    private final View.OnClickListener secondaryCallback;
    private final String secondaryString;

    public ButtonLayoutContent(String primaryButtonString, View.OnClickListener primaryCallback, String str, View.OnClickListener onClickListener, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(primaryButtonString, "primaryButtonString");
        Intrinsics.checkNotNullParameter(primaryCallback, "primaryCallback");
        this.primaryButtonString = primaryButtonString;
        this.primaryCallback = primaryCallback;
        this.secondaryString = str;
        this.secondaryCallback = onClickListener;
        this.isPrimaryButtonSwipe = z2;
        this.isHorizontal = z3;
    }

    public /* synthetic */ ButtonLayoutContent(String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, onClickListener, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : onClickListener2, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3);
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RDSButtonLayout rDSButtonLayout = new RDSButtonLayout(context, null, 0, this.isHorizontal, this.isPrimaryButtonSwipe, null, null, false, null, 486, null);
        rDSButtonLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        rDSButtonLayout.setPrimaryButtonOnClickListener(this.primaryCallback);
        rDSButtonLayout.setPrimaryButtonText(this.primaryButtonString);
        String str = this.secondaryString;
        if (str != null) {
            rDSButtonLayout.showSecondaryButton(str);
            View.OnClickListener onClickListener = this.secondaryCallback;
            if (onClickListener != null) {
                rDSButtonLayout.setSecondaryButtonOnClickListener(onClickListener);
            }
        }
        return rDSButtonLayout;
    }
}
