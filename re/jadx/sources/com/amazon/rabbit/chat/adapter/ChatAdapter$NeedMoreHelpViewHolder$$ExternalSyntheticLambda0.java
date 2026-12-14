package com.amazon.rabbit.chat.adapter;

import android.view.View;
import com.amazon.lastmile.polaroid.renderers.PolaroidRendererAdapter;
import com.amazon.rabbit.incidentreport.presentation.LocationSelectionQuestionRenderer;
import kotlin.jvm.functions.Function1;
import kotlinx.datetime.TimeZone;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ChatAdapter$NeedMoreHelpViewHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ChatAdapter$NeedMoreHelpViewHolder$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ChatAdapter.NeedMoreHelpViewHolder.bind$lambda$0((ChatAdapter.NeedMoreHelpViewHolder) this.f$0, (String) this.f$1, view);
                break;
            case 1:
                PolaroidRendererAdapter.ViewHolder._init_$lambda$0((PolaroidRendererAdapter.ViewHolder) this.f$0, (Function1) this.f$1, view);
                break;
            default:
                ((LocationSelectionQuestionRenderer) this.f$0).showTimerPicker((TimeZone) this.f$1);
                break;
        }
    }
}
