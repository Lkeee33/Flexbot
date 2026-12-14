package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.maps.ShapeAnnotationContainer;

/* JADX INFO: compiled from: ESignatureComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u00022\u00020\u00032\u00020\u0004R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR(\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001c\u0010\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/ESignatureComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/BitmapValueComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/DisableableComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/HideableComponent;", "", "Lcom/withpersona/sdk2/inquiry/steps/ui/view/AssociatedHideableView;", "associatedViews", "Ljava/util/List;", "getAssociatedViews", "()Ljava/util/List;", "getAssociatedViews$annotations", "()V", "Lorg/maplibre/android/maps/ShapeAnnotationContainer;", "bitmapController", "Lorg/maplibre/android/maps/ShapeAnnotationContainer;", "getBitmapController", "()Lorg/maplibre/android/maps/ShapeAnnotationContainer;", "setBitmapController", "(Lorg/maplibre/android/maps/ShapeAnnotationContainer;)V", "getBitmapController$annotations", "Landroid/graphics/Bitmap;", "value", "Landroid/graphics/Bitmap;", "getValue", "()Landroid/graphics/Bitmap;", "setValue", "(Landroid/graphics/Bitmap;)V", "getValue$annotations", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ESignatureComponent implements UiComponent, BitmapValueComponent<ESignatureComponent>, DisableableComponent, HideableComponent {
    public static final Parcelable.Creator<ESignatureComponent> CREATOR = new Creator();
    public final ArrayList associatedViews;
    public ShapeAnnotationContainer bitmapController;
    public final JsonLogicBoolean disabled;
    public final JsonLogicBoolean hidden;
    public final long lastValueUpdateTs;
    public final String name;

    /* JADX INFO: compiled from: ESignatureComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ESignatureComponent> {
        @Override // android.os.Parcelable.Creator
        public final ESignatureComponent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ESignatureComponent(parcel.readString(), (JsonLogicBoolean) parcel.readParcelable(ESignatureComponent.class.getClassLoader()), (JsonLogicBoolean) parcel.readParcelable(ESignatureComponent.class.getClassLoader()), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final ESignatureComponent[] newArray(int i2) {
            return new ESignatureComponent[i2];
        }
    }

    public ESignatureComponent(String name, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.hidden = jsonLogicBoolean;
        this.disabled = jsonLogicBoolean2;
        this.lastValueUpdateTs = j2;
        this.associatedViews = new ArrayList();
        this.bitmapController = new ShapeAnnotationContainer();
    }

    public static ESignatureComponent copy$default(ESignatureComponent eSignatureComponent, String name, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = eSignatureComponent.name;
        }
        if ((i2 & 2) != 0) {
            jsonLogicBoolean = eSignatureComponent.hidden;
        }
        if ((i2 & 4) != 0) {
            jsonLogicBoolean2 = eSignatureComponent.disabled;
        }
        if ((i2 & 8) != 0) {
            j2 = eSignatureComponent.lastValueUpdateTs;
        }
        long j3 = j2;
        eSignatureComponent.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        JsonLogicBoolean jsonLogicBoolean3 = jsonLogicBoolean2;
        return new ESignatureComponent(name, jsonLogicBoolean, jsonLogicBoolean3, j3);
    }

    public static /* synthetic */ void getAssociatedViews$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getBitmapController$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ESignatureComponent)) {
            return false;
        }
        ESignatureComponent eSignatureComponent = (ESignatureComponent) obj;
        return Intrinsics.areEqual(this.name, eSignatureComponent.name) && Intrinsics.areEqual(this.hidden, eSignatureComponent.hidden) && Intrinsics.areEqual(this.disabled, eSignatureComponent.disabled) && this.lastValueUpdateTs == eSignatureComponent.lastValueUpdateTs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.HideableComponent
    public final ArrayList getAssociatedViews() {
        return this.associatedViews;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.BitmapValueComponent
    public final ShapeAnnotationContainer getBitmapController() {
        return this.bitmapController;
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

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        JsonLogicBoolean jsonLogicBoolean = this.hidden;
        int iHashCode2 = (iHashCode + (jsonLogicBoolean == null ? 0 : jsonLogicBoolean.rule.hashCode())) * 31;
        JsonLogicBoolean jsonLogicBoolean2 = this.disabled;
        return Long.hashCode(this.lastValueUpdateTs) + ((iHashCode2 + (jsonLogicBoolean2 != null ? jsonLogicBoolean2.rule.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ESignatureComponent(name=" + this.name + ", hidden=" + this.hidden + ", disabled=" + this.disabled + ", lastValueUpdateTs=" + this.lastValueUpdateTs + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.BitmapValueComponent
    public final ESignatureComponent update() {
        ESignatureComponent eSignatureComponentCopy$default = copy$default(this, null, null, null, System.currentTimeMillis(), 7, null);
        eSignatureComponentCopy$default.getClass();
        ShapeAnnotationContainer shapeAnnotationContainer = this.bitmapController;
        Intrinsics.checkNotNullParameter(shapeAnnotationContainer, "<set-?>");
        eSignatureComponentCopy$default.bitmapController = shapeAnnotationContainer;
        return eSignatureComponentCopy$default;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeParcelable(this.hidden, i2);
        dest.writeParcelable(this.disabled, i2);
        dest.writeLong(this.lastValueUpdateTs);
    }
}
