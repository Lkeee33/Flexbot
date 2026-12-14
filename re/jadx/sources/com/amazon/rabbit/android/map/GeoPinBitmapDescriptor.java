package com.amazon.rabbit.android.map;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CURRENT_BITMAP_SCHEDULED_SELECTED' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MapModels.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b:\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<¨\u0006="}, d2 = {"Lcom/amazon/rabbit/android/map/GeoPinBitmapDescriptor;", "", "isCurrent", "", "isSelected", "isScheduled", "isScheduledHighlighted", "isReattemptable", "isRevampEnabled", "isMlsStop", "<init>", "(Ljava/lang/String;IZZZZZZZ)V", "()Z", "CURRENT_BITMAP_SCHEDULED_SELECTED", "CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED", "CURRENT_BITMAP_SCHEDULED_UNSELECTED", "CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED", "CURRENT_BITMAP_SELECTED", "CURRENT_BITMAP_UNSELECTED", "UPCOMING_BITMAP_SCHEDULED_SELECTED", "UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED", "UPCOMING_BITMAP_SCHEDULED_UNSELECTED", "UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED", "UPCOMING_BITMAP_SELECTED", "UPCOMING_BITMAP_UNSELECTED", "COMPLETED_BITMAP_REATTEMPTABLE_SELECTED", "COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED", "CURRENT_BITMAP_REATTEMPTABLE_SELECTED", "CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED", "CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP", "CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP", "CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP", "CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP", "CURRENT_BITMAP_SELECTED_REVAMP", "CURRENT_BITMAP_UNSELECTED_REVAMP", "UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP", "UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP", "UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP", "UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP", "UPCOMING_BITMAP_SELECTED_REVAMP", "UPCOMING_BITMAP_UNSELECTED_REVAMP", "COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP", "COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP", "CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP", "CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP", "CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS", "CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS", "CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS", "CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS", "CURRENT_BITMAP_SELECTED_REVAMP_MLS", "CURRENT_BITMAP_UNSELECTED_REVAMP_MLS", "UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS", "UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS", "UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS", "UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS", "UPCOMING_BITMAP_SELECTED_REVAMP_MLS", "UPCOMING_BITMAP_UNSELECTED_REVAMP_MLS", "COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS", "COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS", "CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS", "CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoPinBitmapDescriptor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GeoPinBitmapDescriptor[] $VALUES;
    public static final GeoPinBitmapDescriptor COMPLETED_BITMAP_REATTEMPTABLE_SELECTED;
    public static final GeoPinBitmapDescriptor COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED;
    public static final GeoPinBitmapDescriptor COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_REATTEMPTABLE_SELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_SELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_UNSELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_UNSELECTED;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor CURRENT_BITMAP_UNSELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_SELECTED;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_UNSELECTED;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SELECTED;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_SELECTED_REVAMP_MLS;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_UNSELECTED;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_UNSELECTED_REVAMP;
    public static final GeoPinBitmapDescriptor UPCOMING_BITMAP_UNSELECTED_REVAMP_MLS;
    private final boolean isCurrent;
    private final boolean isMlsStop;
    private final boolean isReattemptable;
    private final boolean isRevampEnabled;
    private final boolean isScheduled;
    private final boolean isScheduledHighlighted;
    private final boolean isSelected;

    private static final /* synthetic */ GeoPinBitmapDescriptor[] $values() {
        return new GeoPinBitmapDescriptor[]{CURRENT_BITMAP_SCHEDULED_SELECTED, CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED, CURRENT_BITMAP_SCHEDULED_UNSELECTED, CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED, CURRENT_BITMAP_SELECTED, CURRENT_BITMAP_UNSELECTED, UPCOMING_BITMAP_SCHEDULED_SELECTED, UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED, UPCOMING_BITMAP_SCHEDULED_UNSELECTED, UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED, UPCOMING_BITMAP_SELECTED, UPCOMING_BITMAP_UNSELECTED, COMPLETED_BITMAP_REATTEMPTABLE_SELECTED, COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED, CURRENT_BITMAP_REATTEMPTABLE_SELECTED, CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED, CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP, CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP, CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP, CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP, CURRENT_BITMAP_SELECTED_REVAMP, CURRENT_BITMAP_UNSELECTED_REVAMP, UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP, UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP, UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP, UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP, UPCOMING_BITMAP_SELECTED_REVAMP, UPCOMING_BITMAP_UNSELECTED_REVAMP, COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP, COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP, CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP, CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP, CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS, CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS, CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS, CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS, CURRENT_BITMAP_SELECTED_REVAMP_MLS, CURRENT_BITMAP_UNSELECTED_REVAMP_MLS, UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS, UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS, UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS, UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS, UPCOMING_BITMAP_SELECTED_REVAMP_MLS, UPCOMING_BITMAP_UNSELECTED_REVAMP_MLS, COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS, COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS, CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS, CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS};
    }

    static {
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = false;
        boolean z5 = false;
        CURRENT_BITMAP_SCHEDULED_SELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_SELECTED", 0, true, z2, z3, false, false, z4, z5, 112, null);
        boolean z6 = true;
        boolean z7 = false;
        char c2 = 1 == true ? 1 : 0;
        CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED", c2, z2, z3, true, z6, z4, z5, z7, 112, null);
        boolean z8 = false;
        CURRENT_BITMAP_SCHEDULED_UNSELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_UNSELECTED", 2, z3, false, z6, z4, z5, z7, z8, 112, null);
        boolean z9 = true;
        boolean z10 = false;
        CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED", 3, true, false, z9, true, z7, z8, z10, 112, null);
        boolean z11 = false;
        boolean z12 = false;
        CURRENT_BITMAP_SELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SELECTED", 4, true, z9, z11, z7, z8, z10, z12, 112, null);
        boolean z13 = false;
        CURRENT_BITMAP_UNSELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_UNSELECTED", 5, z9, z11, z7, z8, z10, z12, z13, 112, null);
        boolean z14 = true;
        boolean z15 = false;
        UPCOMING_BITMAP_SCHEDULED_SELECTED = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_SELECTED", 6, z11, true, z14, z10, z12, z13, z15, 112, null);
        boolean z16 = true;
        boolean z17 = false;
        UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED", 7, false, z14, true, z16, z13, z15, z17, 112, null);
        boolean z18 = false;
        boolean z19 = false;
        UPCOMING_BITMAP_SCHEDULED_UNSELECTED = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_UNSELECTED", 8, false, z18, z16, z13, z15, z17, z19, 112, null);
        boolean z20 = false;
        boolean z21 = true;
        boolean z22 = false;
        UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED", 9, z18, z20, z21, true, z17, z19, z22, 112, null);
        boolean z23 = false;
        boolean z24 = false;
        UPCOMING_BITMAP_SELECTED = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SELECTED", 10, z20, z21, z23, z17, z19, z22, z24, 112, null);
        boolean z25 = false;
        UPCOMING_BITMAP_UNSELECTED = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_UNSELECTED", 11, false, z23, z17, z19, z22, z24, z25, 112, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        COMPLETED_BITMAP_REATTEMPTABLE_SELECTED = new GeoPinBitmapDescriptor("COMPLETED_BITMAP_REATTEMPTABLE_SELECTED", 12, z23, true, z19, z22, true, z25, false, 96, defaultConstructorMarker);
        boolean z26 = false;
        boolean z27 = false;
        COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED = new GeoPinBitmapDescriptor("COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED", 13, false, false, false, z26, true, false, z27, 96, null);
        boolean z28 = true;
        boolean z29 = false;
        boolean z30 = false;
        CURRENT_BITMAP_REATTEMPTABLE_SELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_REATTEMPTABLE_SELECTED", 14, true, z28, z26, z29, true, z27, z30, 96, null);
        CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED = new GeoPinBitmapDescriptor("CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED", 15, z28, z26, z29, false, true, z30, false, 96, null);
        boolean z31 = true;
        boolean z32 = true;
        CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP", 16, true, z31, z32, false, z30, true, false, 80, null);
        boolean z33 = true;
        boolean z34 = false;
        CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP", 17, z31, z32, true, z33, z34, true, false, 80, null);
        CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP", 18, z32, false, z33, z34, false, true, false, 80, null);
        boolean z35 = true;
        boolean z36 = false;
        CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP", 19, true, false, z35, true, z36, true, false, 80, null);
        boolean z37 = false;
        boolean z38 = false;
        CURRENT_BITMAP_SELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SELECTED_REVAMP", 20, true, z35, z37, z36, z38, true, false, 80, null);
        boolean z39 = false;
        CURRENT_BITMAP_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_UNSELECTED_REVAMP", 21, z35, z37, z36, z38, z39, true, false, 80, null);
        boolean z40 = true;
        UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP", 22, z37, true, z40, z39, false, true, false, 80, null);
        boolean z41 = true;
        boolean z42 = false;
        UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP", 23, false, z40, true, z41, z42, true, false, 80, null);
        boolean z43 = false;
        UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP", 24, false, z43, z41, z42, false, true, false, 80, null);
        UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP", 25, z43, false, true, true, false, true, false, 80, defaultConstructorMarker);
        boolean z44 = false;
        boolean z45 = false;
        boolean z46 = false;
        UPCOMING_BITMAP_SELECTED_REVAMP = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SELECTED_REVAMP", 26, false, true, z44, z45, z46, true, false, 80, null);
        boolean z47 = false;
        boolean z48 = true;
        UPCOMING_BITMAP_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_UNSELECTED_REVAMP", 27, false, z44, z45, z46, z47, z48, false, 80, null);
        boolean z49 = true;
        COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP = new GeoPinBitmapDescriptor("COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP", 28, z44, true, z46, z47, z48, z49, false, 64, null);
        boolean z50 = false;
        boolean z51 = true;
        COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP", 29, false, z46, z47, z50, z49, z51, false, 64, null);
        boolean z52 = true;
        boolean z53 = false;
        boolean z54 = true;
        CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP", 30, true, z52, z50, z53, z51, z54, false, 64, null);
        CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP = new GeoPinBitmapDescriptor("CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP", 31, z52, z50, z53, false, z54, true, false, 64, null);
        boolean z55 = true;
        boolean z56 = true;
        boolean z57 = true;
        CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS", 32, true, z55, z56, false, false, true, z57, 16, null);
        boolean z58 = true;
        boolean z59 = false;
        boolean z60 = true;
        CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS", 33, z55, z56, true, z58, z59, z57, z60, 16, null);
        boolean z61 = true;
        CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS", 34, z56, false, z58, z59, false, z60, z61, 16, null);
        boolean z62 = true;
        boolean z63 = false;
        boolean z64 = true;
        CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS", 35, true, false, z62, true, z63, z61, z64, 16, null);
        boolean z65 = false;
        boolean z66 = false;
        boolean z67 = true;
        CURRENT_BITMAP_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_SELECTED_REVAMP_MLS", 36, true, z62, z65, z63, z66, z64, z67, 16, null);
        boolean z68 = false;
        boolean z69 = true;
        CURRENT_BITMAP_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_UNSELECTED_REVAMP_MLS", 37, z62, z65, z63, z66, z68, z67, z69, 16, null);
        UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS", 38, z65, true, true, z68, false, z69, true, 16, defaultConstructorMarker);
        boolean z70 = true;
        boolean z71 = false;
        boolean z72 = true;
        UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS", 39, false, true, true, z70, z71, true, z72, 16, null);
        boolean z73 = false;
        boolean z74 = true;
        UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS", 40, false, z73, z70, z71, false, z72, z74, 16, null);
        boolean z75 = false;
        boolean z76 = true;
        boolean z77 = false;
        boolean z78 = true;
        UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS", 41, z73, z75, z76, true, z77, z74, z78, 16, null);
        boolean z79 = false;
        boolean z80 = false;
        boolean z81 = true;
        UPCOMING_BITMAP_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_SELECTED_REVAMP_MLS", 42, z75, z76, z79, z77, z80, z78, z81, 16, null);
        UPCOMING_BITMAP_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("UPCOMING_BITMAP_UNSELECTED_REVAMP_MLS", 43, false, z79, z77, z80, false, z81, true, 16, null);
        COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS", 44, false, true, false, false, true, true, true);
        COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS", 45, false, false, false, false, true, true, true);
        CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS", 46, true, true, false, false, true, true, true);
        CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS = new GeoPinBitmapDescriptor("CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS", 47, true, false, false, false, true, true, true);
        GeoPinBitmapDescriptor[] geoPinBitmapDescriptorArr$values = $values();
        $VALUES = geoPinBitmapDescriptorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(geoPinBitmapDescriptorArr$values);
    }

    private GeoPinBitmapDescriptor(String str, int i2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        super(str, i2);
        this.isCurrent = z2;
        this.isSelected = z3;
        this.isScheduled = z4;
        this.isScheduledHighlighted = z5;
        this.isReattemptable = z6;
        this.isRevampEnabled = z7;
        this.isMlsStop = z8;
    }

    public /* synthetic */ GeoPinBitmapDescriptor(String str, int i2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, z2, z3, z4, z5, (i3 & 16) != 0 ? false : z6, (i3 & 32) != 0 ? false : z7, (i3 & 64) != 0 ? false : z8);
    }

    public static EnumEntries<GeoPinBitmapDescriptor> getEntries() {
        return $ENTRIES;
    }

    public static GeoPinBitmapDescriptor valueOf(String str) {
        return (GeoPinBitmapDescriptor) Enum.valueOf(GeoPinBitmapDescriptor.class, str);
    }

    public static GeoPinBitmapDescriptor[] values() {
        return (GeoPinBitmapDescriptor[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: isCurrent, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    /* JADX INFO: renamed from: isMlsStop, reason: from getter */
    public final boolean getIsMlsStop() {
        return this.isMlsStop;
    }

    /* JADX INFO: renamed from: isReattemptable, reason: from getter */
    public final boolean getIsReattemptable() {
        return this.isReattemptable;
    }

    /* JADX INFO: renamed from: isRevampEnabled, reason: from getter */
    public final boolean getIsRevampEnabled() {
        return this.isRevampEnabled;
    }

    /* JADX INFO: renamed from: isScheduled, reason: from getter */
    public final boolean getIsScheduled() {
        return this.isScheduled;
    }

    /* JADX INFO: renamed from: isScheduledHighlighted, reason: from getter */
    public final boolean getIsScheduledHighlighted() {
        return this.isScheduledHighlighted;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }
}
