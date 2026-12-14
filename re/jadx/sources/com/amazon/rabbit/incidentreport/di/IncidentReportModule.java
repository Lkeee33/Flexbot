package com.amazon.rabbit.incidentreport.di;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.d2v.TemporaryDriverToVehicleLinkStore;
import com.amazon.rabbit.android.presentation.util.PhoneNumberValidator;
import com.amazon.rabbit.android.util.NetworkUtils;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: IncidentReportModule.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/incidentreport/di/IncidentReportModule;", "", "<init>", "()V", "RabbitIncidentReport-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {PhoneNumberValidator.class, PhoneNumberUtil.class, TemporaryDriverToVehicleLinkStore.class, NetworkUtils.class, WeblabManager.class}, library = true)
public final class IncidentReportModule {
    public static final int $stable = 0;
}
