package com.amazon.rabbit.android.presentation.unabletodeliver;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UtdReturnsExternalActivityLauncher.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class UtdReturnsExternalActivityLauncher$pondLauncher$1 extends FunctionReferenceImpl implements Function2<Boolean, Intent, UtdReturnsExternalActivityResult.Pond> {
    public UtdReturnsExternalActivityLauncher$pondLauncher$1(Object obj) {
        super(2, obj, UtdReturnsExternalActivityResult.Companion.class, "pondFrom", "pondFrom(ZLandroid/content/Intent;)Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Pond;", 0);
    }

    public final UtdReturnsExternalActivityResult.Pond invoke(boolean z2, Intent intent) {
        return ((UtdReturnsExternalActivityResult.Companion) this.receiver).pondFrom(z2, intent);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ UtdReturnsExternalActivityResult.Pond invoke(Boolean bool, Intent intent) {
        return invoke(bool.booleanValue(), intent);
    }
}
