package com.amazon.identity.auth.device.env;

import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.o7;
import com.amazon.rabbit.android.scanner.scannerview.ScanConstantsKt;
import com.amazonaws.services.s3.model.InstructionFileId;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class a extends EnvironmentUtils {
    static {
        Map<String, String> map = EnvironmentUtils.ASSOC_HANDLE_MAP;
        map.put("www.amazon.com.mx", "amzn_device_mx");
        map.put("www.amazon.co.uk", "amzn_device_uk");
        map.put("www.amazon.ca", "amzn_device_ca");
        map.put("www.amazon.de", "amzn_device_de");
        map.put("www.amazon.fr", "amzn_device_fr");
        map.put("www.amazon.it", "amzn_device_it");
        map.put("www.amazon.in", "amzn_device_in");
        map.put("www.amazon.es", "amzn_device_es");
        map.put("www.amazon.co.jp", "amzn_device_jp");
        map.put("www.amazon.com.br", "amzn_device_br");
        map.put("www.amazon.nl", "amzn_device_nl");
        map.put("www.amazon.com.au", "amzn_device_au");
        map.put("www.amazon.com.sa", "amzn_device_sa");
        map.put("www.amazon.ae", "amzn_device_ae");
        map.put("www.amazon.se", "amzn_device_se");
        map.put("www.amazon.pl", "amzn_device_pl");
        map.put("www.amazon.com.co", "amzn_device_co");
        map.put("www.amazon.cl", "amzn_device_cl");
        map.put("www.amazon.com.ng", "amzn_device_ng");
        map.put("www.amazon.co.za", "amzn_device_za");
        map.put("www.amazon.com.be", "amzn_device_be");
        map.put("www.amazon.ie", "amzn_device_ie");
        map.put("www.amazon.co.th", "amzn_device_th");
        map.put("www.amazon.co.id", "amzn_device_id");
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getAmazonCNDomain() {
        return ".amazon.cn";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getAmazonJPDomain() {
        return ".amazon.co.jp";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getAmazonUKDomain() {
        return ".amazon.co.uk";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getAmazonUSDomain() {
        return ".amazon.com";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getAuthPortalHostFromBundle(Bundle bundle) {
        return getClientPassedAuthPortalHost(bundle);
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getAuthPortalHostFromPartialDomain(String str) {
        if (TextUtils.isEmpty(str)) {
            o7.b("ProdUtils");
            return "www.amazon.com";
        }
        if (str.startsWith(InstructionFileId.DOT)) {
            return "www".concat(str);
        }
        if (str.startsWith("amazon.")) {
            return "www.".concat(str);
        }
        if (str.startsWith("www")) {
            return str;
        }
        throw new RuntimeException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Input was non-empty and doesn't look like a valid partial domain in production: ", str, ". If you were attempting to hit devo or pre-prod, please try following the steps to switch again."));
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final int getAuthPortalPort() {
        return 443;
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getCompleteAuthPortalEndpoint(Bundle bundle) {
        return getAuthPortalHost(bundle);
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final EnvironmentUtils.Environment getCurrentEnvironment() {
        return EnvironmentUtils.Environment.prod;
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getDCAHost() {
        return "dcape-na.amazon.com";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getDefaultAmazonDomain() {
        return "www.amazon.com";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getDomainWithoutWWW(String str) {
        if (str.startsWith("www.")) {
            return str.substring(3);
        }
        return !str.startsWith(InstructionFileId.DOT) ? InstructionFileId.DOT.concat(str) : str;
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getFIRSHost() {
        return "firs-ta-g7g.amazon.com";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getPVTinyURLPatternString() {
        return "(https:\\/\\/|http:\\/\\/)?(z\\.cn|amzn\\.asia|a\\.co|amzn\\.co|amzn\\.eu)\\/\\S*#verify";
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final String getPandaHost(String str) {
        if (TextUtils.isEmpty(str)) {
            o7.b("ProdUtils");
            return "api.amazon.com";
        }
        if (str.startsWith(InstructionFileId.DOT)) {
            return ScanConstantsKt.CAMERA_API_PROPERTY.concat(str);
        }
        if (str.startsWith("amazon.")) {
            return "api.".concat(str);
        }
        if (str.startsWith("api.")) {
            return str;
        }
        if (!str.startsWith("www")) {
            throw new RuntimeException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Input was non-empty and doesn't look like a valid partial domain in production: ", str, ". If you were attempting to hit devo or pre-prod, please try following the steps to switch again."));
        }
        return ScanConstantsKt.CAMERA_API_PROPERTY + str.substring(3);
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final int getPandaPort() {
        return 443;
    }

    @Override // com.amazon.identity.auth.device.env.EnvironmentUtils
    public final boolean startWithPandaPrefix(String str) {
        return str.matches("api.amazon.*");
    }
}
