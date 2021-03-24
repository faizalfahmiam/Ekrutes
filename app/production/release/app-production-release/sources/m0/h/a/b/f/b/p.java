package m0.h.a.b.f.b;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public final class p {
    public static p3<Long> A = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, l0.a);
    public static p3<Boolean> A0;
    public static p3<Long> B = a("measurement.upload.retry_time", 1800000L, 1800000L, k0.a);
    public static p3<Boolean> B0;
    public static p3<Integer> C = a("measurement.upload.retry_count", 6, 6, n0.a);
    public static p3<Boolean> C0;
    public static p3<Long> D = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, m0.a);
    public static p3<Boolean> D0;
    public static p3<Integer> E = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, p0.a);
    public static p3<Boolean> E0;
    public static p3<Integer> F = a("measurement.audience.filter_result_max_count", 200, 200, r0.a);
    public static p3<Boolean> F0;
    public static p3<Integer> G = a("measurement.upload.max_public_user_properties", 25, 25, null);
    public static p3<Boolean> G0;
    public static p3<Integer> H = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
    public static p3<Boolean> H0;
    public static p3<Integer> I = a("measurement.upload.max_public_event_params", 25, 25, null);
    public static p3<Boolean> I0;
    public static p3<Long> J = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, q0.a);
    public static p3<Boolean> J0;
    public static p3<Boolean> K;
    public static p3<Boolean> K0;
    public static p3<String> L = a("measurement.test.string_flag", "---", "---", s0.a);
    public static p3<Boolean> L0;
    public static p3<Long> M = a("measurement.test.long_flag", -1L, -1L, v0.a);
    public static p3<Boolean> M0;
    public static p3<Integer> N = a("measurement.test.int_flag", -2, -2, u0.a);
    public static p3<Boolean> N0;
    public static p3<Double> O;
    public static p3<Boolean> O0;
    public static p3<Integer> P = a("measurement.experiment.max_ids", 50, 50, w0.a);
    public static p3<Boolean> P0;
    public static p3<Integer> Q = a("measurement.max_bundles_per_iteration", 2, 2, z0.a);
    public static p3<Boolean> Q0;
    public static p3<Boolean> R;
    public static p3<Boolean> R0;
    public static p3<Boolean> S;
    public static p3<Long> S0 = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, j3.a);
    public static p3<Boolean> T;
    public static p3<Boolean> T0;
    public static p3<Boolean> U;
    public static p3<Boolean> V;
    public static p3<Boolean> W;
    public static p3<Boolean> X;
    public static p3<Boolean> Y;
    public static p3<Boolean> Z;
    public static List<p3<?>> a = Collections.synchronizedList(new ArrayList());
    public static p3<Boolean> a0;
    public static p3<Long> b = a("measurement.ad_id_cache_time", 10000L, 10000L, s.a);
    public static p3<Boolean> b0;
    public static p3<Long> c = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, r.a);
    public static p3<Boolean> c0;
    public static p3<Long> d = a("measurement.config.cache_time", 86400000L, 3600000L, f0.a);
    public static p3<Boolean> d0;
    public static p3<String> e = a("measurement.config.url_scheme", "https", "https", o0.a);
    public static p3<Boolean> e0;
    public static p3<String> f = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", c1.a);
    public static p3<Boolean> f0;
    public static p3<Integer> g = a("measurement.upload.max_bundles", 100, 100, l1.a);
    public static p3<Boolean> g0;
    public static p3<Integer> h = a("measurement.upload.max_batch_size", 65536, 65536, y1.a);
    public static p3<Boolean> h0;
    public static p3<Integer> i = a("measurement.upload.max_bundle_size", 65536, 65536, i2.a);
    public static p3<Boolean> i0;
    public static p3<Integer> j = a("measurement.upload.max_events_per_bundle", 1000, 1000, v2.a);
    public static p3<Boolean> j0;
    public static p3<Integer> k = a("measurement.upload.max_events_per_day", 100000, 100000, f3.a);
    public static p3<Boolean> k0;
    public static p3<Integer> l = a("measurement.upload.max_error_events_per_day", 1000, 1000, u.a);
    public static p3<Boolean> l0;
    public static p3<Integer> m = a("measurement.upload.max_public_events_per_day", 50000, 50000, t.a);

    /* renamed from: m0  reason: collision with root package name */
    public static p3<Boolean> f23m0;
    public static p3<Integer> n = a("measurement.upload.max_conversions_per_day", 10000, 10000, w.a);

    /* renamed from: n0  reason: collision with root package name */
    public static p3<Boolean> f24n0;
    public static p3<Integer> o = a("measurement.upload.max_realtime_events_per_day", 10, 10, v.a);
    public static p3<Boolean> o0;
    public static p3<Integer> p = a("measurement.store.max_stored_events_per_app", 100000, 100000, y.a);
    public static p3<Boolean> p0;
    public static p3<String> q = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", x.a);

    /* renamed from: q0  reason: collision with root package name */
    public static p3<Boolean> f25q0;
    public static p3<Long> r = a("measurement.upload.backoff_period", 43200000L, 43200000L, b0.a);

    /* renamed from: r0  reason: collision with root package name */
    public static p3<Boolean> f26r0;
    public static p3<Long> s = a("measurement.upload.window_interval", 3600000L, 3600000L, a0.a);

    /* renamed from: s0  reason: collision with root package name */
    public static p3<Boolean> f27s0;
    public static p3<Long> t = a("measurement.upload.interval", 3600000L, 3600000L, d0.a);

    /* renamed from: t0  reason: collision with root package name */
    public static p3<Boolean> f28t0;
    public static p3<Long> u = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, c0.a);

    /* renamed from: u0  reason: collision with root package name */
    public static p3<Boolean> f29u0;
    public static p3<Long> v = a("measurement.upload.debug_upload_interval", 1000L, 1000L, e0.a);

    /* renamed from: v0  reason: collision with root package name */
    public static p3<Boolean> f30v0;
    public static p3<Long> w = a("measurement.upload.minimum_delay", 500L, 500L, h0.a);

    /* renamed from: w0  reason: collision with root package name */
    public static p3<Boolean> f31w0;
    public static p3<Long> x = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, g0.a);

    /* renamed from: x0  reason: collision with root package name */
    public static p3<Boolean> f32x0;
    public static p3<Long> y = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, j0.a);

    /* renamed from: y0  reason: collision with root package name */
    public static p3<Boolean> f33y0;
    public static p3<Long> z = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, i0.a);

    /* renamed from: z0  reason: collision with root package name */
    public static p3<Boolean> f34z0;

    static {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        Collections.synchronizedSet(new HashSet());
        K = a("measurement.test.boolean_flag", bool2, bool2, t0.a);
        Double valueOf = Double.valueOf(-3.0d);
        O = a("measurement.test.double_flag", valueOf, valueOf, x0.a);
        R = a("measurement.validation.internal_limits_internal_event_params", bool2, bool2, y0.a);
        S = a("measurement.referrer.enable_logging_install_referrer_cmp_from_apk", bool, bool, b1.a);
        T = a("measurement.collection.firebase_global_collection_flag_enabled", bool, bool, e1.a);
        U = a("measurement.collection.efficient_engagement_reporting_enabled_2", bool, bool, d1.a);
        V = a("measurement.collection.redundant_engagement_removal_enabled", bool2, bool2, g1.a);
        W = a("measurement.client.freeride_engagement_fix", bool, bool, f1.a);
        X = a("measurement.experiment.enable_experiment_reporting", bool, bool, i1.a);
        Y = a("measurement.collection.log_event_and_bundle_v2", bool, bool, h1.a);
        Z = a("measurement.quality.checksum", bool2, bool2, null);
        a0 = a("measurement.sdk.dynamite.allow_remote_dynamite2", bool2, bool2, k1.a);
        b0 = a("measurement.sdk.collection.validate_param_names_alphabetical", bool, bool, j1.a);
        c0 = a("measurement.collection.event_safelist", bool, bool, m1.a);
        a("measurement.service.audience.invalidate_config_cache_after_app_unisntall", bool, bool, o1.a);
        d0 = a("measurement.service.audience.fix_skip_audience_with_failed_filters", bool, bool, n1.a);
        e0 = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool2, bool2, q1.a);
        f0 = a("measurement.audience.refresh_event_count_filters_timestamp", bool2, bool2, p1.a);
        g0 = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool2, bool2, s1.a);
        h0 = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool, bool, r1.a);
        i0 = a("measurement.sdk.collection.last_deep_link_referrer2", bool, bool, u1.a);
        j0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool2, bool2, t1.a);
        k0 = a("measurement.sdk.collection.last_gclid_from_referrer2", bool2, bool2, w1.a);
        l0 = a("measurement.sdk.collection.enable_extend_user_property_size", bool, bool, v1.a);
        f23m0 = a("measurement.upload.file_lock_state_check", bool2, bool2, x1.a);
        f24n0 = a("measurement.sampling.calculate_bundle_timestamp_before_sampling", bool, bool, a2.a);
        o0 = a("measurement.ga.ga_app_id", bool2, bool2, z1.a);
        p0 = a("measurement.lifecycle.app_backgrounded_tracking", bool, bool, d2.a);
        f25q0 = a("measurement.lifecycle.app_in_background_parameter", bool2, bool2, c2.a);
        f26r0 = a("measurement.integration.disable_firebase_instance_id", bool2, bool2, f2.a);
        f27s0 = a("measurement.lifecycle.app_backgrounded_engagement", bool2, bool2, e2.a);
        f28t0 = a("measurement.collection.service.update_with_analytics_fix", bool2, bool2, h2.a);
        f29u0 = a("measurement.service.use_appinfo_modified", bool2, bool2, g2.a);
        f30v0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool, bool, j2.a);
        f31w0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool, bool, l2.a);
        f32x0 = a("measurement.config.string.always_update_disk_on_set", bool, bool, k2.a);
        f33y0 = a("measurement.scheduler.task_thread.cleanup_on_exit", bool2, bool2, n2.a);
        f34z0 = a("measurement.upload.file_truncate_fix", bool2, bool2, m2.a);
        A0 = a("measurement.engagement_time_main_thread", bool, bool, p2.a);
        B0 = a("measurement.sdk.referrer.delayed_install_referrer_api", bool2, bool2, o2.a);
        C0 = a("measurement.sdk.screen.disabling_automatic_reporting", bool2, bool2, r2.a);
        D0 = a("measurement.sdk.screen.manual_screen_view_logging", bool2, bool2, q2.a);
        E0 = a("measurement.gold.enhanced_ecommerce.format_logs", bool, bool, t2.a);
        F0 = a("measurement.gold.enhanced_ecommerce.nested_param_daily_event_count", bool, bool, s2.a);
        G0 = a("measurement.gold.enhanced_ecommerce.upload_nested_complex_events", bool, bool, u2.a);
        H0 = a("measurement.gold.enhanced_ecommerce.log_nested_complex_events", bool, bool, x2.a);
        I0 = a("measurement.gold.enhanced_ecommerce.updated_schema.client", bool, bool, w2.a);
        J0 = a("measurement.gold.enhanced_ecommerce.updated_schema.service", bool, bool, z2.a);
        a("measurement.collection.synthetic_data_mitigation", bool2, bool2, y2.a);
        K0 = a("measurement.service.configurable_service_limits", bool2, bool2, b3.a);
        L0 = a("measurement.client.configurable_service_limits", bool2, bool2, a3.a);
        M0 = a("measurement.androidId.delete_feature", bool, bool, e3.a);
        N0 = a("measurement.client.global_params.dev", bool2, bool2, d3.a);
        O0 = a("measurement.service.global_params", bool2, bool2, g3.a);
        P0 = a("measurement.service.global_params_in_payload", bool, bool, i3.a);
        Q0 = a("measurement.client.string_reader", bool, bool, h3.a);
        R0 = a("measurement.sdk.attribution.cache", bool, bool, k3.a);
        T0 = a("measurement.service.database_return_empty_collection", bool, bool, m3.a);
    }

    public static <V> p3<V> a(String str, V v2, V v3, n3<V> n3Var) {
        p3<V> p3Var = new p3<>(str, v2, v3, n3Var, null);
        a.add(p3Var);
        return p3Var;
    }
}
