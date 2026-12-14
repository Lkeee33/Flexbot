package org.bouncycastle.jcajce.provider.symmetric;

import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda21;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

/* JADX INFO: loaded from: classes21.dex */
abstract class SymmetricAlgorithmProvider extends AlgorithmProvider {
    public void addCMacAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.addAlgorithm("Mac." + str + "-CMAC", str2);
        StringBuilder sbM = NativeModuleInitializer$$ExternalSyntheticLambda21.m(str, "-CMAC", GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Alg.Alias.Mac.", str, "CMAC"), "KeyGenerator.", configurableProvider);
        sbM.append(str);
        sbM.append("-CMAC");
        configurableProvider.addAlgorithm(sbM.toString(), str3);
        configurableProvider.addAlgorithm(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Alg.Alias.KeyGenerator.", str, "CMAC"), str + "-CMAC");
    }

    public void addGMacAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.addAlgorithm("Mac." + str + "-GMAC", str2);
        StringBuilder sbM = NativeModuleInitializer$$ExternalSyntheticLambda21.m(str, "-GMAC", GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Alg.Alias.Mac.", str, "GMAC"), "KeyGenerator.", configurableProvider);
        sbM.append(str);
        sbM.append("-GMAC");
        configurableProvider.addAlgorithm(sbM.toString(), str3);
        configurableProvider.addAlgorithm(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Alg.Alias.KeyGenerator.", str, "GMAC"), str + "-GMAC");
    }

    public void addPoly1305Algorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.addAlgorithm("Mac.POLY1305-" + str, str2);
        configurableProvider.addAlgorithm("Alg.Alias.Mac.POLY1305" + str, "POLY1305-" + str);
        configurableProvider.addAlgorithm("KeyGenerator.POLY1305-" + str, str3);
        configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.POLY1305" + str, "POLY1305-" + str);
    }
}
