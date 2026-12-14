package com.amazon.rabbit.android.tedp.presenters.root;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: RootPresenter.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0004\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Model;", "Mode", "Event", ExifInterface.TAG_MODEL, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RootPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: RootPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event;", "", "Advertise", "Discover", "Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event$Advertise;", "Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event$Discover;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: RootPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event$Advertise;", "Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Advertise implements Event {
            public static final int $stable = 0;
            public static final Advertise INSTANCE = new Advertise();

            private Advertise() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Advertise);
            }

            public int hashCode() {
                return 753444999;
            }

            public String toString() {
                return "Advertise";
            }
        }

        /* JADX INFO: compiled from: RootPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event$Discover;", "Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Discover implements Event {
            public static final int $stable = 0;
            public static final Discover INSTANCE = new Discover();

            private Discover() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Discover);
            }

            public int hashCode() {
                return 873950089;
            }

            public String toString() {
                return "Discover";
            }
        }
    }

    /* JADX INFO: compiled from: RootPresenter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "INITIAL", "ADVERTISING", "DISCOVERING", "CONNECTING", "CONNECTED", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Mode {
        INITIAL,
        ADVERTISING,
        DISCOVERING,
        CONNECTING,
        CONNECTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: RootPresenter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Mode;", "childModel", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Event;", "", "<init>", "(Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Mode;Lsoftware/amazon/app/platform/presenter/BaseModel;Lkotlin/jvm/functions/Function1;)V", "getMode", "()Lcom/amazon/rabbit/android/tedp/presenters/root/RootPresenter$Mode;", "getChildModel", "()Lsoftware/amazon/app/platform/presenter/BaseModel;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 8;
        private final BaseModel childModel;
        private final Mode mode;
        private final Function1<Event, Unit> onEvent;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(Mode mode, BaseModel baseModel, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.mode = mode;
            this.childModel = baseModel;
            this.onEvent = onEvent;
        }

        public /* synthetic */ Model(Mode mode, BaseModel baseModel, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mode, (i2 & 2) != 0 ? null : baseModel, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, Mode mode, BaseModel baseModel, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mode = model.mode;
            }
            if ((i2 & 2) != 0) {
                baseModel = model.childModel;
            }
            if ((i2 & 4) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(mode, baseModel, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BaseModel getChildModel() {
            return this.childModel;
        }

        public final Function1<Event, Unit> component3() {
            return this.onEvent;
        }

        public final Model copy(Mode mode, BaseModel childModel, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(mode, childModel, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return this.mode == model.mode && Intrinsics.areEqual(this.childModel, model.childModel) && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final BaseModel getChildModel() {
            return this.childModel;
        }

        public final Mode getMode() {
            return this.mode;
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public int hashCode() {
            int iHashCode = this.mode.hashCode() * 31;
            BaseModel baseModel = this.childModel;
            return this.onEvent.hashCode() + ((iHashCode + (baseModel == null ? 0 : baseModel.hashCode())) * 31);
        }

        public String toString() {
            Mode mode = this.mode;
            BaseModel baseModel = this.childModel;
            Function1<Event, Unit> function1 = this.onEvent;
            StringBuilder sb = new StringBuilder("Model(mode=");
            sb.append(mode);
            sb.append(", childModel=");
            sb.append(baseModel);
            sb.append(", onEvent=");
            return GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(sb, function1, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
