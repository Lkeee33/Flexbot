package com.amazon.rabbit.returns.business.instationinstructions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.resources.StringsProvider;
import com.amazon.rabbit.returns.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InStationInstructionsUIData.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000b¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsBackhaulUIData;", "Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsUIData;", "stringsProvider", "Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "<init>", "(Lcom/amazon/rabbit/android/shared/resources/StringsProvider;)V", "getStringsProvider", "()Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "headerText", "", "getHeaderText", "()Ljava/lang/String;", "bodyText1", "getBodyText1", "bodyText2", "getBodyText2", "bodyText3", "getBodyText3", "expanderHeader1", "getExpanderHeader1", "expanderBodyText1", "getExpanderBodyText1", "primaryButtonText", "getPrimaryButtonText", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InStationInstructionsBackhaulUIData implements InStationInstructionsUIData {
    private final StringsProvider stringsProvider;

    public InStationInstructionsBackhaulUIData(StringsProvider stringsProvider) {
        Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
        this.stringsProvider = stringsProvider;
    }

    public static /* synthetic */ InStationInstructionsBackhaulUIData copy$default(InStationInstructionsBackhaulUIData inStationInstructionsBackhaulUIData, StringsProvider stringsProvider, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringsProvider = inStationInstructionsBackhaulUIData.stringsProvider;
        }
        return inStationInstructionsBackhaulUIData.copy(stringsProvider);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringsProvider getStringsProvider() {
        return this.stringsProvider;
    }

    public final InStationInstructionsBackhaulUIData copy(StringsProvider stringsProvider) {
        Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
        return new InStationInstructionsBackhaulUIData(stringsProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InStationInstructionsBackhaulUIData) && Intrinsics.areEqual(this.stringsProvider, ((InStationInstructionsBackhaulUIData) other).stringsProvider);
    }

    @Override // com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsUIData
    public String getBodyText1() {
        return this.stringsProvider.getString(R.string.backhaul_in_station_body_1);
    }

    @Override // com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsUIData
    public String getBodyText2() {
        return this.stringsProvider.getString(R.string.backhaul_in_station_body_2);
    }

    @Override // com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsUIData
    public String getBodyText3() {
        return this.stringsProvider.getString(R.string.backhaul_in_station_body_3);
    }

    @Override // com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsUIData
    public String getExpanderBodyText1() {
        return this.stringsProvider.getString(R.string.rack_returns_are_only_available_during_station_operating_hours);
    }

    @Override // com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsUIData
    public String getExpanderHeader1() {
        return this.stringsProvider.getString(R.string.backhaul_delivering_after_station_hours);
    }

    @Override // com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsUIData
    public String getHeaderText() {
        return this.stringsProvider.getString(R.string.backhaul_in_station_header);
    }

    @Override // com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsUIData
    public String getPrimaryButtonText() {
        return this.stringsProvider.getString(R.string.backhaul_scan_packages);
    }

    public final StringsProvider getStringsProvider() {
        return this.stringsProvider;
    }

    public int hashCode() {
        return this.stringsProvider.hashCode();
    }

    public String toString() {
        return "InStationInstructionsBackhaulUIData(stringsProvider=" + this.stringsProvider + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
