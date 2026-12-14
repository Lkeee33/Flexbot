package com.iloq.mobile.keyupdater.repository;

import com.iloq.mobile.keyupdater.remote.ApiService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UrlRepositoryImpl.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class UrlRepositoryImpl implements UrlRepository {
    public final ApiService apiService;
    public final PreferencesRepository preferencesRepository;

    public UrlRepositoryImpl(ApiService apiService, PreferencesRepository preferencesRepository) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        Intrinsics.checkNotNullParameter(preferencesRepository, "preferencesRepository");
        this.apiService = apiService;
        this.preferencesRepository = preferencesRepository;
    }
}
