package com.amazon.lastmile.incidentreport.presentation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: AddBriefDescriptionPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/AddBriefDescriptionPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/incidentreport/presentation/AddBriefDescriptionPresenter$Model;", ExifInterface.TAG_MODEL, "Event", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AddBriefDescriptionPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: AddBriefDescriptionPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/AddBriefDescriptionPresenter$Event;", "", HistoryManagerImpl.INPUT_KEY, "", "<init>", "(Ljava/lang/String;)V", "getInput", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Event {
        public static final int $stable = 0;
        private final String input;

        public Event(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
        }

        public static /* synthetic */ Event copy$default(Event event, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = event.input;
            }
            return event.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        public final Event copy(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new Event(input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Event) && Intrinsics.areEqual(this.input, ((Event) other).input);
        }

        public final String getInput() {
            return this.input;
        }

        public int hashCode() {
            return this.input.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Event(input=", this.input, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AddBriefDescriptionPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/AddBriefDescriptionPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "initialInput", "", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/AddBriefDescriptionPresenter$Event;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getInitialInput", "()Ljava/lang/String;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 0;
        private final String initialInput;
        private final Function1<Event, Unit> onEvent;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(String initialInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(initialInput, "initialInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.initialInput = initialInput;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, String str, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = model.initialInput;
            }
            if ((i2 & 2) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(str, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInitialInput() {
            return this.initialInput;
        }

        public final Function1<Event, Unit> component2() {
            return this.onEvent;
        }

        public final Model copy(String initialInput, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(initialInput, "initialInput");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(initialInput, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.initialInput, model.initialInput) && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final String getInitialInput() {
            return this.initialInput;
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + (this.initialInput.hashCode() * 31);
        }

        public String toString() {
            return "Model(initialInput=" + this.initialInput + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
