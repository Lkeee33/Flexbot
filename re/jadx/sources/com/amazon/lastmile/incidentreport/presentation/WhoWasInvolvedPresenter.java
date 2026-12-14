package com.amazon.lastmile.incidentreport.presentation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.lastmile.incidentreport.models.IncidentReportInvolvedPerson;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: WhoWasInvolvedPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Model;", ExifInterface.TAG_MODEL, "Event", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WhoWasInvolvedPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: WhoWasInvolvedPresenter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event;", "", "ContinueClicked", "AddPerson", "PersonDeleted", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event$AddPerson;", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event$ContinueClicked;", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event$PersonDeleted;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: WhoWasInvolvedPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event$AddPerson;", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event;", "affectedParties", "", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "<init>", "(Ljava/util/List;)V", "getAffectedParties", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AddPerson implements Event {
            public static final int $stable = 8;
            private final List<IncidentReportInvolvedPerson> affectedParties;

            public AddPerson(List<IncidentReportInvolvedPerson> affectedParties) {
                Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
                this.affectedParties = affectedParties;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AddPerson copy$default(AddPerson addPerson, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = addPerson.affectedParties;
                }
                return addPerson.copy(list);
            }

            public final List<IncidentReportInvolvedPerson> component1() {
                return this.affectedParties;
            }

            public final AddPerson copy(List<IncidentReportInvolvedPerson> affectedParties) {
                Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
                return new AddPerson(affectedParties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AddPerson) && Intrinsics.areEqual(this.affectedParties, ((AddPerson) other).affectedParties);
            }

            public final List<IncidentReportInvolvedPerson> getAffectedParties() {
                return this.affectedParties;
            }

            public int hashCode() {
                return this.affectedParties.hashCode();
            }

            public String toString() {
                return j$a$$ExternalSyntheticOutline1.m("AddPerson(affectedParties=", CrashDetailKeys.CLOSED_PARENTHESIS, this.affectedParties);
            }
        }

        /* JADX INFO: compiled from: WhoWasInvolvedPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event$ContinueClicked;", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event;", "affectedParties", "", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "<init>", "(Ljava/util/List;)V", "getAffectedParties", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ContinueClicked implements Event {
            public static final int $stable = 8;
            private final List<IncidentReportInvolvedPerson> affectedParties;

            public ContinueClicked(List<IncidentReportInvolvedPerson> affectedParties) {
                Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
                this.affectedParties = affectedParties;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ContinueClicked copy$default(ContinueClicked continueClicked, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = continueClicked.affectedParties;
                }
                return continueClicked.copy(list);
            }

            public final List<IncidentReportInvolvedPerson> component1() {
                return this.affectedParties;
            }

            public final ContinueClicked copy(List<IncidentReportInvolvedPerson> affectedParties) {
                Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
                return new ContinueClicked(affectedParties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ContinueClicked) && Intrinsics.areEqual(this.affectedParties, ((ContinueClicked) other).affectedParties);
            }

            public final List<IncidentReportInvolvedPerson> getAffectedParties() {
                return this.affectedParties;
            }

            public int hashCode() {
                return this.affectedParties.hashCode();
            }

            public String toString() {
                return j$a$$ExternalSyntheticOutline1.m("ContinueClicked(affectedParties=", CrashDetailKeys.CLOSED_PARENTHESIS, this.affectedParties);
            }
        }

        /* JADX INFO: compiled from: WhoWasInvolvedPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event$PersonDeleted;", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event;", "affectedParties", "", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "<init>", "(Ljava/util/List;)V", "getAffectedParties", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PersonDeleted implements Event {
            public static final int $stable = 8;
            private final List<IncidentReportInvolvedPerson> affectedParties;

            public PersonDeleted(List<IncidentReportInvolvedPerson> affectedParties) {
                Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
                this.affectedParties = affectedParties;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PersonDeleted copy$default(PersonDeleted personDeleted, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = personDeleted.affectedParties;
                }
                return personDeleted.copy(list);
            }

            public final List<IncidentReportInvolvedPerson> component1() {
                return this.affectedParties;
            }

            public final PersonDeleted copy(List<IncidentReportInvolvedPerson> affectedParties) {
                Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
                return new PersonDeleted(affectedParties);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PersonDeleted) && Intrinsics.areEqual(this.affectedParties, ((PersonDeleted) other).affectedParties);
            }

            public final List<IncidentReportInvolvedPerson> getAffectedParties() {
                return this.affectedParties;
            }

            public int hashCode() {
                return this.affectedParties.hashCode();
            }

            public String toString() {
                return j$a$$ExternalSyntheticOutline1.m("PersonDeleted(affectedParties=", CrashDetailKeys.CLOSED_PARENTHESIS, this.affectedParties);
            }
        }
    }

    /* JADX INFO: compiled from: WhoWasInvolvedPresenter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "affectedParties", "", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/WhoWasInvolvedPresenter$Event;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getAffectedParties", "()Ljava/util/List;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 8;
        private final List<IncidentReportInvolvedPerson> affectedParties;
        private final Function1<Event, Unit> onEvent;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(List<IncidentReportInvolvedPerson> affectedParties, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.affectedParties = affectedParties;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, List list, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = model.affectedParties;
            }
            if ((i2 & 2) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(list, function1);
        }

        public final List<IncidentReportInvolvedPerson> component1() {
            return this.affectedParties;
        }

        public final Function1<Event, Unit> component2() {
            return this.onEvent;
        }

        public final Model copy(List<IncidentReportInvolvedPerson> affectedParties, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(affectedParties, "affectedParties");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(affectedParties, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.affectedParties, model.affectedParties) && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final List<IncidentReportInvolvedPerson> getAffectedParties() {
            return this.affectedParties;
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + (this.affectedParties.hashCode() * 31);
        }

        public String toString() {
            return "Model(affectedParties=" + this.affectedParties + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
