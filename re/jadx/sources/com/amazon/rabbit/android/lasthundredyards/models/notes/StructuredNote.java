package com.amazon.rabbit.android.lasthundredyards.models.notes;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.SubstopRequirement;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lasthundredyards.models.DeliveryPreference;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StructuredNote.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u000fHÆ\u0003J\t\u0010\"\u001a\u00020\u000fHÆ\u0003Jm\u0010#\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\u0014\u0010$\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001b¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "", "safetyAlerts", "", "", "requirements", "", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/SubstopRequirement;", "noteAccessInfo", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NoteAccessInfo;", "deliveryPreferences", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference;", "unstructuredNotes", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/UnstructuredNote;", "isDropPointNote", "", "isBuildingNote", "<init>", "(Ljava/util/Map;Ljava/util/List;Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NoteAccessInfo;Ljava/util/List;Ljava/util/List;ZZ)V", "getSafetyAlerts", "()Ljava/util/Map;", "getRequirements", "()Ljava/util/List;", "getNoteAccessInfo", "()Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NoteAccessInfo;", "getDeliveryPreferences", "getUnstructuredNotes", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StructuredNote {
    private final List<DeliveryPreference> deliveryPreferences;
    private final boolean isBuildingNote;
    private final boolean isDropPointNote;
    private final NoteAccessInfo noteAccessInfo;
    private final List<SubstopRequirement> requirements;
    private final Map<String, String> safetyAlerts;
    private final List<UnstructuredNote> unstructuredNotes;

    public StructuredNote() {
        this(null, null, null, null, null, false, false, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StructuredNote(Map<String, String> safetyAlerts, List<? extends SubstopRequirement> requirements, NoteAccessInfo noteAccessInfo, List<? extends DeliveryPreference> deliveryPreferences, List<UnstructuredNote> unstructuredNotes, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(safetyAlerts, "safetyAlerts");
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        Intrinsics.checkNotNullParameter(noteAccessInfo, "noteAccessInfo");
        Intrinsics.checkNotNullParameter(deliveryPreferences, "deliveryPreferences");
        Intrinsics.checkNotNullParameter(unstructuredNotes, "unstructuredNotes");
        this.safetyAlerts = safetyAlerts;
        this.requirements = requirements;
        this.noteAccessInfo = noteAccessInfo;
        this.deliveryPreferences = deliveryPreferences;
        this.unstructuredNotes = unstructuredNotes;
        this.isDropPointNote = z2;
        this.isBuildingNote = z3;
    }

    public /* synthetic */ StructuredNote(Map map, List list, NoteAccessInfo noteAccessInfo, List list2, List list3, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? new NoteAccessInfo(null, null, 3, null) : noteAccessInfo, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i2 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list3, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StructuredNote copy$default(StructuredNote structuredNote, Map map, List list, NoteAccessInfo noteAccessInfo, List list2, List list3, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = structuredNote.safetyAlerts;
        }
        if ((i2 & 2) != 0) {
            list = structuredNote.requirements;
        }
        if ((i2 & 4) != 0) {
            noteAccessInfo = structuredNote.noteAccessInfo;
        }
        if ((i2 & 8) != 0) {
            list2 = structuredNote.deliveryPreferences;
        }
        if ((i2 & 16) != 0) {
            list3 = structuredNote.unstructuredNotes;
        }
        if ((i2 & 32) != 0) {
            z2 = structuredNote.isDropPointNote;
        }
        if ((i2 & 64) != 0) {
            z3 = structuredNote.isBuildingNote;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        List list4 = list3;
        NoteAccessInfo noteAccessInfo2 = noteAccessInfo;
        return structuredNote.copy(map, list, noteAccessInfo2, list2, list4, z4, z5);
    }

    public final Map<String, String> component1() {
        return this.safetyAlerts;
    }

    public final List<SubstopRequirement> component2() {
        return this.requirements;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NoteAccessInfo getNoteAccessInfo() {
        return this.noteAccessInfo;
    }

    public final List<DeliveryPreference> component4() {
        return this.deliveryPreferences;
    }

    public final List<UnstructuredNote> component5() {
        return this.unstructuredNotes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDropPointNote() {
        return this.isDropPointNote;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsBuildingNote() {
        return this.isBuildingNote;
    }

    public final StructuredNote copy(Map<String, String> safetyAlerts, List<? extends SubstopRequirement> requirements, NoteAccessInfo noteAccessInfo, List<? extends DeliveryPreference> deliveryPreferences, List<UnstructuredNote> unstructuredNotes, boolean isDropPointNote, boolean isBuildingNote) {
        Intrinsics.checkNotNullParameter(safetyAlerts, "safetyAlerts");
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        Intrinsics.checkNotNullParameter(noteAccessInfo, "noteAccessInfo");
        Intrinsics.checkNotNullParameter(deliveryPreferences, "deliveryPreferences");
        Intrinsics.checkNotNullParameter(unstructuredNotes, "unstructuredNotes");
        return new StructuredNote(safetyAlerts, requirements, noteAccessInfo, deliveryPreferences, unstructuredNotes, isDropPointNote, isBuildingNote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StructuredNote)) {
            return false;
        }
        StructuredNote structuredNote = (StructuredNote) other;
        return Intrinsics.areEqual(this.safetyAlerts, structuredNote.safetyAlerts) && Intrinsics.areEqual(this.requirements, structuredNote.requirements) && Intrinsics.areEqual(this.noteAccessInfo, structuredNote.noteAccessInfo) && Intrinsics.areEqual(this.deliveryPreferences, structuredNote.deliveryPreferences) && Intrinsics.areEqual(this.unstructuredNotes, structuredNote.unstructuredNotes) && this.isDropPointNote == structuredNote.isDropPointNote && this.isBuildingNote == structuredNote.isBuildingNote;
    }

    public final List<DeliveryPreference> getDeliveryPreferences() {
        return this.deliveryPreferences;
    }

    public final NoteAccessInfo getNoteAccessInfo() {
        return this.noteAccessInfo;
    }

    public final List<SubstopRequirement> getRequirements() {
        return this.requirements;
    }

    public final Map<String, String> getSafetyAlerts() {
        return this.safetyAlerts;
    }

    public final List<UnstructuredNote> getUnstructuredNotes() {
        return this.unstructuredNotes;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isBuildingNote) + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.noteAccessInfo.hashCode() + B$$ExternalSyntheticOutline0.m(this.safetyAlerts.hashCode() * 31, 31, this.requirements)) * 31, 31, this.deliveryPreferences), 31, this.unstructuredNotes), 31, this.isDropPointNote);
    }

    public final boolean isBuildingNote() {
        return this.isBuildingNote;
    }

    public final boolean isDropPointNote() {
        return this.isDropPointNote;
    }

    public String toString() {
        Map<String, String> map = this.safetyAlerts;
        List<SubstopRequirement> list = this.requirements;
        NoteAccessInfo noteAccessInfo = this.noteAccessInfo;
        List<DeliveryPreference> list2 = this.deliveryPreferences;
        List<UnstructuredNote> list3 = this.unstructuredNotes;
        boolean z2 = this.isDropPointNote;
        boolean z3 = this.isBuildingNote;
        StringBuilder sb = new StringBuilder("StructuredNote(safetyAlerts=");
        sb.append(map);
        sb.append(", requirements=");
        sb.append(list);
        sb.append(", noteAccessInfo=");
        sb.append(noteAccessInfo);
        sb.append(", deliveryPreferences=");
        sb.append(list2);
        sb.append(", unstructuredNotes=");
        F$$ExternalSyntheticOutline3.m(sb, list3, ", isDropPointNote=", z2, ", isBuildingNote=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
