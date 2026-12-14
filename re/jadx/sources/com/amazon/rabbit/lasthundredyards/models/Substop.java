package com.amazon.rabbit.lasthundredyards.models;

import androidx.compose.material3.NavigationDrawerKt$$ExternalSyntheticLambda0;
import com.amazon.geo.mapsv2.layers.LayerManagerV2$$ExternalSyntheticLambda12;
import com.amazon.rabbit.profiler.TraceKey$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: Substop.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0013R\u0016\u0010!\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001e¨\u0006&²\u0006\n\u0010'\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u001dX\u008a\u0084\u0002À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "", "id", "", "getId", "()Ljava/lang/String;", "location", "Lcom/amazon/rabbit/lasthundredyards/models/Location;", "getLocation", "()Lcom/amazon/rabbit/lasthundredyards/models/Location;", "jobs", "", "Lcom/amazon/rabbit/lasthundredyards/models/Job;", "getJobs", "()Ljava/util/Set;", "promises", "", "Lcom/amazon/rabbit/lasthundredyards/models/SubstopPromise;", "getPromises", "()Ljava/util/List;", "overrideDestinationAddress", "getOverrideDestinationAddress", "buildingLocation", "getBuildingLocation", "state", "Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;", "getState", "()Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;", "isDivert", "", "()Z", "contractIds", "getContractIds", "buildingPlaceMetadata", "Lcom/amazon/rabbit/lasthundredyards/models/BuildingPlaceMetadata;", "getBuildingPlaceMetadata", "()Lcom/amazon/rabbit/lasthundredyards/models/BuildingPlaceMetadata;", "isAutoCompleted", "LastHundredYardsModels-Kotlin", "anyPending", "anyReattemptable", "allFailed"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Substop {

    /* JADX INFO: compiled from: Substop.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static BuildingPlaceMetadata getBuildingPlaceMetadata(Substop substop) {
            return Substop.super.getBuildingPlaceMetadata();
        }

        @Deprecated
        public static List<String> getContractIds(Substop substop) {
            return Substop.super.getContractIds();
        }

        @Deprecated
        public static SubstopState getState(Substop substop) {
            return Substop.super.getState();
        }

        @Deprecated
        public static boolean isAutoCompleted(Substop substop) {
            return Substop.super.isAutoCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean _get_state_$lambda$0(Substop substop) {
        Set<Job> jobs = substop.getJobs();
        if ((jobs instanceof Collection) && jobs.isEmpty()) {
            return false;
        }
        Iterator<T> it = jobs.iterator();
        while (it.hasNext()) {
            if (((Job) it.next()).getState() == JobState.PENDING) {
                return true;
            }
        }
        return false;
    }

    private static boolean _get_state_$lambda$1(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean _get_state_$lambda$2(Substop substop) {
        Set<Job> jobs = substop.getJobs();
        if ((jobs instanceof Collection) && jobs.isEmpty()) {
            return false;
        }
        Iterator<T> it = jobs.iterator();
        while (it.hasNext()) {
            if (((Job) it.next()).getState() == JobState.REATTEMPTABLE) {
                return true;
            }
        }
        return false;
    }

    private static boolean _get_state_$lambda$3(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean _get_state_$lambda$4(Substop substop) {
        Set<Job> jobs = substop.getJobs();
        if ((jobs instanceof Collection) && jobs.isEmpty()) {
            return true;
        }
        Iterator<T> it = jobs.iterator();
        while (it.hasNext()) {
            if (((Job) it.next()).getState() != JobState.FAILED) {
                return false;
            }
        }
        return true;
    }

    private static boolean _get_state_$lambda$5(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    Location getBuildingLocation();

    default BuildingPlaceMetadata getBuildingPlaceMetadata() {
        return null;
    }

    default List<String> getContractIds() {
        Set<Parcel> parcels = SubstopExtensionsKt.getParcels(this);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parcels, 10));
        Iterator<T> it = parcels.iterator();
        while (it.hasNext()) {
            arrayList.add(((Parcel) it.next()).getId());
        }
        return arrayList;
    }

    String getId();

    Set<Job> getJobs();

    Location getLocation();

    Location getOverrideDestinationAddress();

    List<SubstopPromise> getPromises();

    default SubstopState getState() {
        Lazy lazy = LazyKt.lazy(new NavigationDrawerKt$$ExternalSyntheticLambda0(this, 8));
        Lazy lazy2 = LazyKt.lazy(new TraceKey$$ExternalSyntheticLambda0(this, 10));
        Lazy lazy3 = LazyKt.lazy(new LayerManagerV2$$ExternalSyntheticLambda12(this, 6));
        if (_get_state_$lambda$1(lazy)) {
            return SubstopState.PENDING;
        }
        if (_get_state_$lambda$3(lazy2)) {
            return SubstopState.REATTEMPTABLE;
        }
        return _get_state_$lambda$5(lazy3) ? SubstopState.FAILED : SubstopState.SUCCESSFUL;
    }

    default boolean isAutoCompleted() {
        return false;
    }

    boolean isDivert();
}
