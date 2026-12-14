package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import com.amazon.rabbit.android.lasthundredyards.models.notes.NoteAccessInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: SafetyAlertNoteViewBase.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001JJ\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/SafetyAlertNoteViewActions;", "", "render", "", "safetyAlerts", "", "", "safetyAlertDisplay", "Lkotlin/Pair;", "noteAccessInfo", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NoteAccessInfo;", "hostScreenTag", "addressId", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafetyAlertNoteViewActions {
    void render(Map<String, String> safetyAlerts, Pair<String, String> safetyAlertDisplay, NoteAccessInfo noteAccessInfo, String hostScreenTag, String addressId);
}
