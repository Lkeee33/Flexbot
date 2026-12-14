package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import android.content.Context;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageNoteDetailsViewBase.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/PackageNoteDetailsViewBase;", "Landroid/widget/LinearLayout;", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/PackageNoteDetailsViewActions;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageNoteDetailsViewBase extends LinearLayout implements PackageNoteDetailsViewActions {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageNoteDetailsViewBase(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
