package com.amazon.rabbit.returns.business.packagedamaged;

import a.B$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageDamagedContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JK\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006("}, d2 = {"Lcom/amazon/rabbit/returns/business/packagedamaged/PackageDamagedContract;", "", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "displayItem", "enteredFromState", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "geocodesLongitude", "", "geocodesLatitude", "<init>", "(Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Ljava/util/List;Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;DD)V", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "getReturnableItems", "()Ljava/util/List;", "getDisplayItem", "()Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "getEnteredFromState", "()Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "getGeocodesLongitude", "()D", "getGeocodesLatitude", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageDamagedContract {
    private final ReturnablesListItem displayItem;
    private final EnteredFromStateSources enteredFromState;
    private final double geocodesLatitude;
    private final double geocodesLongitude;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;

    public PackageDamagedContract(ReturnsVersion returnsVersion, List<ReturnablesListItem> returnableItems, ReturnablesListItem displayItem, EnteredFromStateSources enteredFromState, double d2, double d3) {
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(displayItem, "displayItem");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        this.returnsVersion = returnsVersion;
        this.returnableItems = returnableItems;
        this.displayItem = displayItem;
        this.enteredFromState = enteredFromState;
        this.geocodesLongitude = d2;
        this.geocodesLatitude = d3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackageDamagedContract copy$default(PackageDamagedContract packageDamagedContract, ReturnsVersion returnsVersion, List list, ReturnablesListItem returnablesListItem, EnteredFromStateSources enteredFromStateSources, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            returnsVersion = packageDamagedContract.returnsVersion;
        }
        if ((i2 & 2) != 0) {
            list = packageDamagedContract.returnableItems;
        }
        if ((i2 & 4) != 0) {
            returnablesListItem = packageDamagedContract.displayItem;
        }
        if ((i2 & 8) != 0) {
            enteredFromStateSources = packageDamagedContract.enteredFromState;
        }
        if ((i2 & 16) != 0) {
            d2 = packageDamagedContract.geocodesLongitude;
        }
        if ((i2 & 32) != 0) {
            d3 = packageDamagedContract.geocodesLatitude;
        }
        double d4 = d3;
        double d5 = d2;
        return packageDamagedContract.copy(returnsVersion, list, returnablesListItem, enteredFromStateSources, d5, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final List<ReturnablesListItem> component2() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReturnablesListItem getDisplayItem() {
        return this.displayItem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getGeocodesLongitude() {
        return this.geocodesLongitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getGeocodesLatitude() {
        return this.geocodesLatitude;
    }

    public final PackageDamagedContract copy(ReturnsVersion returnsVersion, List<ReturnablesListItem> returnableItems, ReturnablesListItem displayItem, EnteredFromStateSources enteredFromState, double geocodesLongitude, double geocodesLatitude) {
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(displayItem, "displayItem");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        return new PackageDamagedContract(returnsVersion, returnableItems, displayItem, enteredFromState, geocodesLongitude, geocodesLatitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageDamagedContract)) {
            return false;
        }
        PackageDamagedContract packageDamagedContract = (PackageDamagedContract) other;
        return this.returnsVersion == packageDamagedContract.returnsVersion && Intrinsics.areEqual(this.returnableItems, packageDamagedContract.returnableItems) && Intrinsics.areEqual(this.displayItem, packageDamagedContract.displayItem) && this.enteredFromState == packageDamagedContract.enteredFromState && Double.compare(this.geocodesLongitude, packageDamagedContract.geocodesLongitude) == 0 && Double.compare(this.geocodesLatitude, packageDamagedContract.geocodesLatitude) == 0;
    }

    public final ReturnablesListItem getDisplayItem() {
        return this.displayItem;
    }

    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    public final double getGeocodesLatitude() {
        return this.geocodesLatitude;
    }

    public final double getGeocodesLongitude() {
        return this.geocodesLongitude;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public int hashCode() {
        return Double.hashCode(this.geocodesLatitude) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.geocodesLongitude, (this.enteredFromState.hashCode() + ((this.displayItem.hashCode() + B$$ExternalSyntheticOutline0.m(this.returnsVersion.hashCode() * 31, 31, this.returnableItems)) * 31)) * 31, 31);
    }

    public String toString() {
        ReturnsVersion returnsVersion = this.returnsVersion;
        List<ReturnablesListItem> list = this.returnableItems;
        ReturnablesListItem returnablesListItem = this.displayItem;
        EnteredFromStateSources enteredFromStateSources = this.enteredFromState;
        double d2 = this.geocodesLongitude;
        double d3 = this.geocodesLatitude;
        StringBuilder sb = new StringBuilder("PackageDamagedContract(returnsVersion=");
        sb.append(returnsVersion);
        sb.append(", returnableItems=");
        sb.append(list);
        sb.append(", displayItem=");
        sb.append(returnablesListItem);
        sb.append(", enteredFromState=");
        sb.append(enteredFromStateSources);
        sb.append(", geocodesLongitude=");
        sb.append(d2);
        return Geocode$$ExternalSyntheticOutline0.m(d3, ", geocodesLatitude=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
