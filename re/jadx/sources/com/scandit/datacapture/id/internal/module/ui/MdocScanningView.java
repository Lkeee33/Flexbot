package com.scandit.datacapture.id.internal.module.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.scandit.datacapture.id.R$id;
import com.scandit.datacapture.id.R$layout;
import com.scandit.datacapture.id.R$string;
import com.scandit.datacapture.id.internal.module.BluetoothKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MdocScanningView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/ui/MdocScanningView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/scandit/datacapture/id/internal/module/ui/NativeMdocUiState;", "state", "", "setState", "(Lcom/scandit/datacapture/id/internal/module/ui/NativeMdocUiState;)V", "Lcom/scandit/datacapture/id/internal/module/ui/MdocScanningView$Listener;", "listener", "Lcom/scandit/datacapture/id/internal/module/ui/MdocScanningView$Listener;", "getListener", "()Lcom/scandit/datacapture/id/internal/module/ui/MdocScanningView$Listener;", "setListener", "(Lcom/scandit/datacapture/id/internal/module/ui/MdocScanningView$Listener;)V", "Listener", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MdocScanningView extends FrameLayout {
    public boolean arePermissionsGranted;
    public final LinearLayout container;
    public Listener listener;
    public NativeMdocUiState state;

    /* JADX INFO: compiled from: MdocScanningView.kt */
    public interface Listener {
        void onBluetoothEnabled();

        void onCancelClick();
    }

    /* JADX INFO: compiled from: MdocScanningView.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NativeMdocUiState.values().length];
            try {
                iArr[NativeMdocUiState.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeMdocUiState.REQUESTING_BLUETOOTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeMdocUiState.EXCHANGING_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MdocScanningView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MdocScanningView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MdocScanningView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.state = NativeMdocUiState.HIDDEN;
        LayoutInflater.from(context).inflate(R$layout.sc_id_mdoc_scanning_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.container = (LinearLayout) viewFindViewById;
        setBackgroundColor(-1);
    }

    public /* synthetic */ MdocScanningView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    public static void renderStateLayout$default(MdocScanningView mdocScanningView, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new Function1<View, Unit>() { // from class: com.scandit.datacapture.id.internal.module.ui.MdocScanningView$renderStateLayout$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(View view) {
                    Intrinsics.checkNotNullParameter(view, "$this$null");
                    return Unit.INSTANCE;
                }
            };
        }
        function1.invoke(LayoutInflater.from(mdocScanningView.getContext()).inflate(i2, (ViewGroup) mdocScanningView.container, true));
        mdocScanningView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpCancelListener$lambda$1(MdocScanningView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Listener listener = this$0.listener;
        if (listener != null) {
            listener.onCancelClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateRequestingBluetoothView$lambda$0(MdocScanningView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.arePermissionsGranted) {
            Context context = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BluetoothKt.openBluetoothSettings(context);
        } else {
            Context context2 = this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            BluetoothKt.openAppSettings(context2);
        }
    }

    public final void checkBluetoothAvailability() {
        Listener listener;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.arePermissionsGranted = BluetoothKt.areBluetoothPermissionsGranted(context);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        boolean zIsBluetoothEnabled = BluetoothKt.isBluetoothEnabled(context2);
        if (this.arePermissionsGranted && zIsBluetoothEnabled && (listener = this.listener) != null) {
            listener.onBluetoothEnabled();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (this.state == NativeMdocUiState.REQUESTING_BLUETOOTH) {
            checkBluetoothAvailability();
            updateRequestingBluetoothView();
        }
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final void setState(NativeMdocUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == this.state) {
            return;
        }
        this.state = state;
        LinearLayout linearLayout = this.container;
        linearLayout.removeAllViews();
        int i2 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i2 == 1) {
            setVisibility(8);
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return;
            }
            renderStateLayout$default(this, R$layout.sc_id_mdoc_scanning_loading_view, null, 2, null);
            ((Button) findViewById(R$id.cancel_button)).setOnClickListener(new MdocScanningView$$ExternalSyntheticLambda1(this, 0));
            return;
        }
        checkBluetoothAvailability();
        new Function1<View, Unit>() { // from class: com.scandit.datacapture.id.internal.module.ui.MdocScanningView$renderRequestingBluetoothState$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(View view) {
                View renderStateLayout = view;
                Intrinsics.checkNotNullParameter(renderStateLayout, "$this$renderStateLayout");
                this.this$0.updateRequestingBluetoothView();
                return Unit.INSTANCE;
            }
        }.invoke(LayoutInflater.from(getContext()).inflate(R$layout.sc_id_mdoc_scanning_bluetooth_view, (ViewGroup) linearLayout, true));
        setVisibility(0);
    }

    public final void updateRequestingBluetoothView() {
        if (this.state == NativeMdocUiState.REQUESTING_BLUETOOTH) {
            Button button = (Button) findViewById(R$id.primary_button);
            button.setText(this.arePermissionsGranted ? R$string.sc_enable_bluetooth_action : R$string.sc_grant_permissions_action);
            button.setOnClickListener(new MdocScanningView$$ExternalSyntheticLambda0(this, 0));
        }
        ((Button) findViewById(R$id.cancel_button)).setOnClickListener(new MdocScanningView$$ExternalSyntheticLambda1(this, 0));
    }
}
