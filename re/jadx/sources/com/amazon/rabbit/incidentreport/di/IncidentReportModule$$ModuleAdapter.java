package com.amazon.rabbit.incidentreport.di;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes15.dex */
public final class IncidentReportModule$$ModuleAdapter extends ModuleAdapter<IncidentReportModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.presentation.util.PhoneNumberValidator", "members/com.google.i18n.phonenumbers.PhoneNumberUtil", "members/com.amazon.rabbit.android.data.d2v.TemporaryDriverToVehicleLinkStore", "com.amazon.rabbit.android.util.NetworkUtils", "com.amazon.rabbit.android.business.weblabs.WeblabManager"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public IncidentReportModule$$ModuleAdapter() {
        super(IncidentReportModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public IncidentReportModule newModule() {
        return new IncidentReportModule();
    }
}
