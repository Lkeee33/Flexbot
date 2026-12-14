package com.amazon.rds.toggleiconbutton;

import android.view.View;
import com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMView;
import com.amazon.rabbit.activityhub.keyfactors.view.KeyFactorDescriptionModal;
import com.amazon.rabbit.android.communication.brics.selectmessage.SelectMessageView;
import com.amazon.rabbit.pickup.routeoverview.RouteOverviewView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class RDSToggleIconButton$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSToggleIconButton$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RDSToggleIconButton) obj).toggle();
                break;
            case 1:
                TakeSelfieSMView._init_$lambda$2((TakeSelfieSMView) obj, view);
                break;
            case 2:
                KeyFactorDescriptionModal.lambda$1$0((KeyFactorDescriptionModal) obj, view);
                break;
            case 3:
                SelectMessageView._init_$lambda$0((SelectMessageView) obj, view);
                break;
            case 4:
                ((Function0) obj).invoke();
                break;
            default:
                RouteOverviewView.renderContent$lambda$3$0((RouteOverviewView) obj, view);
                break;
        }
    }
}
