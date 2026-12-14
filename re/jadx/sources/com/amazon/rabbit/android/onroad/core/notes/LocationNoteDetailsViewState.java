package com.amazon.rabbit.android.onroad.core.notes;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.android.lasthundredyards.models.notes.StructuredNote;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationNotesDetailsView.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "LocationNotesViewState", "Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState$LocationNotesViewState;", "Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState$None;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LocationNoteDetailsViewState {

    /* JADX INFO: compiled from: LocationNotesDetailsView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState$LocationNotesViewState;", "Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState;", "structuredNote", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;)V", "getStructuredNote", "()Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LocationNotesViewState extends LocationNoteDetailsViewState {
        private final StructuredNote structuredNote;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocationNotesViewState(StructuredNote structuredNote) {
            super(null);
            Intrinsics.checkNotNullParameter(structuredNote, "structuredNote");
            this.structuredNote = structuredNote;
        }

        public static /* synthetic */ LocationNotesViewState copy$default(LocationNotesViewState locationNotesViewState, StructuredNote structuredNote, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                structuredNote = locationNotesViewState.structuredNote;
            }
            return locationNotesViewState.copy(structuredNote);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StructuredNote getStructuredNote() {
            return this.structuredNote;
        }

        public final LocationNotesViewState copy(StructuredNote structuredNote) {
            Intrinsics.checkNotNullParameter(structuredNote, "structuredNote");
            return new LocationNotesViewState(structuredNote);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LocationNotesViewState) && Intrinsics.areEqual(this.structuredNote, ((LocationNotesViewState) other).structuredNote);
        }

        public final StructuredNote getStructuredNote() {
            return this.structuredNote;
        }

        public int hashCode() {
            return this.structuredNote.hashCode();
        }

        public String toString() {
            return "LocationNotesViewState(structuredNote=" + this.structuredNote + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LocationNotesDetailsView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState$None;", "Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState;", "<init>", "()V", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class None extends LocationNoteDetailsViewState {
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    private LocationNoteDetailsViewState() {
    }

    public /* synthetic */ LocationNoteDetailsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
