package o0.h.a.b.f.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import o0.b.a.a.a;
import o0.g.a.a.c;
import o0.h.a.b.e.e.a1;
import o0.h.a.b.e.e.b8;
import o0.h.a.b.e.e.e1;
import o0.h.a.b.e.e.l0;
import o0.h.a.b.e.e.o0;
import o0.h.a.b.e.e.x9;

public final class e extends i9 {
    public static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};
    public static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public final f d = new f(this, this.a.a, "google_app_measurement.db");
    public final e9 e = new e9(this.a.n);

    public e(k9 k9Var) {
        super(k9Var);
    }

    public static void G(ContentValues contentValues, String str, Object obj) {
        c.e(str);
        Objects.requireNonNull(obj, "null reference");
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put(str, (Double) obj);
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    public final Object A(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            j().f.a("Loaded invalid null value from database");
            return null;
        } else if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        } else {
            if (type == 2) {
                return Double.valueOf(cursor.getDouble(i2));
            }
            if (type == 3) {
                return cursor.getString(i2);
            }
            if (type != 4) {
                j().f.b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                return null;
            }
            j().f.a("Loaded invalid blob type value, ignoring it");
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String B(long r5) {
        /*
            r4 = this;
            r4.b()
            r4.m()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.t()     // Catch:{ SQLiteException -> 0x003c, all -> 0x003a }
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch:{ SQLiteException -> 0x003c, all -> 0x003a }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ SQLiteException -> 0x003c, all -> 0x003a }
            r6 = 0
            r3[r6] = r5     // Catch:{ SQLiteException -> 0x003c, all -> 0x003a }
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch:{ SQLiteException -> 0x003c, all -> 0x003a }
            boolean r1 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0038 }
            if (r1 != 0) goto L_0x0030
            o0.h.a.b.f.b.w3 r6 = r4.j()     // Catch:{ SQLiteException -> 0x0038 }
            o0.h.a.b.f.b.y3 r6 = r6.n     // Catch:{ SQLiteException -> 0x0038 }
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.a(r1)     // Catch:{ SQLiteException -> 0x0038 }
            r5.close()
            return r0
        L_0x0030:
            java.lang.String r6 = r5.getString(r6)
            r5.close()
            return r6
        L_0x0038:
            r6 = move-exception
            goto L_0x003e
        L_0x003a:
            r6 = move-exception
            goto L_0x0051
        L_0x003c:
            r6 = move-exception
            r5 = r0
        L_0x003e:
            o0.h.a.b.f.b.w3 r1 = r4.j()     // Catch:{ all -> 0x004f }
            o0.h.a.b.f.b.y3 r1 = r1.f     // Catch:{ all -> 0x004f }
            java.lang.String r2 = "Error selecting expired configs"
            r1.b(r2, r6)     // Catch:{ all -> 0x004f }
            if (r5 == 0) goto L_0x004e
            r5.close()
        L_0x004e:
            return r0
        L_0x004f:
            r6 = move-exception
            r0 = r5
        L_0x0051:
            if (r0 == 0) goto L_0x0056
            r0.close()
        L_0x0056:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.B(long):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<o0.h.a.b.f.b.t9> C(java.lang.String r14) {
        /*
        // Method dump skipped, instructions count: 185
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.C(java.lang.String):java.util.List");
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00cc A[LOOP:0: B:16:0x0052->B:39:0x00cc, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ce A[EDGE_INSN: B:52:0x00ce->B:40:0x00ce ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<android.util.Pair<o0.h.a.b.e.e.e1, java.lang.Long>> D(java.lang.String r13, int r14, int r15) {
        /*
        // Method dump skipped, instructions count: 244
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.D(java.lang.String, int, int):java.util.List");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00e8, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ea, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00eb, code lost:
        r4 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x010f, code lost:
        r0 = java.util.Collections.emptyList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0113, code lost:
        if (r12 != null) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0115, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0118, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x011b, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0123, code lost:
        r10.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e8 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:1:0x0013] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0103 A[Catch:{ all -> 0x011f }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0123  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<o0.h.a.b.f.b.t9> E(java.lang.String r22, java.lang.String r23, java.lang.String r24) {
        /*
        // Method dump skipped, instructions count: 295
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.E(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final List<fa> F(String str, String[] strArr) {
        b();
        m();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = t().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
            if (!cursor.moveToFirst()) {
                cursor.close();
                return arrayList;
            }
            while (true) {
                if (arrayList.size() < 1000) {
                    boolean z = false;
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    String string3 = cursor.getString(2);
                    Object A = A(cursor, 3);
                    if (cursor.getInt(4) != 0) {
                        z = true;
                    }
                    String string4 = cursor.getString(5);
                    long j2 = cursor.getLong(6);
                    o9 p = p();
                    byte[] blob = cursor.getBlob(7);
                    Parcelable.Creator<n> creator = n.CREATOR;
                    long j3 = cursor.getLong(8);
                    arrayList.add(new fa(string, string2, new r9(string3, cursor.getLong(10), A, string2), j3, z, string4, (n) p.u(blob, creator), j2, (n) p().u(cursor.getBlob(9), creator), cursor.getLong(11), (n) p().u(cursor.getBlob(12), creator)));
                    if (!cursor.moveToNext()) {
                        break;
                    }
                } else {
                    j().f.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                    break;
                }
            }
            cursor.close();
            return arrayList;
        } catch (SQLiteException e2) {
            j().f.b("Error querying conditional user property value", e2);
            List<fa> emptyList = Collections.emptyList();
            if (cursor != null) {
                cursor.close();
            }
            return emptyList;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void H(j jVar) {
        Objects.requireNonNull(jVar, "null reference");
        b();
        m();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", jVar.a);
        contentValues.put("name", jVar.b);
        contentValues.put("lifetime_count", Long.valueOf(jVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(jVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(jVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(jVar.g));
        contentValues.put("last_bundled_day", jVar.h);
        contentValues.put("last_sampled_complex_event_id", jVar.i);
        contentValues.put("last_sampling_rate", jVar.j);
        contentValues.put("current_session_count", Long.valueOf(jVar.e));
        Boolean bool = jVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (t().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                j().f.b("Failed to insert/update event aggregates (got -1). appId", w3.s(jVar.a));
            }
        } catch (SQLiteException e2) {
            j().f.c("Error storing event aggregates. appId", w3.s(jVar.a), e2);
        }
    }

    public final void I(c4 c4Var) {
        b();
        m();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", c4Var.o());
        contentValues.put("app_instance_id", c4Var.s());
        contentValues.put("gmp_app_id", c4Var.v());
        contentValues.put("resettable_device_id_hash", c4Var.E());
        contentValues.put("last_bundle_index", Long.valueOf(c4Var.U()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c4Var.K()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c4Var.L()));
        contentValues.put("app_version", c4Var.M());
        contentValues.put("app_store", c4Var.O());
        contentValues.put("gmp_version", Long.valueOf(c4Var.P()));
        contentValues.put("dev_cert_hash", Long.valueOf(c4Var.Q()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c4Var.T()));
        c4Var.a.h().b();
        contentValues.put("day", Long.valueOf(c4Var.x));
        c4Var.a.h().b();
        contentValues.put("daily_public_events_count", Long.valueOf(c4Var.y));
        c4Var.a.h().b();
        contentValues.put("daily_events_count", Long.valueOf(c4Var.z));
        c4Var.a.h().b();
        contentValues.put("daily_conversions_count", Long.valueOf(c4Var.A));
        c4Var.a.h().b();
        contentValues.put("config_fetched_time", Long.valueOf(c4Var.F));
        c4Var.a.h().b();
        contentValues.put("failed_config_fetch_time", Long.valueOf(c4Var.G));
        contentValues.put("app_version_int", Long.valueOf(c4Var.N()));
        contentValues.put("firebase_instance_id", c4Var.H());
        c4Var.a.h().b();
        contentValues.put("daily_error_events_count", Long.valueOf(c4Var.B));
        c4Var.a.h().b();
        contentValues.put("daily_realtime_events_count", Long.valueOf(c4Var.C));
        c4Var.a.h().b();
        contentValues.put("health_monitor_sample", c4Var.D);
        contentValues.put("android_id", Long.valueOf(c4Var.g()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c4Var.h()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(c4Var.i()));
        contentValues.put("admob_app_id", c4Var.y());
        contentValues.put("dynamite_version", Long.valueOf(c4Var.S()));
        if (c4Var.k() != null) {
            if (c4Var.k().size() == 0) {
                j().i.b("Safelisted events should not be an empty list. appId", c4Var.o());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", c4Var.k()));
            }
        }
        if (x9.b() && this.a.g.s(c4Var.o(), p.f17o0)) {
            contentValues.put("ga_app_id", c4Var.B());
        }
        try {
            SQLiteDatabase t = t();
            if (((long) t.update("apps", contentValues, "app_id = ?", new String[]{c4Var.o()})) == 0 && t.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                j().f.b("Failed to insert/update app (got -1). appId", w3.s(c4Var.o()));
            }
        } catch (SQLiteException e2) {
            j().f.c("Error storing app. appId", w3.s(c4Var.o()), e2);
        }
    }

    public final void J(List<Long> list) {
        b();
        m();
        Objects.requireNonNull(list, "null reference");
        if (list.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        } else if (S()) {
            String join = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(a.b(join, 2));
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(a.b(sb2, 80));
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(sb2);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            if (T(sb3.toString(), null) > 0) {
                j().i.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase t = t();
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                t.execSQL(sb4.toString());
            } catch (SQLiteException e2) {
                j().f.b("Error incrementing retry count. error", e2);
            }
        }
    }

    public final boolean K(e1 e1Var, boolean z) {
        Object e2;
        Object obj;
        String str;
        y3 y3Var;
        b();
        m();
        c.e(e1Var.A1());
        c.j(e1Var.h1());
        j0();
        Objects.requireNonNull((o0.h.a.b.b.p.c) this.a.n);
        long currentTimeMillis = System.currentTimeMillis();
        if (e1Var.i1() < currentTimeMillis - ha.B() || e1Var.i1() > ha.B() + currentTimeMillis) {
            j().i.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", w3.s(e1Var.A1()), Long.valueOf(currentTimeMillis), Long.valueOf(e1Var.i1()));
        }
        try {
            byte[] T = p().T(e1Var.g());
            j().n.b("Saving bundle, size", Integer.valueOf(T.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", e1Var.A1());
            contentValues.put("bundle_end_timestamp", Long.valueOf(e1Var.i1()));
            contentValues.put("data", T);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (e1Var.f0()) {
                contentValues.put("retry_count", Integer.valueOf(e1Var.n0()));
            }
            try {
                if (t().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                j().f.b("Failed to insert bundle (got -1). appId", w3.s(e1Var.A1()));
                return false;
            } catch (SQLiteException e3) {
                e2 = e3;
                y3Var = j().f;
                obj = w3.s(e1Var.A1());
                str = "Error storing bundle. appId";
                y3Var.c(str, obj, e2);
                return false;
            }
        } catch (IOException e4) {
            e2 = e4;
            y3Var = j().f;
            obj = w3.s(e1Var.A1());
            str = "Data loss. Failed to serialize bundle. appId";
            y3Var.c(str, obj, e2);
            return false;
        }
    }

    public final boolean L(k kVar, long j2, boolean z) {
        b();
        m();
        c.e(kVar.a);
        byte[] g2 = p().v(kVar).g();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", kVar.a);
        contentValues.put("name", kVar.b);
        contentValues.put("timestamp", Long.valueOf(kVar.d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", g2);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (t().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            j().f.b("Failed to insert raw event (got -1). appId", w3.s(kVar.a));
            return false;
        } catch (SQLiteException e2) {
            j().f.c("Error storing raw event. appId", w3.s(kVar.a), e2);
            return false;
        }
    }

    public final boolean M(t9 t9Var) {
        b();
        m();
        if (Z(t9Var.a, t9Var.c) == null) {
            if (s9.U(t9Var.c)) {
                long T = T("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{t9Var.a});
                ha haVar = this.a.g;
                String str = t9Var.a;
                Objects.requireNonNull(haVar);
                int i2 = 25;
                if (b8.b() && haVar.s(null, p.K0)) {
                    i2 = Math.max(Math.min(haVar.q(str, p.G), 100), 25);
                }
                if (T >= ((long) i2)) {
                    return false;
                }
            } else if (!"_npa".equals(t9Var.c)) {
                if (T("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{t9Var.a, t9Var.b}) >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", t9Var.a);
        contentValues.put("origin", t9Var.b);
        contentValues.put("name", t9Var.c);
        contentValues.put("set_timestamp", Long.valueOf(t9Var.d));
        G(contentValues, "value", t9Var.e);
        try {
            if (t().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                j().f.b("Failed to insert/update user property (got -1). appId", w3.s(t9Var.a));
            }
        } catch (SQLiteException e2) {
            j().f.c("Error storing user property. appId", w3.s(t9Var.a), e2);
        }
        return true;
    }

    public final boolean N(fa faVar) {
        b();
        m();
        if (Z(faVar.f, faVar.h.g) == null) {
            if (T("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{faVar.f}) >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", faVar.f);
        contentValues.put("origin", faVar.g);
        contentValues.put("name", faVar.h.g);
        G(contentValues, "value", faVar.h.g());
        contentValues.put("active", Boolean.valueOf(faVar.j));
        contentValues.put("trigger_event_name", faVar.k);
        contentValues.put("trigger_timeout", Long.valueOf(faVar.m));
        e();
        contentValues.put("timed_out_event", s9.d0(faVar.l));
        contentValues.put("creation_timestamp", Long.valueOf(faVar.i));
        e();
        contentValues.put("triggered_event", s9.d0(faVar.n));
        contentValues.put("triggered_timestamp", Long.valueOf(faVar.h.h));
        contentValues.put("time_to_live", Long.valueOf(faVar.o));
        e();
        contentValues.put("expired_event", s9.d0(faVar.p));
        try {
            if (t().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                j().f.b("Failed to insert/update conditional user property (got -1)", w3.s(faVar.f));
            }
        } catch (SQLiteException e2) {
            j().f.c("Error storing conditional user property", w3.s(faVar.f), e2);
        }
        return true;
    }

    public final boolean O(String str, int i2, l0 l0Var) {
        m();
        b();
        c.e(str);
        Objects.requireNonNull(l0Var, "null reference");
        Integer num = null;
        if (TextUtils.isEmpty(l0Var.z())) {
            y3 y3Var = j().i;
            Object s = w3.s(str);
            Integer valueOf = Integer.valueOf(i2);
            if (l0Var.x()) {
                num = Integer.valueOf(l0Var.y());
            }
            y3Var.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", s, valueOf, String.valueOf(num));
            return false;
        }
        byte[] g2 = l0Var.g();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", l0Var.x() ? Integer.valueOf(l0Var.y()) : null);
        contentValues.put("event_name", l0Var.z());
        contentValues.put("session_scoped", l0Var.G() ? Boolean.valueOf(l0Var.H()) : null);
        contentValues.put("data", g2);
        try {
            if (t().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            j().f.b("Failed to insert event filter (got -1). appId", w3.s(str));
            return true;
        } catch (SQLiteException e2) {
            j().f.c("Error storing event filter. appId", w3.s(str), e2);
            return false;
        }
    }

    public final boolean P(String str, int i2, o0 o0Var) {
        m();
        b();
        c.e(str);
        Objects.requireNonNull(o0Var, "null reference");
        Integer num = null;
        if (TextUtils.isEmpty(o0Var.x())) {
            y3 y3Var = j().i;
            Object s = w3.s(str);
            Integer valueOf = Integer.valueOf(i2);
            if (o0Var.v()) {
                num = Integer.valueOf(o0Var.w());
            }
            y3Var.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", s, valueOf, String.valueOf(num));
            return false;
        }
        byte[] g2 = o0Var.g();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", o0Var.v() ? Integer.valueOf(o0Var.w()) : null);
        contentValues.put("property_name", o0Var.x());
        contentValues.put("session_scoped", o0Var.B() ? Boolean.valueOf(o0Var.C()) : null);
        contentValues.put("data", g2);
        try {
            if (t().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            j().f.b("Failed to insert property filter (got -1). appId", w3.s(str));
            return false;
        } catch (SQLiteException e2) {
            j().f.c("Error storing property filter. appId", w3.s(str), e2);
            return false;
        }
    }

    public final boolean Q(String str, Long l2, long j2, a1 a1Var) {
        b();
        m();
        Objects.requireNonNull(a1Var, "null reference");
        c.e(str);
        Objects.requireNonNull(l2, "null reference");
        byte[] g2 = a1Var.g();
        j().n.c("Saving complex main event, appId, data size", d().u(str), Integer.valueOf(g2.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", g2);
        try {
            if (t().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            j().f.b("Failed to insert complex main event (got -1). appId", w3.s(str));
            return false;
        } catch (SQLiteException e2) {
            j().f.c("Error storing complex main event. appId", w3.s(str), e2);
            return false;
        }
    }

    public final long R() {
        Cursor cursor = null;
        try {
            cursor = t().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
            if (!cursor.moveToFirst()) {
                cursor.close();
                return -1;
            }
            long j2 = cursor.getLong(0);
            cursor.close();
            return j2;
        } catch (SQLiteException e2) {
            j().f.b("Error querying raw events", e2);
            if (cursor != null) {
                cursor.close();
            }
            return -1;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final boolean S() {
        return this.a.a.getDatabasePath("google_app_measurement.db").exists();
    }

    public final long T(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            Cursor rawQuery = t().rawQuery(str, strArr);
            if (rawQuery.moveToFirst()) {
                long j2 = rawQuery.getLong(0);
                rawQuery.close();
                return j2;
            }
            throw new SQLiteException("Database returned empty set");
        } catch (SQLiteException e2) {
            j().f.c("Database error", str, e2);
            throw e2;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:83:0x029b  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x02a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.a.b.f.b.c4 U(java.lang.String r36) {
        /*
        // Method dump skipped, instructions count: 679
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.U(java.lang.String):o0.h.a.b.f.b.c4");
    }

    public final List<fa> V(String str, String str2, String str3) {
        c.e(str);
        b();
        m();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return F(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void W(String str, String str2) {
        c.e(str);
        c.e(str2);
        b();
        m();
        try {
            t().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            j().f.d("Error deleting user property. appId", w3.s(str), d().y(str2), e2);
        }
    }

    public final boolean X(String str, List<Integer> list) {
        c.e(str);
        m();
        b();
        SQLiteDatabase t = t();
        try {
            long T = T("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min((int) RecyclerView.MAX_SCROLL_DURATION, this.a.g.q(str, p.F)));
            if (T <= ((long) max)) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Integer num = list.get(i2);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String join = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(a.b(join, 2));
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(a.b(sb2, 140));
            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb3.append(sb2);
            sb3.append(" order by rowid desc limit -1 offset ?)");
            return t.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(max)}) > 0;
        } catch (SQLiteException e2) {
            j().f.c("Database error querying filters. appId", w3.s(str), e2);
            return false;
        }
    }

    public final long Y(String str) {
        c.e(str);
        b();
        m();
        try {
            return (long) t().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, this.a.g.q(str, p.p))))});
        } catch (SQLiteException e2) {
            j().f.c("Error deleting over the limit events. appId", w3.s(str), e2);
            return 0;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.a.b.f.b.t9 Z(java.lang.String r19, java.lang.String r20) {
        /*
        // Method dump skipped, instructions count: 165
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.Z(java.lang.String, java.lang.String):o0.h.a.b.f.b.t9");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0119  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.a.b.f.b.fa a0(java.lang.String r30, java.lang.String r31) {
        /*
        // Method dump skipped, instructions count: 285
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.a0(java.lang.String, java.lang.String):o0.h.a.b.f.b.fa");
    }

    public final int b0(String str, String str2) {
        c.e(str);
        c.e(str2);
        b();
        m();
        try {
            return t().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            j().f.d("Error deleting conditional property", w3.s(str), d().y(str2), e2);
            return 0;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map<java.lang.Integer, java.util.List<o0.h.a.b.e.e.l0>> c0(java.lang.String r13, java.lang.String r14) {
        /*
        // Method dump skipped, instructions count: 207
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.c0(java.lang.String, java.lang.String):java.util.Map");
    }

    public final void d0() {
        m();
        t().beginTransaction();
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map<java.lang.Integer, java.util.List<o0.h.a.b.e.e.o0>> e0(java.lang.String r13, java.lang.String r14) {
        /*
        // Method dump skipped, instructions count: 207
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.e0(java.lang.String, java.lang.String):java.util.Map");
    }

    public final long f0(String str) {
        c.e(str);
        return w("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0);
    }

    public final long g0(String str, String str2) {
        Throwable th;
        SQLiteException e2;
        long w;
        c.e(str);
        c.e(str2);
        b();
        m();
        SQLiteDatabase t = t();
        t.beginTransaction();
        long j2 = 0;
        try {
            StringBuilder sb = new StringBuilder(str2.length() + 32);
            sb.append("select ");
            sb.append(str2);
            sb.append(" from app2 where app_id=?");
            try {
                w = w(sb.toString(), new String[]{str}, -1);
                if (w == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (t.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        j().f.c("Failed to insert column (got -1). appId", w3.s(str), str2);
                        t.endTransaction();
                        return -1;
                    }
                    w = 0;
                }
            } catch (SQLiteException e3) {
                e2 = e3;
                try {
                    j().f.d("Error inserting column. appId", w3.s(str), str2, e2);
                    t.endTransaction();
                    return j2;
                } catch (Throwable th2) {
                    th = th2;
                    t.endTransaction();
                    throw th;
                }
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("app_id", str);
                contentValues2.put(str2, Long.valueOf(1 + w));
                if (((long) t.update("app2", contentValues2, "app_id = ?", new String[]{str})) == 0) {
                    j().f.c("Failed to update column (got 0). appId", w3.s(str), str2);
                    t.endTransaction();
                    return -1;
                }
                t.setTransactionSuccessful();
                t.endTransaction();
                return w;
            } catch (SQLiteException e4) {
                e2 = e4;
                j2 = w;
                j().f.d("Error inserting column. appId", w3.s(str), str2, e2);
                t.endTransaction();
                return j2;
            }
        } catch (SQLiteException e5) {
            e2 = e5;
            j().f.d("Error inserting column. appId", w3.s(str), str2, e2);
            t.endTransaction();
            return j2;
        } catch (Throwable th3) {
            th = th3;
            t.endTransaction();
            throw th;
        }
    }

    public final void h0() {
        m();
        t().endTransaction();
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle i0(java.lang.String r8) {
        /*
        // Method dump skipped, instructions count: 209
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.i0(java.lang.String):android.os.Bundle");
    }

    public final void j0() {
        b();
        m();
        if (S()) {
            long a = l().h.a();
            Objects.requireNonNull((o0.h.a.b.b.p.c) this.a.n);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a) > p.y.a(null).longValue()) {
                l().h.b(elapsedRealtime);
                b();
                m();
                if (S()) {
                    SQLiteDatabase t = t();
                    Objects.requireNonNull((o0.h.a.b.b.p.c) this.a.n);
                    int delete = t.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(ha.B())});
                    if (delete > 0) {
                        j().n.b("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                    }
                }
            }
        }
    }

    @Override // o0.h.a.b.f.b.i9
    public final boolean o() {
        return false;
    }

    public final void s() {
        m();
        t().setTransactionSuccessful();
    }

    public final SQLiteDatabase t() {
        b();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e2) {
            j().i.b("Error opening database", e2);
            throw e2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String u() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.t()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch:{ SQLiteException -> 0x0025, all -> 0x0020 }
            boolean r2 = r0.moveToFirst()     // Catch:{ SQLiteException -> 0x001e }
            if (r2 == 0) goto L_0x001a
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch:{ SQLiteException -> 0x001e }
            r0.close()
            return r1
        L_0x001a:
            r0.close()
            return r1
        L_0x001e:
            r2 = move-exception
            goto L_0x0027
        L_0x0020:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x0039
        L_0x0025:
            r2 = move-exception
            r0 = r1
        L_0x0027:
            o0.h.a.b.f.b.w3 r3 = r6.j()     // Catch:{ all -> 0x0038 }
            o0.h.a.b.f.b.y3 r3 = r3.f     // Catch:{ all -> 0x0038 }
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.b(r4, r2)     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x0037
            r0.close()
        L_0x0037:
            return r1
        L_0x0038:
            r1 = move-exception
        L_0x0039:
            if (r0 == 0) goto L_0x003e
            r0.close()
        L_0x003e:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.u():java.lang.String");
    }

    public final long v(e1 e1Var) {
        b();
        m();
        c.e(e1Var.A1());
        byte[] g2 = e1Var.g();
        long t = p().t(g2);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", e1Var.A1());
        contentValues.put("metadata_fingerprint", Long.valueOf(t));
        contentValues.put("metadata", g2);
        try {
            t().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return t;
        } catch (SQLiteException e2) {
            j().f.c("Error storing raw event metadata. appId", w3.s(e1Var.A1()), e2);
            throw e2;
        }
    }

    public final long w(String str, String[] strArr, long j2) {
        Cursor cursor = null;
        try {
            Cursor rawQuery = t().rawQuery(str, strArr);
            if (rawQuery.moveToFirst()) {
                long j3 = rawQuery.getLong(0);
                rawQuery.close();
                return j3;
            }
            rawQuery.close();
            return j2;
        } catch (SQLiteException e2) {
            j().f.c("Database error", str, e2);
            throw e2;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final d x(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        c.e(str);
        b();
        m();
        String[] strArr = {str};
        d dVar = new d();
        Cursor cursor = null;
        try {
            SQLiteDatabase t = t();
            Cursor query = t.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
            if (!query.moveToFirst()) {
                j().i.b("Not updating daily counts, app is not known. appId", w3.s(str));
                query.close();
                return dVar;
            }
            if (query.getLong(0) == j2) {
                dVar.b = query.getLong(1);
                dVar.a = query.getLong(2);
                dVar.c = query.getLong(3);
                dVar.d = query.getLong(4);
                dVar.e = query.getLong(5);
            }
            if (z) {
                dVar.b += j3;
            }
            if (z2) {
                dVar.a += j3;
            }
            if (z3) {
                dVar.c += j3;
            }
            if (z4) {
                dVar.d += j3;
            }
            if (z5) {
                dVar.e += j3;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("day", Long.valueOf(j2));
            contentValues.put("daily_public_events_count", Long.valueOf(dVar.a));
            contentValues.put("daily_events_count", Long.valueOf(dVar.b));
            contentValues.put("daily_conversions_count", Long.valueOf(dVar.c));
            contentValues.put("daily_error_events_count", Long.valueOf(dVar.d));
            contentValues.put("daily_realtime_events_count", Long.valueOf(dVar.e));
            t.update("apps", contentValues, "app_id=?", strArr);
            query.close();
            return dVar;
        } catch (SQLiteException e2) {
            j().f.c("Error updating daily counts. appId", w3.s(str), e2);
            if (0 != 0) {
                cursor.close();
            }
            return dVar;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final d y(long j2, String str, boolean z, boolean z2) {
        return x(j2, str, 1, false, false, z, false, z2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0147  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.a.b.f.b.j z(java.lang.String r26, java.lang.String r27) {
        /*
        // Method dump skipped, instructions count: 331
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.e.z(java.lang.String, java.lang.String):o0.h.a.b.f.b.j");
    }
}
