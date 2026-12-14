package com.amazon.bunny.datamodels.peripherals;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.bunny.datamodels.peripherals.-CertificatesOuterClassBuilders, reason: invalid class name */
/* JADX INFO: compiled from: CertificatesOuterClassBuilders.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;", "Lkotlin/Function1;", "Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates$Builder;", "", "block", "copy", "(Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;", "other", "plus", "(Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;)Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;", "orDefault", "(Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;)Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;", "Certificates", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/bunny/datamodels/peripherals/CertificatesOuterClass$Certificates;", "BunnyDataModelsAndroid"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CertificatesOuterClassBuilders {
    public static final CertificatesOuterClass.Certificates Certificates(Function1<? super CertificatesOuterClass.Certificates.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        CertificatesOuterClass.Certificates.Builder builderNewBuilder = CertificatesOuterClass.Certificates.newBuilder();
        block.invoke(builderNewBuilder);
        CertificatesOuterClass.Certificates certificatesBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(certificatesBuild, "newBuilder().apply(block).build()");
        return certificatesBuild;
    }

    public static final CertificatesOuterClass.Certificates copy(CertificatesOuterClass.Certificates certificates, Function1<? super CertificatesOuterClass.Certificates.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(certificates, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        CertificatesOuterClass.Certificates.Builder builder = certificates.toBuilder();
        block.invoke(builder);
        CertificatesOuterClass.Certificates certificatesBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(certificatesBuild, "this.toBuilder().apply(block).build()");
        return certificatesBuild;
    }

    public static final CertificatesOuterClass.Certificates orDefault(CertificatesOuterClass.Certificates certificates) {
        if (certificates != null) {
            return certificates;
        }
        CertificatesOuterClass.Certificates defaultInstance = CertificatesOuterClass.Certificates.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance()");
        return defaultInstance;
    }

    public static final CertificatesOuterClass.Certificates plus(CertificatesOuterClass.Certificates certificates, CertificatesOuterClass.Certificates other) {
        Intrinsics.checkNotNullParameter(certificates, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        CertificatesOuterClass.Certificates certificatesBuild = certificates.toBuilder().mergeFrom(other).build();
        Intrinsics.checkNotNullExpressionValue(certificatesBuild, "this.toBuilder().mergeFrom(other).build()");
        return certificatesBuild;
    }
}
