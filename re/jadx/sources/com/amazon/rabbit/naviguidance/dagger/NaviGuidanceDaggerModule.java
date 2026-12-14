package com.amazon.rabbit.naviguidance.dagger;

import com.amazon.rabbit.naviguidance.NaviGuidanceStateMachineDataSync;
import com.amazon.rabbit.naviguidance.guidance.GetStopArrivalGuidanceInputCreatorTask;
import com.amazon.rabbit.naviguidance.guidance.UnableToDeliverGuidanceInputCreatorTask;
import com.amazon.rabbit.naviguidance.util.NaviGuidanceDataSyncUtil;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: NaviGuidanceDaggerModule.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/naviguidance/dagger/NaviGuidanceDaggerModule;", "", "<init>", "()V", "RabbitGuidance-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {NaviGuidanceStateMachineDataSync.class, NaviGuidanceDataSyncUtil.class, UnableToDeliverGuidanceInputCreatorTask.class, GetStopArrivalGuidanceInputCreatorTask.class}, library = true)
public final class NaviGuidanceDaggerModule {
}
