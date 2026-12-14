package com.amazon.rabbit.android.shared.resources;

import androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode;
import com.withpersona.sdk2.inquiry.shared.databinding.Pi2UiImageViewBinding;
import com.withpersona.sdk2.inquiry.steps.ui.components.LocalImageComponentKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class StringsProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ StringsProvider$$ExternalSyntheticLambda0(Object obj, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = obj;
        this.f$1 = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return StringsProvider.getString$lambda$0((StringsProvider) this.f$0, this.f$1);
            case 1:
                return Boolean.valueOf(TextFieldDecoratorModifierNode.applySemantics$lambda$6((TextFieldDecoratorModifierNode) this.f$0, this.f$1));
            default:
                return LocalImageComponentKt.makeOptionView$lambda$79$lambda$78((Pi2UiImageViewBinding) this.f$0, this.f$1);
        }
    }
}
