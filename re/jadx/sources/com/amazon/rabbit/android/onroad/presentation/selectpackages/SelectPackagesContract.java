package com.amazon.rabbit.android.onroad.presentation.selectpackages;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.lastmile.itinerary.models.Package;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.reasoncodeguardrails.ReasonCodeGuardrailsData;
import com.amazon.rabbit.android.onroad.presentation.returnpackages.ReturnGuardrailsMetricData;
import com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.IconStyle;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import io.reactivex.rxjava3.core.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPackagesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0010\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0014j\u0002`\u00150\u0013\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u00104\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b5J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b7J\u0010\u00108\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b9J\u000e\u0010:\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b;J\u000e\u0010<\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b=J\u0016\u0010>\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bHÀ\u0003¢\u0006\u0002\b?J\u0010\u0010@\u001a\u0004\u0018\u00010\rHÀ\u0003¢\u0006\u0002\bAJ\u0012\u0010B\u001a\u0004\u0018\u00010\u000fHÀ\u0003¢\u0006\u0004\bC\u0010*J\u0010\u0010D\u001a\u0004\u0018\u00010\u0011HÀ\u0003¢\u0006\u0002\bEJ\u0018\u0010F\u001a\f\u0012\b\u0012\u00060\u0014j\u0002`\u00150\u0013HÀ\u0003¢\u0006\u0002\bGJ\u001c\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017HÀ\u0003¢\u0006\u0002\bIJ\u0016\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aHÀ\u0003¢\u0006\u0002\bKJ¸\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0012\b\u0002\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0014j\u0002`\u00150\u00132\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010MJ\u0014\u0010N\u001a\u00020\u000f2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010P\u001a\u00020QHÖ\u0081\u0004J\n\u0010R\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0014\u0010\b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u001c\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0080\u0004¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0014j\u0002`\u00150\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\"\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001c\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006S"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesContract;", "", "title", "", "subtitle", "selectedNoneStyle", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;", "selectedSomeStyle", "selectedAllStyle", "fulfillmentReason", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "selectedReasonCodeGuardrailsData", "Lcom/amazon/rabbit/android/onroad/core/reasoncodeguardrails/ReasonCodeGuardrailsData;", "isBRICorTBARFlow", "", "returnGuardrailsMetricData", "Lcom/amazon/rabbit/android/onroad/presentation/returnpackages/ReturnGuardrailsMetricData;", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, "", "Lcom/amazon/lastmile/itinerary/models/Package;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Package;", "packageIcons", "", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "iconUpdates", "Lio/reactivex/rxjava3/core/Observable;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/PackageIconUpdate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;Lcom/amazon/rabbit/android/onroad/core/reasoncodeguardrails/ReasonCodeGuardrailsData;Ljava/lang/Boolean;Lcom/amazon/rabbit/android/onroad/presentation/returnpackages/ReturnGuardrailsMetricData;Ljava/util/List;Ljava/util/Map;Lio/reactivex/rxjava3/core/Observable;)V", "getTitle$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getSubtitle$RabbitAndroidOnRoad_release", "getSelectedNoneStyle$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;", "getSelectedSomeStyle$RabbitAndroidOnRoad_release", "getSelectedAllStyle$RabbitAndroidOnRoad_release", "getFulfillmentReason$RabbitAndroidOnRoad_release", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "getSelectedReasonCodeGuardrailsData$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/core/reasoncodeguardrails/ReasonCodeGuardrailsData;", "isBRICorTBARFlow$RabbitAndroidOnRoad_release", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReturnGuardrailsMetricData$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/returnpackages/ReturnGuardrailsMetricData;", "getPackages$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "getPackageIcons$RabbitAndroidOnRoad_release", "()Ljava/util/Map;", "getIconUpdates$RabbitAndroidOnRoad_release", "()Lio/reactivex/rxjava3/core/Observable;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "component4", "component4$RabbitAndroidOnRoad_release", "component5", "component5$RabbitAndroidOnRoad_release", "component6", "component6$RabbitAndroidOnRoad_release", "component7", "component7$RabbitAndroidOnRoad_release", "component8", "component8$RabbitAndroidOnRoad_release", "component9", "component9$RabbitAndroidOnRoad_release", "component10", "component10$RabbitAndroidOnRoad_release", "component11", "component11$RabbitAndroidOnRoad_release", "component12", "component12$RabbitAndroidOnRoad_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;Lcom/amazon/rabbit/android/onroad/core/reasoncodeguardrails/ReasonCodeGuardrailsData;Ljava/lang/Boolean;Lcom/amazon/rabbit/android/onroad/presentation/returnpackages/ReturnGuardrailsMetricData;Ljava/util/List;Ljava/util/Map;Lio/reactivex/rxjava3/core/Observable;)Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesContract;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectPackagesContract {
    private final FulfillmentReason fulfillmentReason;
    private final Observable<PackageIconUpdate> iconUpdates;
    private final Boolean isBRICorTBARFlow;
    private final Map<String, IconStyle> packageIcons;
    private final List<Package> packages;
    private final ReturnGuardrailsMetricData returnGuardrailsMetricData;
    private final SelectPackagesFooter selectedAllStyle;
    private final SelectPackagesFooter selectedNoneStyle;
    private final ReasonCodeGuardrailsData selectedReasonCodeGuardrailsData;
    private final SelectPackagesFooter selectedSomeStyle;
    private final String subtitle;
    private final String title;

    public SelectPackagesContract(String title, String str, SelectPackagesFooter selectPackagesFooter, SelectPackagesFooter selectedSomeStyle, SelectPackagesFooter selectedAllStyle, FulfillmentReason fulfillmentReason, ReasonCodeGuardrailsData reasonCodeGuardrailsData, Boolean bool, ReturnGuardrailsMetricData returnGuardrailsMetricData, List<Package> packages, Map<String, IconStyle> map, Observable<PackageIconUpdate> observable) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(selectedSomeStyle, "selectedSomeStyle");
        Intrinsics.checkNotNullParameter(selectedAllStyle, "selectedAllStyle");
        Intrinsics.checkNotNullParameter(packages, "packages");
        this.title = title;
        this.subtitle = str;
        this.selectedNoneStyle = selectPackagesFooter;
        this.selectedSomeStyle = selectedSomeStyle;
        this.selectedAllStyle = selectedAllStyle;
        this.fulfillmentReason = fulfillmentReason;
        this.selectedReasonCodeGuardrailsData = reasonCodeGuardrailsData;
        this.isBRICorTBARFlow = bool;
        this.returnGuardrailsMetricData = returnGuardrailsMetricData;
        this.packages = packages;
        this.packageIcons = map;
        this.iconUpdates = observable;
    }

    public /* synthetic */ SelectPackagesContract(String str, String str2, SelectPackagesFooter selectPackagesFooter, SelectPackagesFooter selectPackagesFooter2, SelectPackagesFooter selectPackagesFooter3, FulfillmentReason fulfillmentReason, ReasonCodeGuardrailsData reasonCodeGuardrailsData, Boolean bool, ReturnGuardrailsMetricData returnGuardrailsMetricData, List list, Map map, Observable observable, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : selectPackagesFooter, selectPackagesFooter2, selectPackagesFooter3, (i2 & 32) != 0 ? null : fulfillmentReason, (i2 & 64) != 0 ? null : reasonCodeGuardrailsData, (i2 & 128) != 0 ? null : bool, (i2 & 256) != 0 ? null : returnGuardrailsMetricData, list, (i2 & 1024) != 0 ? null : map, (i2 & 2048) != 0 ? null : observable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectPackagesContract copy$default(SelectPackagesContract selectPackagesContract, String str, String str2, SelectPackagesFooter selectPackagesFooter, SelectPackagesFooter selectPackagesFooter2, SelectPackagesFooter selectPackagesFooter3, FulfillmentReason fulfillmentReason, ReasonCodeGuardrailsData reasonCodeGuardrailsData, Boolean bool, ReturnGuardrailsMetricData returnGuardrailsMetricData, List list, Map map, Observable observable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectPackagesContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = selectPackagesContract.subtitle;
        }
        if ((i2 & 4) != 0) {
            selectPackagesFooter = selectPackagesContract.selectedNoneStyle;
        }
        if ((i2 & 8) != 0) {
            selectPackagesFooter2 = selectPackagesContract.selectedSomeStyle;
        }
        if ((i2 & 16) != 0) {
            selectPackagesFooter3 = selectPackagesContract.selectedAllStyle;
        }
        if ((i2 & 32) != 0) {
            fulfillmentReason = selectPackagesContract.fulfillmentReason;
        }
        if ((i2 & 64) != 0) {
            reasonCodeGuardrailsData = selectPackagesContract.selectedReasonCodeGuardrailsData;
        }
        if ((i2 & 128) != 0) {
            bool = selectPackagesContract.isBRICorTBARFlow;
        }
        if ((i2 & 256) != 0) {
            returnGuardrailsMetricData = selectPackagesContract.returnGuardrailsMetricData;
        }
        if ((i2 & 512) != 0) {
            list = selectPackagesContract.packages;
        }
        if ((i2 & 1024) != 0) {
            map = selectPackagesContract.packageIcons;
        }
        if ((i2 & 2048) != 0) {
            observable = selectPackagesContract.iconUpdates;
        }
        Map map2 = map;
        Observable observable2 = observable;
        ReturnGuardrailsMetricData returnGuardrailsMetricData2 = returnGuardrailsMetricData;
        List list2 = list;
        ReasonCodeGuardrailsData reasonCodeGuardrailsData2 = reasonCodeGuardrailsData;
        Boolean bool2 = bool;
        SelectPackagesFooter selectPackagesFooter4 = selectPackagesFooter3;
        FulfillmentReason fulfillmentReason2 = fulfillmentReason;
        return selectPackagesContract.copy(str, str2, selectPackagesFooter, selectPackagesFooter2, selectPackagesFooter4, fulfillmentReason2, reasonCodeGuardrailsData2, bool2, returnGuardrailsMetricData2, list2, map2, observable2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<Package> component10$RabbitAndroidOnRoad_release() {
        return this.packages;
    }

    public final Map<String, IconStyle> component11$RabbitAndroidOnRoad_release() {
        return this.packageIcons;
    }

    public final Observable<PackageIconUpdate> component12$RabbitAndroidOnRoad_release() {
        return this.iconUpdates;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final SelectPackagesFooter getSelectedNoneStyle() {
        return this.selectedNoneStyle;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoad_release, reason: from getter */
    public final SelectPackagesFooter getSelectedSomeStyle() {
        return this.selectedSomeStyle;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidOnRoad_release, reason: from getter */
    public final SelectPackagesFooter getSelectedAllStyle() {
        return this.selectedAllStyle;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidOnRoad_release, reason: from getter */
    public final FulfillmentReason getFulfillmentReason() {
        return this.fulfillmentReason;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidOnRoad_release, reason: from getter */
    public final ReasonCodeGuardrailsData getSelectedReasonCodeGuardrailsData() {
        return this.selectedReasonCodeGuardrailsData;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidOnRoad_release, reason: from getter */
    public final Boolean getIsBRICorTBARFlow() {
        return this.isBRICorTBARFlow;
    }

    /* JADX INFO: renamed from: component9$RabbitAndroidOnRoad_release, reason: from getter */
    public final ReturnGuardrailsMetricData getReturnGuardrailsMetricData() {
        return this.returnGuardrailsMetricData;
    }

    public final SelectPackagesContract copy(String title, String subtitle, SelectPackagesFooter selectedNoneStyle, SelectPackagesFooter selectedSomeStyle, SelectPackagesFooter selectedAllStyle, FulfillmentReason fulfillmentReason, ReasonCodeGuardrailsData selectedReasonCodeGuardrailsData, Boolean isBRICorTBARFlow, ReturnGuardrailsMetricData returnGuardrailsMetricData, List<Package> packages, Map<String, IconStyle> packageIcons, Observable<PackageIconUpdate> iconUpdates) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(selectedSomeStyle, "selectedSomeStyle");
        Intrinsics.checkNotNullParameter(selectedAllStyle, "selectedAllStyle");
        Intrinsics.checkNotNullParameter(packages, "packages");
        return new SelectPackagesContract(title, subtitle, selectedNoneStyle, selectedSomeStyle, selectedAllStyle, fulfillmentReason, selectedReasonCodeGuardrailsData, isBRICorTBARFlow, returnGuardrailsMetricData, packages, packageIcons, iconUpdates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPackagesContract)) {
            return false;
        }
        SelectPackagesContract selectPackagesContract = (SelectPackagesContract) other;
        return Intrinsics.areEqual(this.title, selectPackagesContract.title) && Intrinsics.areEqual(this.subtitle, selectPackagesContract.subtitle) && Intrinsics.areEqual(this.selectedNoneStyle, selectPackagesContract.selectedNoneStyle) && Intrinsics.areEqual(this.selectedSomeStyle, selectPackagesContract.selectedSomeStyle) && Intrinsics.areEqual(this.selectedAllStyle, selectPackagesContract.selectedAllStyle) && this.fulfillmentReason == selectPackagesContract.fulfillmentReason && Intrinsics.areEqual(this.selectedReasonCodeGuardrailsData, selectPackagesContract.selectedReasonCodeGuardrailsData) && Intrinsics.areEqual(this.isBRICorTBARFlow, selectPackagesContract.isBRICorTBARFlow) && Intrinsics.areEqual(this.returnGuardrailsMetricData, selectPackagesContract.returnGuardrailsMetricData) && Intrinsics.areEqual(this.packages, selectPackagesContract.packages) && Intrinsics.areEqual(this.packageIcons, selectPackagesContract.packageIcons) && Intrinsics.areEqual(this.iconUpdates, selectPackagesContract.iconUpdates);
    }

    public final FulfillmentReason getFulfillmentReason$RabbitAndroidOnRoad_release() {
        return this.fulfillmentReason;
    }

    public final Observable<PackageIconUpdate> getIconUpdates$RabbitAndroidOnRoad_release() {
        return this.iconUpdates;
    }

    public final Map<String, IconStyle> getPackageIcons$RabbitAndroidOnRoad_release() {
        return this.packageIcons;
    }

    public final List<Package> getPackages$RabbitAndroidOnRoad_release() {
        return this.packages;
    }

    public final ReturnGuardrailsMetricData getReturnGuardrailsMetricData$RabbitAndroidOnRoad_release() {
        return this.returnGuardrailsMetricData;
    }

    public final SelectPackagesFooter getSelectedAllStyle$RabbitAndroidOnRoad_release() {
        return this.selectedAllStyle;
    }

    public final SelectPackagesFooter getSelectedNoneStyle$RabbitAndroidOnRoad_release() {
        return this.selectedNoneStyle;
    }

    public final ReasonCodeGuardrailsData getSelectedReasonCodeGuardrailsData$RabbitAndroidOnRoad_release() {
        return this.selectedReasonCodeGuardrailsData;
    }

    public final SelectPackagesFooter getSelectedSomeStyle$RabbitAndroidOnRoad_release() {
        return this.selectedSomeStyle;
    }

    public final String getSubtitle$RabbitAndroidOnRoad_release() {
        return this.subtitle;
    }

    public final String getTitle$RabbitAndroidOnRoad_release() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SelectPackagesFooter selectPackagesFooter = this.selectedNoneStyle;
        int iHashCode3 = (this.selectedAllStyle.hashCode() + ((this.selectedSomeStyle.hashCode() + ((iHashCode2 + (selectPackagesFooter == null ? 0 : selectPackagesFooter.hashCode())) * 31)) * 31)) * 31;
        FulfillmentReason fulfillmentReason = this.fulfillmentReason;
        int iHashCode4 = (iHashCode3 + (fulfillmentReason == null ? 0 : fulfillmentReason.hashCode())) * 31;
        ReasonCodeGuardrailsData reasonCodeGuardrailsData = this.selectedReasonCodeGuardrailsData;
        int iHashCode5 = (iHashCode4 + (reasonCodeGuardrailsData == null ? 0 : reasonCodeGuardrailsData.hashCode())) * 31;
        Boolean bool = this.isBRICorTBARFlow;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        ReturnGuardrailsMetricData returnGuardrailsMetricData = this.returnGuardrailsMetricData;
        int iM = B$$ExternalSyntheticOutline0.m((iHashCode6 + (returnGuardrailsMetricData == null ? 0 : returnGuardrailsMetricData.hashCode())) * 31, 31, this.packages);
        Map<String, IconStyle> map = this.packageIcons;
        int iHashCode7 = (iM + (map == null ? 0 : map.hashCode())) * 31;
        Observable<PackageIconUpdate> observable = this.iconUpdates;
        return iHashCode7 + (observable != null ? observable.hashCode() : 0);
    }

    public final Boolean isBRICorTBARFlow$RabbitAndroidOnRoad_release() {
        return this.isBRICorTBARFlow;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        SelectPackagesFooter selectPackagesFooter = this.selectedNoneStyle;
        SelectPackagesFooter selectPackagesFooter2 = this.selectedSomeStyle;
        SelectPackagesFooter selectPackagesFooter3 = this.selectedAllStyle;
        FulfillmentReason fulfillmentReason = this.fulfillmentReason;
        ReasonCodeGuardrailsData reasonCodeGuardrailsData = this.selectedReasonCodeGuardrailsData;
        Boolean bool = this.isBRICorTBARFlow;
        ReturnGuardrailsMetricData returnGuardrailsMetricData = this.returnGuardrailsMetricData;
        List<Package> list = this.packages;
        Map<String, IconStyle> map = this.packageIcons;
        Observable<PackageIconUpdate> observable = this.iconUpdates;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SelectPackagesContract(title=", str, ", subtitle=", str2, ", selectedNoneStyle=");
        sbM.append(selectPackagesFooter);
        sbM.append(", selectedSomeStyle=");
        sbM.append(selectPackagesFooter2);
        sbM.append(", selectedAllStyle=");
        sbM.append(selectPackagesFooter3);
        sbM.append(", fulfillmentReason=");
        sbM.append(fulfillmentReason);
        sbM.append(", selectedReasonCodeGuardrailsData=");
        sbM.append(reasonCodeGuardrailsData);
        sbM.append(", isBRICorTBARFlow=");
        sbM.append(bool);
        sbM.append(", returnGuardrailsMetricData=");
        sbM.append(returnGuardrailsMetricData);
        sbM.append(", packages=");
        sbM.append(list);
        sbM.append(", packageIcons=");
        sbM.append(map);
        sbM.append(", iconUpdates=");
        sbM.append(observable);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
