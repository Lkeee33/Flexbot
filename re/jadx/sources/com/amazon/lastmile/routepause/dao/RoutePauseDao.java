package com.amazon.lastmile.routepause.dao;

import com.amazon.lastmile.routepause.models.RoutePauseEnforcement;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RoutePauseDao.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/routepause/dao/RoutePauseDao;", "", "getEnforcements", "", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "upsertEnforcements", "", "enforcements", "route-pause-business-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RoutePauseDao {
    List<RoutePauseEnforcement> getEnforcements();

    void upsertEnforcements(List<RoutePauseEnforcement> enforcements);
}
