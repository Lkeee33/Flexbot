package com.amazon.lastmile.mobile.network.barcode.discovery;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.lastmile.mobile.network.Endpoint;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.texmexconfig.models.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: DiscoveryPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter$Model;", "Event", ExifInterface.TAG_MODEL, "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DiscoveryPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: DiscoveryPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter$Event;", "", "Discovered", "Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter$Event$Discovered;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: DiscoveryPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter$Event$Discovered;", "Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter$Event;", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "Lcom/amazon/lastmile/mobile/network/Endpoint;", "<init>", "(Lcom/amazon/lastmile/mobile/network/Endpoint;)V", "getEndpoint", "()Lcom/amazon/lastmile/mobile/network/Endpoint;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Discovered implements Event {
            public static final int $stable = 8;
            private final Endpoint endpoint;

            public Discovered(Endpoint endpoint) {
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                this.endpoint = endpoint;
            }

            public static /* synthetic */ Discovered copy$default(Discovered discovered, Endpoint endpoint, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    endpoint = discovered.endpoint;
                }
                return discovered.copy(endpoint);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Endpoint getEndpoint() {
                return this.endpoint;
            }

            public final Discovered copy(Endpoint endpoint) {
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                return new Discovered(endpoint);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Discovered) && Intrinsics.areEqual(this.endpoint, ((Discovered) other).endpoint);
            }

            public final Endpoint getEndpoint() {
                return this.endpoint;
            }

            public int hashCode() {
                return this.endpoint.hashCode();
            }

            public String toString() {
                return "Discovered(endpoint=" + this.endpoint + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }
    }

    /* JADX INFO: compiled from: DiscoveryPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/mobile/network/barcode/discovery/DiscoveryPresenter$Event;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 0;
        private final Function1<Event, Unit> onEvent;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(function1);
        }

        public final Function1<Event, Unit> component1() {
            return this.onEvent;
        }

        public final Model copy(Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.onEvent, ((Model) other).onEvent);
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public int hashCode() {
            return this.onEvent.hashCode();
        }

        public String toString() {
            return "Model(onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
