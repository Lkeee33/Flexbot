package com.amazon.lastmile.incidentreport.backstack;

import androidx.compose.runtime.State;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: PresenterBackstackScope.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0012J\u001e\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\b\u0001\u0012\u00020\u000b0\nH&J\u001e\u0010\f\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\b\u0001\u0012\u00020\u000b0\nH&J$\u0010\r\u001a\u00020\b2\u001a\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/backstack/PresenterBackstackScope;", "", "lastBackstackChange", "Landroidx/compose/runtime/State;", "Lcom/amazon/lastmile/incidentreport/backstack/PresenterBackstackScope$BackstackChange;", "getLastBackstackChange", "()Landroidx/compose/runtime/State;", "push", "", "presenter", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "replaceTopWith", "replace", "presenters", "", "pop", "", "BackstackChange", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PresenterBackstackScope {

    /* JADX INFO: compiled from: PresenterBackstackScope.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\rR&\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\b\u0001\u0012\u00020\u00060\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/backstack/PresenterBackstackScope$BackstackChange;", "", "backstack", "", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "getBackstack", "()Ljava/util/List;", "action", "Lcom/amazon/lastmile/incidentreport/backstack/PresenterBackstackScope$BackstackChange$Action;", "getAction", "()Lcom/amazon/lastmile/incidentreport/backstack/PresenterBackstackScope$BackstackChange$Action;", JsonDocumentFields.ACTION, "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface BackstackChange {

        /* JADX INFO: compiled from: PresenterBackstackScope.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/incidentreport/backstack/PresenterBackstackScope$BackstackChange$Action;", "", "<init>", "(Ljava/lang/String;I)V", "PUSH", "POP", "REPLACE", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Action {
            PUSH,
            POP,
            REPLACE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<Action> getEntries() {
                return $ENTRIES;
            }
        }

        Action getAction();

        List<MoleculePresenter<Unit, ? extends BaseModel>> getBackstack();
    }

    State<BackstackChange> getLastBackstackChange();

    boolean pop();

    void push(MoleculePresenter<Unit, ? extends BaseModel> presenter);

    void replace(List<? extends MoleculePresenter<Unit, ? extends BaseModel>> presenters);

    void replaceTopWith(MoleculePresenter<Unit, ? extends BaseModel> presenter);
}
