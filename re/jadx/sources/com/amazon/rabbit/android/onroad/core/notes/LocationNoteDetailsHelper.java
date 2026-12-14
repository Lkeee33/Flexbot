package com.amazon.rabbit.android.onroad.core.notes;

import com.amazon.rabbit.android.lasthundredyards.models.notes.StructuredNote;
import com.amazon.rabbit.android.lasthundredyards.models.notes.UnstructuredNote;
import com.amazon.rabbit.android.lasthundredyards.models.notes.UnstructuredNoteType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: LocationNoteDetailsHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsHelper;", "", "<init>", "()V", "getViewState", "Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState;", "friendlyDirections", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LocationNoteDetailsHelper {
    @Inject
    public LocationNoteDetailsHelper() {
    }

    public LocationNoteDetailsViewState getViewState(String friendlyDirections) {
        if (friendlyDirections == null) {
            return LocationNoteDetailsViewState.None.INSTANCE;
        }
        return new LocationNoteDetailsViewState.LocationNotesViewState(new StructuredNote(null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf(new UnstructuredNote(UnstructuredNoteType.LOCATION_INFORMATION, friendlyDirections, null, 4, null)), false, false, 103, null));
    }
}
