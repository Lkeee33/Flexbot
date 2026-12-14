package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.StringSetController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputCheckboxGroupComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00000\u0004R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR(\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxGroupComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/DisableableComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/HideableComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/StringSetValueComponent;", "", "Lcom/withpersona/sdk2/inquiry/steps/ui/view/AssociatedHideableView;", "associatedViews", "Ljava/util/List;", "getAssociatedViews", "()Ljava/util/List;", "getAssociatedViews$annotations", "()V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/StringSetController;", "stringSetController", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/StringSetController;", "getStringSetController", "()Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/StringSetController;", "setStringSetController", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/StringSetController;)V", "getStringSetController$annotations", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InputCheckboxGroupComponent implements UiComponent, DisableableComponent, HideableComponent, StringSetValueComponent<InputCheckboxGroupComponent> {
    public static final Parcelable.Creator<InputCheckboxGroupComponent> CREATOR = new Creator();
    public final ArrayList associatedViews;
    public final JsonLogicBoolean disabled;
    public final JsonLogicBoolean hidden;
    public final long lastValueUpdateTs;
    public final String name;
    public StringSetController stringSetController;
    public final Set<String> value;

    /* JADX INFO: compiled from: InputCheckboxGroupComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InputCheckboxGroupComponent> {
        @Override // android.os.Parcelable.Creator
        public final InputCheckboxGroupComponent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashSet.add(parcel.readString());
            }
            return new InputCheckboxGroupComponent(string, linkedHashSet, (JsonLogicBoolean) parcel.readParcelable(InputCheckboxGroupComponent.class.getClassLoader()), (JsonLogicBoolean) parcel.readParcelable(InputCheckboxGroupComponent.class.getClassLoader()), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final InputCheckboxGroupComponent[] newArray(int i2) {
            return new InputCheckboxGroupComponent[i2];
        }
    }

    public InputCheckboxGroupComponent(String name, Set<String> value, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
        this.hidden = jsonLogicBoolean;
        this.disabled = jsonLogicBoolean2;
        this.lastValueUpdateTs = j2;
        this.associatedViews = new ArrayList();
        this.stringSetController = new StringSetController(value);
    }

    public static InputCheckboxGroupComponent copy$default(InputCheckboxGroupComponent inputCheckboxGroupComponent, String name, Set value, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = inputCheckboxGroupComponent.name;
        }
        if ((i2 & 2) != 0) {
            value = inputCheckboxGroupComponent.value;
        }
        if ((i2 & 4) != 0) {
            jsonLogicBoolean = inputCheckboxGroupComponent.hidden;
        }
        if ((i2 & 8) != 0) {
            jsonLogicBoolean2 = inputCheckboxGroupComponent.disabled;
        }
        if ((i2 & 16) != 0) {
            j2 = inputCheckboxGroupComponent.lastValueUpdateTs;
        }
        long j3 = j2;
        inputCheckboxGroupComponent.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonLogicBoolean jsonLogicBoolean3 = jsonLogicBoolean;
        return new InputCheckboxGroupComponent(name, value, jsonLogicBoolean3, jsonLogicBoolean2, j3);
    }

    public static /* synthetic */ void getAssociatedViews$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getStringSetController$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputCheckboxGroupComponent)) {
            return false;
        }
        InputCheckboxGroupComponent inputCheckboxGroupComponent = (InputCheckboxGroupComponent) obj;
        return Intrinsics.areEqual(this.name, inputCheckboxGroupComponent.name) && Intrinsics.areEqual(this.value, inputCheckboxGroupComponent.value) && Intrinsics.areEqual(this.hidden, inputCheckboxGroupComponent.hidden) && Intrinsics.areEqual(this.disabled, inputCheckboxGroupComponent.disabled) && this.lastValueUpdateTs == inputCheckboxGroupComponent.lastValueUpdateTs;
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

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.StringSetValueComponent
    public final StringSetController getStringSetController() {
        return this.stringSetController;
    }

    public final int hashCode() {
        int iM = FtsTableInfo$$ExternalSyntheticOutline0.m(this.value, this.name.hashCode() * 31, 31);
        JsonLogicBoolean jsonLogicBoolean = this.hidden;
        int iHashCode = (iM + (jsonLogicBoolean == null ? 0 : jsonLogicBoolean.rule.hashCode())) * 31;
        JsonLogicBoolean jsonLogicBoolean2 = this.disabled;
        return Long.hashCode(this.lastValueUpdateTs) + ((iHashCode + (jsonLogicBoolean2 != null ? jsonLogicBoolean2.rule.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InputCheckboxGroupComponent(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", hidden=");
        sb.append(this.hidden);
        sb.append(", disabled=");
        sb.append(this.disabled);
        sb.append(", lastValueUpdateTs=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.lastValueUpdateTs, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.StringSetValueComponent
    public final InputCheckboxGroupComponent update(Set newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        InputCheckboxGroupComponent inputCheckboxGroupComponentCopy$default = copy$default(this, null, newValue, null, null, System.currentTimeMillis(), 13, null);
        StringSetController stringSetController = this.stringSetController;
        inputCheckboxGroupComponentCopy$default.getClass();
        Intrinsics.checkNotNullParameter(stringSetController, "<set-?>");
        inputCheckboxGroupComponentCopy$default.stringSetController = stringSetController;
        return inputCheckboxGroupComponentCopy$default;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        Set<String> set = this.value;
        dest.writeInt(set.size());
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
        dest.writeParcelable(this.hidden, i2);
        dest.writeParcelable(this.disabled, i2);
        dest.writeLong(this.lastValueUpdateTs);
    }
}
