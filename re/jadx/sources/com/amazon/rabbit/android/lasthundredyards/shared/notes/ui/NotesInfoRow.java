package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.SubstopRequirement;
import com.amazon.rabbit.android.lasthundredyards.models.notes.StructuredNote;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.texttranslation.business.TranslationButtonHelper;
import com.amazon.rabbit.lasthundredyards.models.PlaceSubType;
import com.eze.api.EzeAPIConstants;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesInfoRow.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\u008b\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\fHÆ\u0001J\u0014\u00106\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010 R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0015\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 ¨\u0006:"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/NotesInfoRow;", "", "index", "", "substopId", "", "formattedAddress", "deliveryRequirements", "", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/SubstopRequirement;", EzeAPIConstants.KEY_CUSTOMER_NAME, "isDropPointSubstop", "", "dropPointTitle", "structuredNote", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "isStandardDelivery", PlaceEnrichmentDaoImpl.COL_PLACE_SUB_TYPE, "Lcom/amazon/rabbit/lasthundredyards/models/PlaceSubType;", "translationButtonHelper", "Lcom/amazon/rabbit/android/texttranslation/business/TranslationButtonHelper;", "shouldShowTranslations", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;ZLcom/amazon/rabbit/lasthundredyards/models/PlaceSubType;Lcom/amazon/rabbit/android/texttranslation/business/TranslationButtonHelper;Z)V", "getIndex", "()I", "getSubstopId", "()Ljava/lang/String;", "getFormattedAddress", "getDeliveryRequirements", "()Ljava/util/List;", "getCustomerName", "()Z", "getDropPointTitle", "getStructuredNote", "()Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "getPlaceSubType", "()Lcom/amazon/rabbit/lasthundredyards/models/PlaceSubType;", "getTranslationButtonHelper", "()Lcom/amazon/rabbit/android/texttranslation/business/TranslationButtonHelper;", "getShouldShowTranslations", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NotesInfoRow {
    private final String customerName;
    private final List<SubstopRequirement> deliveryRequirements;
    private final String dropPointTitle;
    private final String formattedAddress;
    private final int index;
    private final boolean isDropPointSubstop;
    private final boolean isStandardDelivery;
    private final PlaceSubType placeSubType;
    private final boolean shouldShowTranslations;
    private final StructuredNote structuredNote;
    private final String substopId;
    private final TranslationButtonHelper translationButtonHelper;

    /* JADX WARN: Multi-variable type inference failed */
    public NotesInfoRow(int i2, String substopId, String formattedAddress, List<? extends SubstopRequirement> deliveryRequirements, String customerName, boolean z2, String str, StructuredNote structuredNote, boolean z3, PlaceSubType placeSubType, TranslationButtonHelper translationButtonHelper, boolean z4) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(formattedAddress, "formattedAddress");
        Intrinsics.checkNotNullParameter(deliveryRequirements, "deliveryRequirements");
        Intrinsics.checkNotNullParameter(customerName, "customerName");
        Intrinsics.checkNotNullParameter(structuredNote, "structuredNote");
        Intrinsics.checkNotNullParameter(placeSubType, "placeSubType");
        this.index = i2;
        this.substopId = substopId;
        this.formattedAddress = formattedAddress;
        this.deliveryRequirements = deliveryRequirements;
        this.customerName = customerName;
        this.isDropPointSubstop = z2;
        this.dropPointTitle = str;
        this.structuredNote = structuredNote;
        this.isStandardDelivery = z3;
        this.placeSubType = placeSubType;
        this.translationButtonHelper = translationButtonHelper;
        this.shouldShowTranslations = z4;
    }

    public /* synthetic */ NotesInfoRow(int i2, String str, String str2, List list, String str3, boolean z2, String str4, StructuredNote structuredNote, boolean z3, PlaceSubType placeSubType, TranslationButtonHelper translationButtonHelper, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, str2, list, str3, z2, (i3 & 64) != 0 ? null : str4, structuredNote, (i3 & 256) != 0 ? false : z3, (i3 & 512) != 0 ? PlaceSubType.UNKNOWN : placeSubType, (i3 & 1024) != 0 ? null : translationButtonHelper, (i3 & 2048) != 0 ? false : z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotesInfoRow copy$default(NotesInfoRow notesInfoRow, int i2, String str, String str2, List list, String str3, boolean z2, String str4, StructuredNote structuredNote, boolean z3, PlaceSubType placeSubType, TranslationButtonHelper translationButtonHelper, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = notesInfoRow.index;
        }
        if ((i3 & 2) != 0) {
            str = notesInfoRow.substopId;
        }
        if ((i3 & 4) != 0) {
            str2 = notesInfoRow.formattedAddress;
        }
        if ((i3 & 8) != 0) {
            list = notesInfoRow.deliveryRequirements;
        }
        if ((i3 & 16) != 0) {
            str3 = notesInfoRow.customerName;
        }
        if ((i3 & 32) != 0) {
            z2 = notesInfoRow.isDropPointSubstop;
        }
        if ((i3 & 64) != 0) {
            str4 = notesInfoRow.dropPointTitle;
        }
        if ((i3 & 128) != 0) {
            structuredNote = notesInfoRow.structuredNote;
        }
        if ((i3 & 256) != 0) {
            z3 = notesInfoRow.isStandardDelivery;
        }
        if ((i3 & 512) != 0) {
            placeSubType = notesInfoRow.placeSubType;
        }
        if ((i3 & 1024) != 0) {
            translationButtonHelper = notesInfoRow.translationButtonHelper;
        }
        if ((i3 & 2048) != 0) {
            z4 = notesInfoRow.shouldShowTranslations;
        }
        TranslationButtonHelper translationButtonHelper2 = translationButtonHelper;
        boolean z5 = z4;
        boolean z6 = z3;
        PlaceSubType placeSubType2 = placeSubType;
        String str5 = str4;
        StructuredNote structuredNote2 = structuredNote;
        String str6 = str3;
        boolean z7 = z2;
        return notesInfoRow.copy(i2, str, str2, list, str6, z7, str5, structuredNote2, z6, placeSubType2, translationButtonHelper2, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PlaceSubType getPlaceSubType() {
        return this.placeSubType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TranslationButtonHelper getTranslationButtonHelper() {
        return this.translationButtonHelper;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getShouldShowTranslations() {
        return this.shouldShowTranslations;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    public final List<SubstopRequirement> component4() {
        return this.deliveryRequirements;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustomerName() {
        return this.customerName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDropPointSubstop() {
        return this.isDropPointSubstop;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDropPointTitle() {
        return this.dropPointTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final StructuredNote getStructuredNote() {
        return this.structuredNote;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsStandardDelivery() {
        return this.isStandardDelivery;
    }

    public final NotesInfoRow copy(int index, String substopId, String formattedAddress, List<? extends SubstopRequirement> deliveryRequirements, String customerName, boolean isDropPointSubstop, String dropPointTitle, StructuredNote structuredNote, boolean isStandardDelivery, PlaceSubType placeSubType, TranslationButtonHelper translationButtonHelper, boolean shouldShowTranslations) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(formattedAddress, "formattedAddress");
        Intrinsics.checkNotNullParameter(deliveryRequirements, "deliveryRequirements");
        Intrinsics.checkNotNullParameter(customerName, "customerName");
        Intrinsics.checkNotNullParameter(structuredNote, "structuredNote");
        Intrinsics.checkNotNullParameter(placeSubType, "placeSubType");
        return new NotesInfoRow(index, substopId, formattedAddress, deliveryRequirements, customerName, isDropPointSubstop, dropPointTitle, structuredNote, isStandardDelivery, placeSubType, translationButtonHelper, shouldShowTranslations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotesInfoRow)) {
            return false;
        }
        NotesInfoRow notesInfoRow = (NotesInfoRow) other;
        return this.index == notesInfoRow.index && Intrinsics.areEqual(this.substopId, notesInfoRow.substopId) && Intrinsics.areEqual(this.formattedAddress, notesInfoRow.formattedAddress) && Intrinsics.areEqual(this.deliveryRequirements, notesInfoRow.deliveryRequirements) && Intrinsics.areEqual(this.customerName, notesInfoRow.customerName) && this.isDropPointSubstop == notesInfoRow.isDropPointSubstop && Intrinsics.areEqual(this.dropPointTitle, notesInfoRow.dropPointTitle) && Intrinsics.areEqual(this.structuredNote, notesInfoRow.structuredNote) && this.isStandardDelivery == notesInfoRow.isStandardDelivery && this.placeSubType == notesInfoRow.placeSubType && Intrinsics.areEqual(this.translationButtonHelper, notesInfoRow.translationButtonHelper) && this.shouldShowTranslations == notesInfoRow.shouldShowTranslations;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final List<SubstopRequirement> getDeliveryRequirements() {
        return this.deliveryRequirements;
    }

    public final String getDropPointTitle() {
        return this.dropPointTitle;
    }

    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    public final int getIndex() {
        return this.index;
    }

    public final PlaceSubType getPlaceSubType() {
        return this.placeSubType;
    }

    public final boolean getShouldShowTranslations() {
        return this.shouldShowTranslations;
    }

    public final StructuredNote getStructuredNote() {
        return this.structuredNote;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public final TranslationButtonHelper getTranslationButtonHelper() {
        return this.translationButtonHelper;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.index) * 31, 31, this.substopId), 31, this.formattedAddress), 31, this.deliveryRequirements), 31, this.customerName), 31, this.isDropPointSubstop);
        String str = this.dropPointTitle;
        int iHashCode = (this.placeSubType.hashCode() + J$$ExternalSyntheticOutline0.m((this.structuredNote.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.isStandardDelivery)) * 31;
        TranslationButtonHelper translationButtonHelper = this.translationButtonHelper;
        return Boolean.hashCode(this.shouldShowTranslations) + ((iHashCode + (translationButtonHelper != null ? translationButtonHelper.hashCode() : 0)) * 31);
    }

    public final boolean isDropPointSubstop() {
        return this.isDropPointSubstop;
    }

    public final boolean isStandardDelivery() {
        return this.isStandardDelivery;
    }

    public String toString() {
        int i2 = this.index;
        String str = this.substopId;
        String str2 = this.formattedAddress;
        List<SubstopRequirement> list = this.deliveryRequirements;
        String str3 = this.customerName;
        boolean z2 = this.isDropPointSubstop;
        String str4 = this.dropPointTitle;
        StructuredNote structuredNote = this.structuredNote;
        boolean z3 = this.isStandardDelivery;
        PlaceSubType placeSubType = this.placeSubType;
        TranslationButtonHelper translationButtonHelper = this.translationButtonHelper;
        boolean z4 = this.shouldShowTranslations;
        StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(i2, "NotesInfoRow(index=", ", substopId=", str, ", formattedAddress=");
        D$$ExternalSyntheticOutline1.m(str2, ", deliveryRequirements=", ", customerName=", sbM, list);
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str3, ", isDropPointSubstop=", ", dropPointTitle=", sbM, z2);
        sbM.append(str4);
        sbM.append(", structuredNote=");
        sbM.append(structuredNote);
        sbM.append(", isStandardDelivery=");
        sbM.append(z3);
        sbM.append(", placeSubType=");
        sbM.append(placeSubType);
        sbM.append(", translationButtonHelper=");
        sbM.append(translationButtonHelper);
        sbM.append(", shouldShowTranslations=");
        sbM.append(z4);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
