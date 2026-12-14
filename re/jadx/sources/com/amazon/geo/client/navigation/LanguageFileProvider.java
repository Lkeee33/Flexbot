package com.amazon.geo.client.navigation;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes24.dex */
public abstract class LanguageFileProvider {
    public abstract ArrayList<String> availableLanguages();

    public abstract String getStringForLanguage(String str);
}
