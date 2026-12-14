package com.swmansion.rnscreens.safearea;

/* JADX INFO: compiled from: SafeAreaProvider.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface SafeAreaProvider {
    EdgeInsets getInterfaceInsets();

    void removeOnInterfaceInsetsChangeListener(SafeAreaView safeAreaView);

    void setOnInterfaceInsetsChangeListener(SafeAreaView safeAreaView);
}
