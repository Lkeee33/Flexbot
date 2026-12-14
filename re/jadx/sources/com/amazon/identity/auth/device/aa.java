package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class aa extends v7 {

    /* JADX INFO: compiled from: DCP */
    public static class a extends v7.a<aa> {
        @Override // com.amazon.identity.auth.device.v7.a
        public final v7 c() {
            String str = this.f2891a;
            String str2 = this.f2892b;
            String str3 = this.f2893c;
            String str4 = this.f2894d;
            String str5 = this.f2895e;
            String str6 = this.f2896f;
            Long l2 = this.f2897g;
            Double d2 = this.f2898h;
            Boolean bool = this.f2899i;
            String str7 = this.f2900j;
            StringBuilder sb = this.f2901k;
            return new aa(str, str2, str3, str4, str5, str6, l2, d2, bool, str7, sb == null ? "" : sb.toString(), 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private aa(String str, String str2, String str3, String str4, String str5, String str6, Long l2, Double d2, Boolean bool, String str7, String str8) {
        super(str, str2, str3, str4, str5, str6, l2, d2, bool, str7, str8);
        int i2 = q7.f2263f;
    }

    public /* synthetic */ aa(String str, String str2, String str3, String str4, String str5, String str6, Long l2, Double d2, Boolean bool, String str7, String str8, int i2) {
        this(str, str2, str3, str4, str5, str6, l2, d2, bool, str7, str8);
    }

    @Override // com.amazon.identity.auth.device.v7
    public final void e() {
        toString();
        o7.b("PlatformLoggingMetricEvent");
    }
}
