package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcHashAlgorithm;
import com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcOperation;
import com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcScanResult;
import com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcValidOperation;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.JpMyNumberNfcScanResultController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcScanComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR(\u0010\u000e\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\f\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/DisableableComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/HideableComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/LoadingIndicatorComponent;", "", "Lcom/withpersona/sdk2/inquiry/steps/ui/view/AssociatedHideableView;", "associatedViews", "Ljava/util/List;", "getAssociatedViews", "()Ljava/util/List;", "getAssociatedViews$annotations", "()V", "", "wasTapped", "Z", "getWasTapped", "()Z", "setWasTapped", "(Z)V", "getWasTapped$annotations", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcValidOperation;", "validOperation", "Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcValidOperation;", "getValidOperation", "()Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcValidOperation;", "getValidOperation$annotations", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/JpMyNumberNfcScanResultController;", "scanResultController", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/JpMyNumberNfcScanResultController;", "getScanResultController", "()Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/JpMyNumberNfcScanResultController;", "setScanResultController", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/JpMyNumberNfcScanResultController;)V", "getScanResultController$annotations", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JpMyNumberNfcScanComponent implements UiComponent, DisableableComponent, HideableComponent, LoadingIndicatorComponent {
    public static final Parcelable.Creator<JpMyNumberNfcScanComponent> CREATOR = new Creator();
    public final ArrayList associatedViews;
    public final JpMyNumberNfcScan config;
    public final JsonLogicBoolean disabled;
    public final JsonLogicBoolean hidden;
    public final long lastValueUpdateTs;
    public final String name;
    public final JpMyNumberNfcScanResult scanResult;
    public JpMyNumberNfcScanResultController scanResultController;
    public final JpMyNumberNfcValidOperation validOperation;
    public boolean wasTapped;

    /* JADX INFO: compiled from: JpMyNumberNfcScanComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JpMyNumberNfcScanComponent> {
        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcScanComponent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new JpMyNumberNfcScanComponent(parcel.readString(), (JpMyNumberNfcScan) parcel.readParcelable(JpMyNumberNfcScanComponent.class.getClassLoader()), (JsonLogicBoolean) parcel.readParcelable(JpMyNumberNfcScanComponent.class.getClassLoader()), (JsonLogicBoolean) parcel.readParcelable(JpMyNumberNfcScanComponent.class.getClassLoader()), (JpMyNumberNfcScanResult) parcel.readParcelable(JpMyNumberNfcScanComponent.class.getClassLoader()), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcScanComponent[] newArray(int i2) {
            return new JpMyNumberNfcScanComponent[i2];
        }
    }

    public JpMyNumberNfcScanComponent(String name, JpMyNumberNfcScan config, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, JpMyNumberNfcScanResult jpMyNumberNfcScanResult, long j2) {
        JpMyNumberNfcOperation next;
        String str;
        JpMyNumberNfcHashAlgorithm next2;
        List<String> list;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        this.name = name;
        this.config = config;
        this.hidden = jsonLogicBoolean;
        this.disabled = jsonLogicBoolean2;
        this.scanResult = jpMyNumberNfcScanResult;
        this.lastValueUpdateTs = j2;
        this.associatedViews = new ArrayList();
        JpMyNumberNfcValidOperation.Companion companion = JpMyNumberNfcValidOperation.Companion;
        JpMyNumberNfcScan.Attributes attributes = config.attributes;
        companion.getClass();
        JpMyNumberNfcValidOperation jpMyNumberNfcValidOperation = null;
        if (attributes != null) {
            JpMyNumberNfcOperation.Companion companion2 = JpMyNumberNfcOperation.INSTANCE;
            String str2 = attributes.operation;
            companion2.getClass();
            Iterator<JpMyNumberNfcOperation> it = JpMyNumberNfcOperation.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getRawValue(), str2));
            JpMyNumberNfcOperation jpMyNumberNfcOperation = next;
            if (jpMyNumberNfcOperation != null && (str = attributes.nonce) != null) {
                JpMyNumberNfcHashAlgorithm.Companion companion3 = JpMyNumberNfcHashAlgorithm.INSTANCE;
                String str3 = attributes.hashAlgorithm;
                companion3.getClass();
                Iterator<JpMyNumberNfcHashAlgorithm> it2 = JpMyNumberNfcHashAlgorithm.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(next2.getRawValue(), str3));
                JpMyNumberNfcHashAlgorithm jpMyNumberNfcHashAlgorithm = next2;
                if (jpMyNumberNfcHashAlgorithm != null && (list = attributes.passwords) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str4 : list) {
                        str4 = (str4 == null || str4.length() <= 0) ? null : str4;
                        if (str4 != null) {
                            arrayList.add(str4);
                        }
                    }
                    if (arrayList.size() >= jpMyNumberNfcOperation.getRequiredPasswordCount()) {
                        jpMyNumberNfcValidOperation = new JpMyNumberNfcValidOperation(jpMyNumberNfcOperation, str, jpMyNumberNfcHashAlgorithm, arrayList);
                    }
                }
            }
        }
        this.validOperation = jpMyNumberNfcValidOperation;
        this.scanResultController = new JpMyNumberNfcScanResultController(this.scanResult);
    }

    public static JpMyNumberNfcScanComponent copy$default(JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, String name, JpMyNumberNfcScan config, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, JpMyNumberNfcScanResult jpMyNumberNfcScanResult, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = jpMyNumberNfcScanComponent.name;
        }
        if ((i2 & 2) != 0) {
            config = jpMyNumberNfcScanComponent.config;
        }
        if ((i2 & 4) != 0) {
            jsonLogicBoolean = jpMyNumberNfcScanComponent.hidden;
        }
        if ((i2 & 8) != 0) {
            jsonLogicBoolean2 = jpMyNumberNfcScanComponent.disabled;
        }
        if ((i2 & 16) != 0) {
            jpMyNumberNfcScanResult = jpMyNumberNfcScanComponent.scanResult;
        }
        if ((i2 & 32) != 0) {
            j2 = jpMyNumberNfcScanComponent.lastValueUpdateTs;
        }
        long j3 = j2;
        jpMyNumberNfcScanComponent.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        JpMyNumberNfcScanResult jpMyNumberNfcScanResult2 = jpMyNumberNfcScanResult;
        JsonLogicBoolean jsonLogicBoolean3 = jsonLogicBoolean;
        return new JpMyNumberNfcScanComponent(name, config, jsonLogicBoolean3, jsonLogicBoolean2, jpMyNumberNfcScanResult2, j3);
    }

    public static /* synthetic */ void getAssociatedViews$annotations() {
    }

    @Json(ignore = true)
    public static /* synthetic */ void getScanResultController$annotations() {
    }

    public static /* synthetic */ void getValidOperation$annotations() {
    }

    public static /* synthetic */ void getWasTapped$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JpMyNumberNfcScanComponent)) {
            return false;
        }
        JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent = (JpMyNumberNfcScanComponent) obj;
        return Intrinsics.areEqual(this.name, jpMyNumberNfcScanComponent.name) && Intrinsics.areEqual(this.config, jpMyNumberNfcScanComponent.config) && Intrinsics.areEqual(this.hidden, jpMyNumberNfcScanComponent.hidden) && Intrinsics.areEqual(this.disabled, jpMyNumberNfcScanComponent.disabled) && Intrinsics.areEqual(this.scanResult, jpMyNumberNfcScanComponent.scanResult) && this.lastValueUpdateTs == jpMyNumberNfcScanComponent.lastValueUpdateTs;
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

    public final int hashCode() {
        int iHashCode = (this.config.hashCode() + (this.name.hashCode() * 31)) * 31;
        JsonLogicBoolean jsonLogicBoolean = this.hidden;
        int iHashCode2 = (iHashCode + (jsonLogicBoolean == null ? 0 : jsonLogicBoolean.rule.hashCode())) * 31;
        JsonLogicBoolean jsonLogicBoolean2 = this.disabled;
        int iHashCode3 = (iHashCode2 + (jsonLogicBoolean2 == null ? 0 : jsonLogicBoolean2.rule.hashCode())) * 31;
        JpMyNumberNfcScanResult jpMyNumberNfcScanResult = this.scanResult;
        return Long.hashCode(this.lastValueUpdateTs) + ((iHashCode3 + (jpMyNumberNfcScanResult != null ? jpMyNumberNfcScanResult.hashCode() : 0)) * 31);
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.LoadingIndicatorComponent
    public final void setWasTapped(boolean z2) {
        this.wasTapped = z2;
    }

    public final String toString() {
        return "JpMyNumberNfcScanComponent(name=" + this.name + ", config=" + this.config + ", hidden=" + this.hidden + ", disabled=" + this.disabled + ", scanResult=" + this.scanResult + ", lastValueUpdateTs=" + this.lastValueUpdateTs + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeParcelable(this.config, i2);
        dest.writeParcelable(this.hidden, i2);
        dest.writeParcelable(this.disabled, i2);
        dest.writeParcelable(this.scanResult, i2);
        dest.writeLong(this.lastValueUpdateTs);
    }
}
