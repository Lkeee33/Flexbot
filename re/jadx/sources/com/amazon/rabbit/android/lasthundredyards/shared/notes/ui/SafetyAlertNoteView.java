package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.lasthundredyards.models.notes.NoteAccessInfo;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyAlertNoteView.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJJ\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019H\u0016R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/SafetyAlertNoteView;", "Landroid/widget/FrameLayout;", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/SafetyAlertNoteViewActions;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewFactory", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/SafetyAlertNoteViewFactory;", "getViewFactory", "()Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/SafetyAlertNoteViewFactory;", "setViewFactory", "(Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/SafetyAlertNoteViewFactory;)V", "content", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/SafetyAlertNoteViewBase;", "render", "", "safetyAlerts", "", "", "safetyAlertDisplay", "Lkotlin/Pair;", "noteAccessInfo", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NoteAccessInfo;", "hostScreenTag", "addressId", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafetyAlertNoteView extends FrameLayout implements SafetyAlertNoteViewActions {
    private final SafetyAlertNoteViewBase content;

    @Inject
    public SafetyAlertNoteViewFactory viewFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafetyAlertNoteView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        DaggerAndroid.inject(this);
        SafetyAlertNoteViewFactory viewFactory = getViewFactory();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SafetyAlertNoteViewBase safetyAlertNoteViewBaseCreate = viewFactory.create(context2);
        this.content = safetyAlertNoteViewBaseCreate;
        addView(safetyAlertNoteViewBaseCreate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafetyAlertNoteView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        DaggerAndroid.inject(this);
        SafetyAlertNoteViewFactory viewFactory = getViewFactory();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SafetyAlertNoteViewBase safetyAlertNoteViewBaseCreate = viewFactory.create(context2);
        this.content = safetyAlertNoteViewBaseCreate;
        addView(safetyAlertNoteViewBaseCreate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafetyAlertNoteView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        DaggerAndroid.inject(this);
        SafetyAlertNoteViewFactory viewFactory = getViewFactory();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SafetyAlertNoteViewBase safetyAlertNoteViewBaseCreate = viewFactory.create(context2);
        this.content = safetyAlertNoteViewBaseCreate;
        addView(safetyAlertNoteViewBaseCreate);
    }

    public final SafetyAlertNoteViewFactory getViewFactory() {
        SafetyAlertNoteViewFactory safetyAlertNoteViewFactory = this.viewFactory;
        if (safetyAlertNoteViewFactory != null) {
            return safetyAlertNoteViewFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewFactory");
        return null;
    }

    @Override // com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.SafetyAlertNoteViewActions
    public void render(Map<String, String> safetyAlerts, Pair<String, String> safetyAlertDisplay, NoteAccessInfo noteAccessInfo, String hostScreenTag, String addressId) {
        Intrinsics.checkNotNullParameter(safetyAlerts, "safetyAlerts");
        Intrinsics.checkNotNullParameter(safetyAlertDisplay, "safetyAlertDisplay");
        Intrinsics.checkNotNullParameter(noteAccessInfo, "noteAccessInfo");
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        this.content.render(safetyAlerts, safetyAlertDisplay, noteAccessInfo, hostScreenTag, addressId);
    }

    public final void setViewFactory(SafetyAlertNoteViewFactory safetyAlertNoteViewFactory) {
        Intrinsics.checkNotNullParameter(safetyAlertNoteViewFactory, "<set-?>");
        this.viewFactory = safetyAlertNoteViewFactory;
    }
}
