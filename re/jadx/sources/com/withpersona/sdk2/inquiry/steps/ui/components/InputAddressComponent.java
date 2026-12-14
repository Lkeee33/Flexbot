package com.withpersona.sdk2.inquiry.steps.ui.components;

import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.workflow1.ui.TextController;
import com.squareup.workflow1.ui.TextControllerKt;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.AddressAutocompleteMethod;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.TwoStateViewController;
import com.withpersona.sdk2.inquiry.steps.ui.network.Suggestion;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: InputAddressComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 ,2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001,R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR(\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0013\u0010\f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0015\u001a\u00020\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u001b\u0010\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u00020\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u0016\u0012\u0004\b\u001f\u0010\f\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR(\u0010 \u001a\u00020\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b \u0010\u0016\u0012\u0004\b#\u0010\f\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR(\u0010$\u001a\u00020\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b$\u0010\u0016\u0012\u0004\b'\u0010\f\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR(\u0010(\u001a\u00020\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b(\u0010\u0016\u0012\u0004\b+\u0010\f\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001a¨\u0006-"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/AddressValueComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/DisableableComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/HideableComponent;", "", "Lcom/withpersona/sdk2/inquiry/steps/ui/view/AssociatedHideableView;", "associatedViews", "Ljava/util/List;", "getAssociatedViews", "()Ljava/util/List;", "getAssociatedViews$annotations", "()V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;", "isAddressFieldCollapsed", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;", "()Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;", "setAddressFieldCollapsed", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;)V", "isAddressFieldCollapsed$annotations", "Lcom/squareup/workflow1/ui/TextController;", "textControllerForAddressStreet1", "Lcom/squareup/workflow1/ui/TextController;", "getTextControllerForAddressStreet1", "()Lcom/squareup/workflow1/ui/TextController;", "setTextControllerForAddressStreet1", "(Lcom/squareup/workflow1/ui/TextController;)V", "getTextControllerForAddressStreet1$annotations", "textControllerForAddressStreet2", "getTextControllerForAddressStreet2", "setTextControllerForAddressStreet2", "getTextControllerForAddressStreet2$annotations", "textControllerForAddressCity", "getTextControllerForAddressCity", "setTextControllerForAddressCity", "getTextControllerForAddressCity$annotations", "textControllerForAddressSubdivision", "getTextControllerForAddressSubdivision", "setTextControllerForAddressSubdivision", "getTextControllerForAddressSubdivision$annotations", "textControllerForAddressPostalCode", "getTextControllerForAddressPostalCode", "setTextControllerForAddressPostalCode", "getTextControllerForAddressPostalCode$annotations", "Companion", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InputAddressComponent implements UiComponent, AddressValueComponent, DisableableComponent, HideableComponent {
    public final ArrayList associatedViews;
    public final AddressAutocompleteMethod autocompleteMethod;
    public final String city;
    public final JsonLogicBoolean disabled;
    public final JsonLogicBoolean hidden;
    public final Boolean isAddressAutocompleteLoading;
    public Boolean isAddressComponentsCollapsed;
    public TwoStateViewController isAddressFieldCollapsed;
    public final long lastValueUpdateTs;
    public final String name;
    public final String postalCode;
    public final String searchQuery;
    public final List<Suggestion> searchResults;
    public final String selectedSearchResultId;
    public final String street1;
    public final String street2;
    public final String subdivision;
    public TextController textControllerForAddressCity;
    public TextController textControllerForAddressPostalCode;
    public TextController textControllerForAddressStreet1;
    public TextController textControllerForAddressStreet2;
    public TextController textControllerForAddressSubdivision;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final Parcelable.Creator<InputAddressComponent> CREATOR = new Creator();

    /* JADX INFO: compiled from: InputAddressComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent$Companion;", "", "<init>", "()V", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: InputAddressComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InputAddressComponent> {
        @Override // android.os.Parcelable.Creator
        public final InputAddressComponent createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            JsonLogicBoolean jsonLogicBoolean = (JsonLogicBoolean) parcel.readParcelable(InputAddressComponent.class.getClassLoader());
            JsonLogicBoolean jsonLogicBoolean2 = (JsonLogicBoolean) parcel.readParcelable(InputAddressComponent.class.getClassLoader());
            AddressAutocompleteMethod addressAutocompleteMethodValueOf = AddressAutocompleteMethod.valueOf(parcel.readString());
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iM = 0;
                while (iM != i2) {
                    iM = EesSyncManager$$ExternalSyntheticLambda0.m(Suggestion.CREATOR, parcel, arrayList2, iM, 1);
                }
                arrayList = arrayList2;
            }
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new InputAddressComponent(string, string2, string3, string4, string5, string6, jsonLogicBoolean, jsonLogicBoolean2, addressAutocompleteMethodValueOf, string7, arrayList, string8, boolValueOf, boolValueOf2, parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final InputAddressComponent[] newArray(int i2) {
            return new InputAddressComponent[i2];
        }
    }

    public InputAddressComponent(String name, String street1, String street2, String city, String subdivision, String postalCode, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, AddressAutocompleteMethod autocompleteMethod, String str, List<Suggestion> list, String str2, Boolean bool, Boolean bool2, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(street1, "street1");
        Intrinsics.checkNotNullParameter(street2, "street2");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(subdivision, "subdivision");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        Intrinsics.checkNotNullParameter(autocompleteMethod, "autocompleteMethod");
        this.name = name;
        this.street1 = street1;
        this.street2 = street2;
        this.city = city;
        this.subdivision = subdivision;
        this.postalCode = postalCode;
        this.hidden = jsonLogicBoolean;
        this.disabled = jsonLogicBoolean2;
        this.autocompleteMethod = autocompleteMethod;
        this.searchQuery = str;
        this.searchResults = list;
        this.selectedSearchResultId = str2;
        this.isAddressAutocompleteLoading = bool;
        this.isAddressComponentsCollapsed = bool2;
        this.lastValueUpdateTs = j2;
        this.associatedViews = new ArrayList();
        Boolean bool3 = this.isAddressComponentsCollapsed;
        this.isAddressFieldCollapsed = new TwoStateViewController(bool3 != null ? bool3.booleanValue() : true);
        this.textControllerForAddressStreet1 = TextControllerKt.TextController(street1);
        this.textControllerForAddressStreet2 = TextControllerKt.TextController(street2);
        this.textControllerForAddressCity = TextControllerKt.TextController(city);
        this.textControllerForAddressSubdivision = TextControllerKt.TextController(subdivision);
        this.textControllerForAddressPostalCode = TextControllerKt.TextController(postalCode);
    }

    public static InputAddressComponent copy$default(InputAddressComponent inputAddressComponent, String str, String str2, String str3, String str4, String str5, String str6, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, AddressAutocompleteMethod addressAutocompleteMethod, String str7, List list, String str8, Boolean bool, Boolean bool2, long j2, int i2, Object obj) {
        String name = (i2 & 1) != 0 ? inputAddressComponent.name : str;
        String street1 = (i2 & 2) != 0 ? inputAddressComponent.street1 : str2;
        String street2 = (i2 & 4) != 0 ? inputAddressComponent.street2 : str3;
        String city = (i2 & 8) != 0 ? inputAddressComponent.city : str4;
        String subdivision = (i2 & 16) != 0 ? inputAddressComponent.subdivision : str5;
        String postalCode = (i2 & 32) != 0 ? inputAddressComponent.postalCode : str6;
        JsonLogicBoolean jsonLogicBoolean3 = (i2 & 64) != 0 ? inputAddressComponent.hidden : jsonLogicBoolean;
        JsonLogicBoolean jsonLogicBoolean4 = (i2 & 128) != 0 ? inputAddressComponent.disabled : jsonLogicBoolean2;
        AddressAutocompleteMethod autocompleteMethod = (i2 & 256) != 0 ? inputAddressComponent.autocompleteMethod : addressAutocompleteMethod;
        String str9 = (i2 & 512) != 0 ? inputAddressComponent.searchQuery : str7;
        List list2 = (i2 & 1024) != 0 ? inputAddressComponent.searchResults : list;
        String str10 = (i2 & 2048) != 0 ? inputAddressComponent.selectedSearchResultId : str8;
        Boolean bool3 = (i2 & 4096) != 0 ? inputAddressComponent.isAddressAutocompleteLoading : bool;
        Boolean bool4 = (i2 & 8192) != 0 ? inputAddressComponent.isAddressComponentsCollapsed : bool2;
        JsonLogicBoolean jsonLogicBoolean5 = jsonLogicBoolean3;
        JsonLogicBoolean jsonLogicBoolean6 = jsonLogicBoolean4;
        long j3 = (i2 & 16384) != 0 ? inputAddressComponent.lastValueUpdateTs : j2;
        inputAddressComponent.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(street1, "street1");
        Intrinsics.checkNotNullParameter(street2, "street2");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(subdivision, "subdivision");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        Intrinsics.checkNotNullParameter(autocompleteMethod, "autocompleteMethod");
        return new InputAddressComponent(name, street1, street2, city, subdivision, postalCode, jsonLogicBoolean5, jsonLogicBoolean6, autocompleteMethod, str9, list2, str10, bool3, bool4, j3);
    }

    public static /* synthetic */ void getAssociatedViews$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getTextControllerForAddressCity$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getTextControllerForAddressPostalCode$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getTextControllerForAddressStreet1$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getTextControllerForAddressStreet2$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getTextControllerForAddressSubdivision$annotations() {
    }

    public static /* synthetic */ void isAddressFieldCollapsed$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputAddressComponent)) {
            return false;
        }
        InputAddressComponent inputAddressComponent = (InputAddressComponent) obj;
        return Intrinsics.areEqual(this.name, inputAddressComponent.name) && Intrinsics.areEqual(this.street1, inputAddressComponent.street1) && Intrinsics.areEqual(this.street2, inputAddressComponent.street2) && Intrinsics.areEqual(this.city, inputAddressComponent.city) && Intrinsics.areEqual(this.subdivision, inputAddressComponent.subdivision) && Intrinsics.areEqual(this.postalCode, inputAddressComponent.postalCode) && Intrinsics.areEqual(this.hidden, inputAddressComponent.hidden) && Intrinsics.areEqual(this.disabled, inputAddressComponent.disabled) && this.autocompleteMethod == inputAddressComponent.autocompleteMethod && Intrinsics.areEqual(this.searchQuery, inputAddressComponent.searchQuery) && Intrinsics.areEqual(this.searchResults, inputAddressComponent.searchResults) && Intrinsics.areEqual(this.selectedSearchResultId, inputAddressComponent.selectedSearchResultId) && Intrinsics.areEqual(this.isAddressAutocompleteLoading, inputAddressComponent.isAddressAutocompleteLoading) && Intrinsics.areEqual(this.isAddressComponentsCollapsed, inputAddressComponent.isAddressComponentsCollapsed) && this.lastValueUpdateTs == inputAddressComponent.lastValueUpdateTs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.HideableComponent
    public final ArrayList getAssociatedViews() {
        return this.associatedViews;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.DisableableComponent
    public final JsonLogicBoolean getDisabled() {
        return this.disabled;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.HideableComponent
    public final JsonLogicBoolean getHidden() {
        return this.hidden;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent
    public final long getLastValueUpdateTs() {
        return this.lastValueUpdateTs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent
    public final String getName() {
        return this.name;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final TextController getTextControllerForAddressCity() {
        return this.textControllerForAddressCity;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final TextController getTextControllerForAddressPostalCode() {
        return this.textControllerForAddressPostalCode;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final TextController getTextControllerForAddressStreet1() {
        return this.textControllerForAddressStreet1;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final TextController getTextControllerForAddressStreet2() {
        return this.textControllerForAddressStreet2;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final TextController getTextControllerForAddressSubdivision() {
        return this.textControllerForAddressSubdivision;
    }

    public final int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.street1), 31, this.street2), 31, this.city), 31, this.subdivision), 31, this.postalCode);
        JsonLogicBoolean jsonLogicBoolean = this.hidden;
        int iHashCode = (iM + (jsonLogicBoolean == null ? 0 : jsonLogicBoolean.rule.hashCode())) * 31;
        JsonLogicBoolean jsonLogicBoolean2 = this.disabled;
        int iHashCode2 = (this.autocompleteMethod.hashCode() + ((iHashCode + (jsonLogicBoolean2 == null ? 0 : jsonLogicBoolean2.rule.hashCode())) * 31)) * 31;
        String str = this.searchQuery;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<Suggestion> list = this.searchResults;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.selectedSearchResultId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isAddressAutocompleteLoading;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isAddressComponentsCollapsed;
        return Long.hashCode(this.lastValueUpdateTs) + ((iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    /* JADX INFO: renamed from: isAddressFieldCollapsed, reason: from getter */
    public final TwoStateViewController getIsAddressFieldCollapsed() {
        return this.isAddressFieldCollapsed;
    }

    public final String toString() {
        Boolean bool = this.isAddressComponentsCollapsed;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("InputAddressComponent(name=", this.name, ", street1=", this.street1, ", street2=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.street2, ", city=", this.city, ", subdivision=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.subdivision, ", postalCode=", this.postalCode, ", hidden=");
        sbM.append(this.hidden);
        sbM.append(", disabled=");
        sbM.append(this.disabled);
        sbM.append(", autocompleteMethod=");
        sbM.append(this.autocompleteMethod);
        sbM.append(", searchQuery=");
        sbM.append(this.searchQuery);
        sbM.append(", searchResults=");
        LinearGradient$$ExternalSyntheticOutline0.m(", selectedSearchResultId=", this.selectedSearchResultId, ", isAddressAutocompleteLoading=", sbM, this.searchResults);
        BackEventCompat$$ExternalSyntheticOutline3.m(sbM, this.isAddressAutocompleteLoading, ", isAddressComponentsCollapsed=", bool, ", lastValueUpdateTs=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.lastValueUpdateTs, CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final InputAddressComponent updateAddressCity(String str) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, null, str == null ? "" : str, null, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), 16375, null), this);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final InputAddressComponent updateAddressPostalCode(String str) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, null, null, null, str == null ? "" : str, null, null, null, null, null, null, null, null, System.currentTimeMillis(), 16351, null), this);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final InputAddressComponent updateAddressStreet1(String str) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, str == null ? "" : str, null, null, null, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), 16381, null), this);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final InputAddressComponent updateAddressStreet2(String str) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, str == null ? "" : str, null, null, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), 16379, null), this);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final InputAddressComponent updateAddressSubdivision(String str) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, null, null, str == null ? "" : str, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), 16367, null), this);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.AddressValueComponent
    public final InputAddressComponent updateCollapsedState(Boolean bool) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, null, null, null, null, null, null, null, null, null, null, null, bool, System.currentTimeMillis(), 8191, null), this);
    }

    public final InputAddressComponent updateIsAddressAutocompleteLoading(Boolean bool) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, null, null, null, null, null, null, null, null, null, null, bool, null, System.currentTimeMillis(), 12287, null), this);
    }

    public final InputAddressComponent updateSearchQuery(String str) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, null, null, null, null, null, null, null, str, null, null, null, null, System.currentTimeMillis(), 15871, null), this);
    }

    public final InputAddressComponent updateSelectedSearchResultId(String str) {
        return InputAddressComponentKt.copyControllers(copy$default(this, null, null, null, null, null, null, null, null, null, null, null, str, null, null, System.currentTimeMillis(), 14335, null), this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeString(this.street1);
        dest.writeString(this.street2);
        dest.writeString(this.city);
        dest.writeString(this.subdivision);
        dest.writeString(this.postalCode);
        dest.writeParcelable(this.hidden, i2);
        dest.writeParcelable(this.disabled, i2);
        dest.writeString(this.autocompleteMethod.name());
        dest.writeString(this.searchQuery);
        List<Suggestion> list = this.searchResults;
        if (list == null) {
            dest.writeInt(0);
        } else {
            Iterator itM = GMSSPrivateKey$$ExternalSyntheticOutline0.m(dest, list, 1);
            while (itM.hasNext()) {
                ((Suggestion) itM.next()).writeToParcel(dest, i2);
            }
        }
        dest.writeString(this.selectedSearchResultId);
        Boolean bool = this.isAddressAutocompleteLoading;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            GraphLocation$$ExternalSyntheticOutline0.m(dest, 1, bool);
        }
        Boolean bool2 = this.isAddressComponentsCollapsed;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            GraphLocation$$ExternalSyntheticOutline0.m(dest, 1, bool2);
        }
        dest.writeLong(this.lastValueUpdateTs);
    }
}
