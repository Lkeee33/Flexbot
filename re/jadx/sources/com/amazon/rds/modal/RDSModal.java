package com.amazon.rds.modal;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.amazon.meridian.modal.MeridianModal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSModal.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u001a\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u000e\u0010\u0010\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011J\r\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u001dJ\r\u0010\u001e\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001f\u001a\u00020\u0011J\r\u0010 \u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u001dJ\u0006\u0010!\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/amazon/rds/modal/RDSModal;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "type", "Lcom/amazon/rds/modal/RDSModal$Type;", "contentView", "Lcom/amazon/rds/modal/RDSModalContentView;", "footerView", "Lcom/amazon/rds/modal/RDSModalFooterView;", "meridianModal", "Lcom/amazon/meridian/modal/MeridianModal;", "showCloseButton", "", "showFooter", "onDismissDelegate", "Lkotlin/Function0;", "", "setType", "setContentView", "RDSModalContentView", "setFooterView", "setOnDismissDelegate", "delegate", "dismiss", "()Lkotlin/Unit;", "hide", "isShowing", "cancel", "show", "Type", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSModal {
    private RDSModalContentView contentView;
    private final Context context;
    private RDSModalFooterView footerView;
    private MeridianModal meridianModal;
    private Function0<Unit> onDismissDelegate;
    private boolean showCloseButton;
    private boolean showFooter;
    private Type type;

    /* JADX INFO: compiled from: RDSModal.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rds/modal/RDSModal$Type;", "", "<init>", "(Ljava/lang/String;I)V", "BASE", "FULL_SCREEN", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        BASE,
        FULL_SCREEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: RDSModal.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.FULL_SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RDSModal(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.type = Type.BASE;
        this.showFooter = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$2$0(RDSModal rDSModal, DialogInterface dialogInterface) {
        Function0<Unit> function0 = rDSModal.onDismissDelegate;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$3$0(RDSModal rDSModal, DialogInterface dialogInterface) {
        Function0<Unit> function0 = rDSModal.onDismissDelegate;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final Unit cancel() {
        MeridianModal meridianModal = this.meridianModal;
        if (meridianModal == null) {
            return null;
        }
        meridianModal.cancel();
        return Unit.INSTANCE;
    }

    public final Unit dismiss() {
        MeridianModal meridianModal = this.meridianModal;
        if (meridianModal == null) {
            return null;
        }
        meridianModal.dismiss();
        return Unit.INSTANCE;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Unit hide() {
        MeridianModal meridianModal = this.meridianModal;
        if (meridianModal == null) {
            return null;
        }
        meridianModal.hide();
        return Unit.INSTANCE;
    }

    public final boolean isShowing() {
        MeridianModal meridianModal = this.meridianModal;
        if (meridianModal != null) {
            return meridianModal.isShowing();
        }
        return false;
    }

    public final void setContentView(RDSModalContentView RDSModalContentView) {
        Intrinsics.checkNotNullParameter(RDSModalContentView, "RDSModalContentView");
        this.contentView = RDSModalContentView;
    }

    public final void setFooterView(RDSModalFooterView footerView) {
        Intrinsics.checkNotNullParameter(footerView, "footerView");
        this.footerView = footerView;
    }

    public final void setOnDismissDelegate(Function0<Unit> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.onDismissDelegate = delegate;
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public final void show() {
        ViewParent parent;
        ViewParent parent2;
        RDSModalContentView rDSModalContentView = this.contentView;
        View view$RDSCustomComponentsAndroid_release = null;
        View view$RDSCustomComponentsAndroid_release2 = rDSModalContentView != null ? rDSModalContentView.getView$RDSCustomComponentsAndroid_release() : null;
        RDSModalFooterView rDSModalFooterView = this.footerView;
        if (rDSModalFooterView != null && this.showFooter) {
            view$RDSCustomComponentsAndroid_release = rDSModalFooterView.getView$RDSCustomComponentsAndroid_release();
        }
        View view = view$RDSCustomComponentsAndroid_release;
        if (view$RDSCustomComponentsAndroid_release2 != null && (parent2 = view$RDSCustomComponentsAndroid_release2.getParent()) != null) {
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent2).removeAllViews();
        }
        if (view != null && (parent = view.getParent()) != null) {
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeAllViews();
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i2 == 1) {
            MeridianModal meridianModal = new MeridianModal(this.context, view$RDSCustomComponentsAndroid_release2, (Integer) null, view, (Integer) null, (String) null, this.showCloseButton, 0, 148, (DefaultConstructorMarker) null);
            meridianModal.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.amazon.rds.modal.RDSModal$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    RDSModal.show$lambda$2$0(this.f$0, dialogInterface);
                }
            });
            meridianModal.setCanceledOnTouchOutside(this.showCloseButton);
            meridianModal.setCancelable(this.showCloseButton);
            meridianModal.show();
            this.meridianModal = meridianModal;
            return;
        }
        if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        MeridianModal meridianModal2 = new MeridianModal(this.context, view$RDSCustomComponentsAndroid_release2, (Integer) null, view, (Integer) null, this.showCloseButton, 20, (DefaultConstructorMarker) null);
        meridianModal2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.amazon.rds.modal.RDSModal$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                RDSModal.show$lambda$3$0(this.f$0, dialogInterface);
            }
        });
        meridianModal2.setCancelable(false);
        meridianModal2.show();
        this.meridianModal = meridianModal2;
    }

    public final void showCloseButton(boolean showCloseButton) {
        this.showCloseButton = showCloseButton;
    }

    public final void showFooter(boolean showFooter) {
        this.showFooter = showFooter;
    }
}
