package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants;

import com.amazon.rabbit.android.amxl.onroad.R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WasteFormSelectionOption.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionResource;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionOption;", "selectionRes", "", "<init>", "(I)V", "getSelectionRes", "()I", "Companion", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WasteFormSelectionResource extends WasteFormSelectionOption {
    private final int selectionRes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final WasteFormSelectionResource OTHER = new WasteFormSelectionResource(R.string.e_waste_selection_other);
    private static final WasteFormSelectionResource YES = new WasteFormSelectionResource(R.string.e_waste_selection_yes);
    private static final WasteFormSelectionResource NO = new WasteFormSelectionResource(R.string.e_waste_selection_no);
    private static final WasteFormSelectionResource ADDRESS_TYPE_RESIDENTIAL = new WasteFormSelectionResource(R.string.e_waste_selection_address_type_residential);
    private static final WasteFormSelectionResource ADDRESS_TYPE_COMMERCIAL = new WasteFormSelectionResource(R.string.e_waste_selection_address_type_commercial);
    private static final WasteFormSelectionResource CUSTOMER_WASTE_RELATION_TYPE_PRODUCER = new WasteFormSelectionResource(R.string.e_waste_selection_waste_relation_producer);
    private static final WasteFormSelectionResource CUSTOMER_WASTE_RELATION_TYPE_IMPORTER = new WasteFormSelectionResource(R.string.e_waste_selection_waste_relation_importer);
    private static final WasteFormSelectionResource CUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY = new WasteFormSelectionResource(R.string.e_waste_selection_waste_relation_local_authority);
    private static final WasteFormSelectionResource CUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER = new WasteFormSelectionResource(R.string.e_waste_selection_waste_relation_permit_holder);
    private static final WasteFormSelectionResource WASTE_CONTAINMENT_TYPE_LOOSE = new WasteFormSelectionResource(R.string.e_waste_selection_waste_containment_type_loose);
    private static final WasteFormSelectionResource WASTE_CONTAINMENT_TYPE_SACKS = new WasteFormSelectionResource(R.string.e_waste_selection_waste_containment_type_sacks);
    private static final WasteFormSelectionResource WASTE_CONTAINMENT_TYPE_SKIP = new WasteFormSelectionResource(R.string.e_waste_selection_waste_containment_type_skip);
    private static final WasteFormSelectionResource WASTE_CONTAINMENT_TYPE_DRUM = new WasteFormSelectionResource(R.string.e_waste_selection_waste_containment_type_drum);
    private static final WasteFormSelectionResource WASTE_TRANSPORT_TYPE_ROAD = new WasteFormSelectionResource(R.string.e_waste_selection_waste_transport_type_road);
    private static final WasteFormSelectionResource WASTE_TRANSPORT_TYPE_RAIL = new WasteFormSelectionResource(R.string.e_waste_selection_waste_transport_type_rail);
    private static final WasteFormSelectionResource WASTE_TRANSPORT_TYPE_WATERWAY = new WasteFormSelectionResource(R.string.e_waste_selection_waste_transport_type_waterway);
    private static final WasteFormSelectionResource WASTE_TRANSPORT_TYPE_AIR = new WasteFormSelectionResource(R.string.e_waste_selection_waste_transport_type_air);
    private static final WasteFormSelectionResource WASTE_TRANSPORT_TYPE_COMBINED = new WasteFormSelectionResource(R.string.e_waste_selection_waste_transport_type_combined);

    /* JADX INFO: compiled from: WasteFormSelectionOption.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b7\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b \u0010\bR\u001c\u0010!\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b#\u0010\bR\u001c\u0010$\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0003\u001a\u0004\b&\u0010\bR\u001c\u0010'\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0003\u001a\u0004\b)\u0010\bR\u001c\u0010*\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010\bR\u001c\u0010-\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u0003\u001a\u0004\b/\u0010\bR\u001c\u00100\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\u0003\u001a\u0004\b2\u0010\bR\u001c\u00103\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\u0003\u001a\u0004\b5\u0010\bR\u001c\u00106\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\u0003\u001a\u0004\b8\u0010\bR\u001c\u00109\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b:\u0010\u0003\u001a\u0004\b;\u0010\b¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionResource$Companion;", "", "<init>", "()V", "OTHER", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionResource;", "getOTHER$annotations", "getOTHER", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionResource;", "YES", "getYES$annotations", "getYES", "NO", "getNO$annotations", "getNO", "ADDRESS_TYPE_RESIDENTIAL", "getADDRESS_TYPE_RESIDENTIAL$annotations", "getADDRESS_TYPE_RESIDENTIAL", "ADDRESS_TYPE_COMMERCIAL", "getADDRESS_TYPE_COMMERCIAL$annotations", "getADDRESS_TYPE_COMMERCIAL", "CUSTOMER_WASTE_RELATION_TYPE_PRODUCER", "getCUSTOMER_WASTE_RELATION_TYPE_PRODUCER$annotations", "getCUSTOMER_WASTE_RELATION_TYPE_PRODUCER", "CUSTOMER_WASTE_RELATION_TYPE_IMPORTER", "getCUSTOMER_WASTE_RELATION_TYPE_IMPORTER$annotations", "getCUSTOMER_WASTE_RELATION_TYPE_IMPORTER", "CUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY", "getCUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY$annotations", "getCUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY", "CUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER", "getCUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER$annotations", "getCUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER", "WASTE_CONTAINMENT_TYPE_LOOSE", "getWASTE_CONTAINMENT_TYPE_LOOSE$annotations", "getWASTE_CONTAINMENT_TYPE_LOOSE", "WASTE_CONTAINMENT_TYPE_SACKS", "getWASTE_CONTAINMENT_TYPE_SACKS$annotations", "getWASTE_CONTAINMENT_TYPE_SACKS", "WASTE_CONTAINMENT_TYPE_SKIP", "getWASTE_CONTAINMENT_TYPE_SKIP$annotations", "getWASTE_CONTAINMENT_TYPE_SKIP", "WASTE_CONTAINMENT_TYPE_DRUM", "getWASTE_CONTAINMENT_TYPE_DRUM$annotations", "getWASTE_CONTAINMENT_TYPE_DRUM", "WASTE_TRANSPORT_TYPE_ROAD", "getWASTE_TRANSPORT_TYPE_ROAD$annotations", "getWASTE_TRANSPORT_TYPE_ROAD", "WASTE_TRANSPORT_TYPE_RAIL", "getWASTE_TRANSPORT_TYPE_RAIL$annotations", "getWASTE_TRANSPORT_TYPE_RAIL", "WASTE_TRANSPORT_TYPE_WATERWAY", "getWASTE_TRANSPORT_TYPE_WATERWAY$annotations", "getWASTE_TRANSPORT_TYPE_WATERWAY", "WASTE_TRANSPORT_TYPE_AIR", "getWASTE_TRANSPORT_TYPE_AIR$annotations", "getWASTE_TRANSPORT_TYPE_AIR", "WASTE_TRANSPORT_TYPE_COMBINED", "getWASTE_TRANSPORT_TYPE_COMBINED$annotations", "getWASTE_TRANSPORT_TYPE_COMBINED", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getADDRESS_TYPE_COMMERCIAL$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADDRESS_TYPE_RESIDENTIAL$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getCUSTOMER_WASTE_RELATION_TYPE_IMPORTER$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getCUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getCUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getCUSTOMER_WASTE_RELATION_TYPE_PRODUCER$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNO$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getOTHER$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_CONTAINMENT_TYPE_DRUM$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_CONTAINMENT_TYPE_LOOSE$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_CONTAINMENT_TYPE_SACKS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_CONTAINMENT_TYPE_SKIP$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_TRANSPORT_TYPE_AIR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_TRANSPORT_TYPE_COMBINED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_TRANSPORT_TYPE_RAIL$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_TRANSPORT_TYPE_ROAD$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getWASTE_TRANSPORT_TYPE_WATERWAY$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getYES$annotations() {
        }

        public final WasteFormSelectionResource getADDRESS_TYPE_COMMERCIAL() {
            return WasteFormSelectionResource.ADDRESS_TYPE_COMMERCIAL;
        }

        public final WasteFormSelectionResource getADDRESS_TYPE_RESIDENTIAL() {
            return WasteFormSelectionResource.ADDRESS_TYPE_RESIDENTIAL;
        }

        public final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_IMPORTER() {
            return WasteFormSelectionResource.CUSTOMER_WASTE_RELATION_TYPE_IMPORTER;
        }

        public final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY() {
            return WasteFormSelectionResource.CUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY;
        }

        public final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER() {
            return WasteFormSelectionResource.CUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER;
        }

        public final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_PRODUCER() {
            return WasteFormSelectionResource.CUSTOMER_WASTE_RELATION_TYPE_PRODUCER;
        }

        public final WasteFormSelectionResource getNO() {
            return WasteFormSelectionResource.NO;
        }

        public final WasteFormSelectionResource getOTHER() {
            return WasteFormSelectionResource.OTHER;
        }

        public final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_DRUM() {
            return WasteFormSelectionResource.WASTE_CONTAINMENT_TYPE_DRUM;
        }

        public final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_LOOSE() {
            return WasteFormSelectionResource.WASTE_CONTAINMENT_TYPE_LOOSE;
        }

        public final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_SACKS() {
            return WasteFormSelectionResource.WASTE_CONTAINMENT_TYPE_SACKS;
        }

        public final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_SKIP() {
            return WasteFormSelectionResource.WASTE_CONTAINMENT_TYPE_SKIP;
        }

        public final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_AIR() {
            return WasteFormSelectionResource.WASTE_TRANSPORT_TYPE_AIR;
        }

        public final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_COMBINED() {
            return WasteFormSelectionResource.WASTE_TRANSPORT_TYPE_COMBINED;
        }

        public final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_RAIL() {
            return WasteFormSelectionResource.WASTE_TRANSPORT_TYPE_RAIL;
        }

        public final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_ROAD() {
            return WasteFormSelectionResource.WASTE_TRANSPORT_TYPE_ROAD;
        }

        public final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_WATERWAY() {
            return WasteFormSelectionResource.WASTE_TRANSPORT_TYPE_WATERWAY;
        }

        public final WasteFormSelectionResource getYES() {
            return WasteFormSelectionResource.YES;
        }
    }

    public WasteFormSelectionResource(int i2) {
        super(null);
        this.selectionRes = i2;
    }

    public static final WasteFormSelectionResource getADDRESS_TYPE_COMMERCIAL() {
        return INSTANCE.getADDRESS_TYPE_COMMERCIAL();
    }

    public static final WasteFormSelectionResource getADDRESS_TYPE_RESIDENTIAL() {
        return INSTANCE.getADDRESS_TYPE_RESIDENTIAL();
    }

    public static final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_IMPORTER() {
        return INSTANCE.getCUSTOMER_WASTE_RELATION_TYPE_IMPORTER();
    }

    public static final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY() {
        return INSTANCE.getCUSTOMER_WASTE_RELATION_TYPE_LOCAL_AUTHORITY();
    }

    public static final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER() {
        return INSTANCE.getCUSTOMER_WASTE_RELATION_TYPE_PERMIT_HOLDER();
    }

    public static final WasteFormSelectionResource getCUSTOMER_WASTE_RELATION_TYPE_PRODUCER() {
        return INSTANCE.getCUSTOMER_WASTE_RELATION_TYPE_PRODUCER();
    }

    public static final WasteFormSelectionResource getNO() {
        return INSTANCE.getNO();
    }

    public static final WasteFormSelectionResource getOTHER() {
        return INSTANCE.getOTHER();
    }

    public static final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_DRUM() {
        return INSTANCE.getWASTE_CONTAINMENT_TYPE_DRUM();
    }

    public static final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_LOOSE() {
        return INSTANCE.getWASTE_CONTAINMENT_TYPE_LOOSE();
    }

    public static final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_SACKS() {
        return INSTANCE.getWASTE_CONTAINMENT_TYPE_SACKS();
    }

    public static final WasteFormSelectionResource getWASTE_CONTAINMENT_TYPE_SKIP() {
        return INSTANCE.getWASTE_CONTAINMENT_TYPE_SKIP();
    }

    public static final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_AIR() {
        return INSTANCE.getWASTE_TRANSPORT_TYPE_AIR();
    }

    public static final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_COMBINED() {
        return INSTANCE.getWASTE_TRANSPORT_TYPE_COMBINED();
    }

    public static final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_RAIL() {
        return INSTANCE.getWASTE_TRANSPORT_TYPE_RAIL();
    }

    public static final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_ROAD() {
        return INSTANCE.getWASTE_TRANSPORT_TYPE_ROAD();
    }

    public static final WasteFormSelectionResource getWASTE_TRANSPORT_TYPE_WATERWAY() {
        return INSTANCE.getWASTE_TRANSPORT_TYPE_WATERWAY();
    }

    public static final WasteFormSelectionResource getYES() {
        return INSTANCE.getYES();
    }

    public final int getSelectionRes() {
        return this.selectionRes;
    }
}
