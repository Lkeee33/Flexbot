package com.withpersona.sdk2.inquiry.steps.ui.components;

import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.InputCheckbox;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.TwoStateViewController;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputCheckboxComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u00022\u00020\u00032\u00020\u0004R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR(\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/SingleBooleanValueComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/DisableableComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/HideableComponent;", "", "Lcom/withpersona/sdk2/inquiry/steps/ui/view/AssociatedHideableView;", "associatedViews", "Ljava/util/List;", "getAssociatedViews", "()Ljava/util/List;", "getAssociatedViews$annotations", "()V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;", "twoStateViewController", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;", "getTwoStateViewController", "()Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;", "setTwoStateViewController", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/TwoStateViewController;)V", "getTwoStateViewController$annotations", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InputCheckboxComponent implements UiComponent, SingleBooleanValueComponent<InputCheckboxComponent>, DisableableComponent, HideableComponent {
    public static final Parcelable.Creator<InputCheckboxComponent> CREATOR = new Creator();
    public final ArrayList associatedViews;
    public final JsonLogicBoolean disabled;
    public final JsonLogicBoolean hidden;
    public final long lastValueUpdateTs;
    public final String name;
    public TwoStateViewController twoStateViewController;
    public final boolean value;

    /* JADX INFO: compiled from: InputCheckboxComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InputCheckboxComponent> {
        @Override // android.os.Parcelable.Creator
        public final InputCheckboxComponent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InputCheckboxComponent(parcel.readLong(), (JsonLogicBoolean) parcel.readParcelable(InputCheckboxComponent.class.getClassLoader()), (JsonLogicBoolean) parcel.readParcelable(InputCheckboxComponent.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final InputCheckboxComponent[] newArray(int i2) {
            return new InputCheckboxComponent[i2];
        }
    }

    public InputCheckboxComponent(long j2, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, String name, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = z2;
        this.hidden = jsonLogicBoolean;
        this.disabled = jsonLogicBoolean2;
        this.lastValueUpdateTs = j2;
        this.associatedViews = new ArrayList();
        this.twoStateViewController = new TwoStateViewController(z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InputCheckboxComponent(InputCheckbox config, boolean z2) {
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.name;
        InputCheckbox.Attributes attributes = config.attributes;
        this(0L, attributes != null ? attributes.hidden : null, attributes != null ? attributes.disabled : null, str, z2);
    }

    public static InputCheckboxComponent copy$default(InputCheckboxComponent inputCheckboxComponent, String name, boolean z2, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = inputCheckboxComponent.name;
        }
        if ((i2 & 2) != 0) {
            z2 = inputCheckboxComponent.value;
        }
        boolean z3 = z2;
        if ((i2 & 4) != 0) {
            jsonLogicBoolean = inputCheckboxComponent.hidden;
        }
        if ((i2 & 8) != 0) {
            jsonLogicBoolean2 = inputCheckboxComponent.disabled;
        }
        if ((i2 & 16) != 0) {
            j2 = inputCheckboxComponent.lastValueUpdateTs;
        }
        inputCheckboxComponent.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new InputCheckboxComponent(j2, jsonLogicBoolean, jsonLogicBoolean2, name, z3);
    }

    public static /* synthetic */ void getAssociatedViews$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getTwoStateViewController$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputCheckboxComponent)) {
            return false;
        }
        InputCheckboxComponent inputCheckboxComponent = (InputCheckboxComponent) obj;
        return Intrinsics.areEqual(this.name, inputCheckboxComponent.name) && this.value == inputCheckboxComponent.value && Intrinsics.areEqual(this.hidden, inputCheckboxComponent.hidden) && Intrinsics.areEqual(this.disabled, inputCheckboxComponent.disabled) && this.lastValueUpdateTs == inputCheckboxComponent.lastValueUpdateTs;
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

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.SingleBooleanValueComponent
    public final TwoStateViewController getTwoStateViewController() {
        return this.twoStateViewController;
    }

    public final int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.value);
        JsonLogicBoolean jsonLogicBoolean = this.hidden;
        int iHashCode = (iM + (jsonLogicBoolean == null ? 0 : jsonLogicBoolean.rule.hashCode())) * 31;
        JsonLogicBoolean jsonLogicBoolean2 = this.disabled;
        return Long.hashCode(this.lastValueUpdateTs) + ((iHashCode + (jsonLogicBoolean2 != null ? jsonLogicBoolean2.rule.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("InputCheckboxComponent(name=", this.name, ", value=", ", hidden=", this.value);
        sbM.append(this.hidden);
        sbM.append(", disabled=");
        sbM.append(this.disabled);
        sbM.append(", lastValueUpdateTs=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.lastValueUpdateTs, CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.SingleBooleanValueComponent
    public final InputCheckboxComponent update(boolean z2) {
        InputCheckboxComponent inputCheckboxComponentCopy$default = copy$default(this, null, z2, null, null, System.currentTimeMillis(), 13, null);
        TwoStateViewController twoStateViewController = this.twoStateViewController;
        inputCheckboxComponentCopy$default.getClass();
        Intrinsics.checkNotNullParameter(twoStateViewController, "<set-?>");
        inputCheckboxComponentCopy$default.twoStateViewController = twoStateViewController;
        return inputCheckboxComponentCopy$default;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeInt(this.value ? 1 : 0);
        dest.writeParcelable(this.hidden, i2);
        dest.writeParcelable(this.disabled, i2);
        dest.writeLong(this.lastValueUpdateTs);
    }
}
