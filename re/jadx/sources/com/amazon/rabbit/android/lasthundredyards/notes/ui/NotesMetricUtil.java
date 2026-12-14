package com.amazon.rabbit.android.lasthundredyards.notes.ui;

import androidx.work.impl.model.Preference$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.lasthundredyards.models.notes.NoteAccessInfo;
import com.amazon.rabbit.android.lasthundredyards.models.notes.NotesLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesMetricUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/notes/ui/NotesMetricUtil;", "", "<init>", "()V", "Companion", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotesMetricUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String SUBSTOP_KEY_NOT_AVAILABLE = "not_available";

    /* JADX INFO: compiled from: NotesMetricUtil.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/notes/ui/NotesMetricUtil$Companion;", "", "<init>", "()V", "SUBSTOP_KEY_NOT_AVAILABLE", "", "getSubstopKeyForMetrics", "hostScreenTag", "noteAccessInfo", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NoteAccessInfo;", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getSubstopKeyForMetrics(String hostScreenTag, NoteAccessInfo noteAccessInfo) {
            Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
            Intrinsics.checkNotNullParameter(noteAccessInfo, "noteAccessInfo");
            NotesLevel notesLevel = noteAccessInfo.getNotesLevel();
            if (!(notesLevel instanceof NotesLevel.Stop)) {
                if (notesLevel instanceof NotesLevel.Substop) {
                    return ((NotesLevel.Substop) notesLevel).getSubstopKey();
                }
                if (notesLevel instanceof NotesLevel.Other) {
                    return NotesMetricUtil.SUBSTOP_KEY_NOT_AVAILABLE;
                }
                throw new NoWhenBranchMatchedException();
            }
            NotesLevel.Stop stop = (NotesLevel.Stop) notesLevel;
            if (!stop.getSubstopKeys().isEmpty()) {
                return stop.getSubstopKeys().get(0);
            }
            if (noteAccessInfo.getLocationAccessInfo().isRemoteUnlockAvailable()) {
                Preference$$ExternalSyntheticOutline0.m("Found note with remote unlock but no substopKey for screen: ", hostScreenTag, Companion.class.getSimpleName(), null);
            }
            return NotesMetricUtil.SUBSTOP_KEY_NOT_AVAILABLE;
        }
    }
}
