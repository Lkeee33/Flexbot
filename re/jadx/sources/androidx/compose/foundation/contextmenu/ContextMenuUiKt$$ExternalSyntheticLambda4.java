package androidx.compose.foundation.contextmenu;

import androidx.compose.material.ExposedDropdownMenu_androidKt;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContextMenuUiKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ContextMenuUiKt$$ExternalSyntheticLambda4(int i2, boolean z2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = z2;
        this.f$1 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ContextMenuUiKt.ContextMenuItem$lambda$0$0(this.f$0, (Function0) this.f$1);
            default:
                return ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$13$0(this.f$0, (FocusRequester) this.f$1);
        }
    }
}
