package com.amazon.rabbit.android.itinerary.models.translator;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.lastmile.itinerary.models.Address;
import com.amazon.lastmile.itinerary.models.Container;
import com.amazon.lastmile.itinerary.models.Fulfillment;
import com.amazon.lastmile.itinerary.models.Package;
import com.amazon.lastmile.itinerary.models.Stop;
import com.amazon.lastmile.itinerary.models.Substop;
import com.amazon.lastmile.itinerary.models.WorkflowConstruct;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslateStopContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006\u0012\u0010\u0010\t\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u0006\u0012\u0010\u0010\f\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\u0006\u0012\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u0010j\u0002`\u00110\u0006\u0012\u0010\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u0006\u0012\u0010\u0010\u0015\u001a\f\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010#\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0013\u0010$\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006HÆ\u0003J\u0013\u0010%\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u0006HÆ\u0003J\u0013\u0010&\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\u0006HÆ\u0003J\u0013\u0010'\u001a\f\u0012\b\u0012\u00060\u0010j\u0002`\u00110\u0006HÆ\u0003J\u0013\u0010(\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u0006HÆ\u0003J\u0013\u0010)\u001a\f\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u0006HÆ\u0003J\u008f\u0001\u0010*\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u0012\b\u0002\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00062\u0012\b\u0002\u0010\t\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u00062\u0012\b\u0002\u0010\f\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\u00062\u0012\b\u0002\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u0010j\u0002`\u00110\u00062\u0012\b\u0002\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u00062\u0012\b\u0002\u0010\u0015\u001a\f\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u0006HÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\t\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u001b\u0010\f\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u001b\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u0010j\u0002`\u00110\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u001b\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u001b\u0010\u0015\u001a\f\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001d¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/models/translator/TranslateStopResult;", "", "stop", "Lcom/amazon/lastmile/itinerary/models/Stop;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Stop;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/lastmile/itinerary/models/Substop;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Substop;", MagicStopsDaoConstants.TABLE_STOP_ADDRESSES, "Lcom/amazon/lastmile/itinerary/models/Address;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Address;", "fulfillments", "Lcom/amazon/lastmile/itinerary/models/Fulfillment;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Fulfillment;", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, "Lcom/amazon/lastmile/itinerary/models/Package;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Package;", "workflowConstructs", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstruct;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/WorkflowConstruct;", "containers", "Lcom/amazon/lastmile/itinerary/models/Container;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Container;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Stop;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getStop", "()Lcom/amazon/lastmile/itinerary/models/Stop;", "getSubstops", "()Ljava/util/List;", "getAddresses", "getFulfillments", "getPackages", "getWorkflowConstructs", "getContainers", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidItineraryModels_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TranslateStopResult {
    private final List<Address> addresses;
    private final List<Container> containers;
    private final List<Fulfillment> fulfillments;
    private final List<Package> packages;
    private final Stop stop;
    private final List<Substop> substops;
    private final List<WorkflowConstruct> workflowConstructs;

    public TranslateStopResult(Stop stop, List<Substop> substops, List<Address> addresses, List<Fulfillment> fulfillments, List<Package> packages, List<WorkflowConstruct> workflowConstructs, List<Container> containers) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        Intrinsics.checkNotNullParameter(fulfillments, "fulfillments");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
        Intrinsics.checkNotNullParameter(containers, "containers");
        this.stop = stop;
        this.substops = substops;
        this.addresses = addresses;
        this.fulfillments = fulfillments;
        this.packages = packages;
        this.workflowConstructs = workflowConstructs;
        this.containers = containers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranslateStopResult copy$default(TranslateStopResult translateStopResult, Stop stop, List list, List list2, List list3, List list4, List list5, List list6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stop = translateStopResult.stop;
        }
        if ((i2 & 2) != 0) {
            list = translateStopResult.substops;
        }
        if ((i2 & 4) != 0) {
            list2 = translateStopResult.addresses;
        }
        if ((i2 & 8) != 0) {
            list3 = translateStopResult.fulfillments;
        }
        if ((i2 & 16) != 0) {
            list4 = translateStopResult.packages;
        }
        if ((i2 & 32) != 0) {
            list5 = translateStopResult.workflowConstructs;
        }
        if ((i2 & 64) != 0) {
            list6 = translateStopResult.containers;
        }
        List list7 = list5;
        List list8 = list6;
        List list9 = list4;
        List list10 = list2;
        return translateStopResult.copy(stop, list, list10, list3, list9, list7, list8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Stop getStop() {
        return this.stop;
    }

    public final List<Substop> component2() {
        return this.substops;
    }

    public final List<Address> component3() {
        return this.addresses;
    }

    public final List<Fulfillment> component4() {
        return this.fulfillments;
    }

    public final List<Package> component5() {
        return this.packages;
    }

    public final List<WorkflowConstruct> component6() {
        return this.workflowConstructs;
    }

    public final List<Container> component7() {
        return this.containers;
    }

    public final TranslateStopResult copy(Stop stop, List<Substop> substops, List<Address> addresses, List<Fulfillment> fulfillments, List<Package> packages, List<WorkflowConstruct> workflowConstructs, List<Container> containers) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        Intrinsics.checkNotNullParameter(fulfillments, "fulfillments");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
        Intrinsics.checkNotNullParameter(containers, "containers");
        return new TranslateStopResult(stop, substops, addresses, fulfillments, packages, workflowConstructs, containers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateStopResult)) {
            return false;
        }
        TranslateStopResult translateStopResult = (TranslateStopResult) other;
        return Intrinsics.areEqual(this.stop, translateStopResult.stop) && Intrinsics.areEqual(this.substops, translateStopResult.substops) && Intrinsics.areEqual(this.addresses, translateStopResult.addresses) && Intrinsics.areEqual(this.fulfillments, translateStopResult.fulfillments) && Intrinsics.areEqual(this.packages, translateStopResult.packages) && Intrinsics.areEqual(this.workflowConstructs, translateStopResult.workflowConstructs) && Intrinsics.areEqual(this.containers, translateStopResult.containers);
    }

    public final List<Address> getAddresses() {
        return this.addresses;
    }

    public final List<Container> getContainers() {
        return this.containers;
    }

    public final List<Fulfillment> getFulfillments() {
        return this.fulfillments;
    }

    public final List<Package> getPackages() {
        return this.packages;
    }

    public final Stop getStop() {
        return this.stop;
    }

    public final List<Substop> getSubstops() {
        return this.substops;
    }

    public final List<WorkflowConstruct> getWorkflowConstructs() {
        return this.workflowConstructs;
    }

    public int hashCode() {
        return this.containers.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.stop.hashCode() * 31, 31, this.substops), 31, this.addresses), 31, this.fulfillments), 31, this.packages), 31, this.workflowConstructs);
    }

    public String toString() {
        Stop stop = this.stop;
        List<Substop> list = this.substops;
        List<Address> list2 = this.addresses;
        List<Fulfillment> list3 = this.fulfillments;
        List<Package> list4 = this.packages;
        List<WorkflowConstruct> list5 = this.workflowConstructs;
        List<Container> list6 = this.containers;
        StringBuilder sb = new StringBuilder("TranslateStopResult(stop=");
        sb.append(stop);
        sb.append(", substops=");
        sb.append(list);
        sb.append(", addresses=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list2, ", fulfillments=", list3, ", packages=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list4, ", workflowConstructs=", list5, ", containers=");
        return D$$ExternalSyntheticOutline0.m(sb, list6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
