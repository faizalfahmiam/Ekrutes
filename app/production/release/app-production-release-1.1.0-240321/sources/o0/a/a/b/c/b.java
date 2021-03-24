package o0.a.a.b.c;

import a1.e0;
import a1.z;
import com.csdev.ekrutes.data.model.Auth;
import com.csdev.ekrutes.data.model.Bahasa;
import com.csdev.ekrutes.data.model.BahasaUser;
import com.csdev.ekrutes.data.model.BasicTes;
import com.csdev.ekrutes.data.model.DetailEvent;
import com.csdev.ekrutes.data.model.DetailWawancara;
import com.csdev.ekrutes.data.model.Ekspektasi;
import com.csdev.ekrutes.data.model.HistoryTes;
import com.csdev.ekrutes.data.model.Home;
import com.csdev.ekrutes.data.model.InformasiPribadi;
import com.csdev.ekrutes.data.model.Job;
import com.csdev.ekrutes.data.model.Keahlian;
import com.csdev.ekrutes.data.model.KeahlianUser;
import com.csdev.ekrutes.data.model.LevelStruktural;
import com.csdev.ekrutes.data.model.ListEvent;
import com.csdev.ekrutes.data.model.ListLamaran;
import com.csdev.ekrutes.data.model.ListWawancara;
import com.csdev.ekrutes.data.model.Loker;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.data.model.LowonganEvent;
import com.csdev.ekrutes.data.model.Pendidikan;
import com.csdev.ekrutes.data.model.Pengalaman;
import com.csdev.ekrutes.data.model.Perusahaan;
import com.csdev.ekrutes.data.model.Posisi;
import com.csdev.ekrutes.data.model.ProfileTalent;
import com.csdev.ekrutes.data.model.ProgramStudi;
import com.csdev.ekrutes.data.model.ProvKot;
import com.csdev.ekrutes.data.model.TesTerbuka;
import com.csdev.ekrutes.data.model.Token;
import com.csdev.ekrutes.data.model.UndanganTes;
import com.csdev.ekrutes.data.model.infoLamaranUser;
import d1.j0.c;
import d1.j0.e;
import d1.j0.f;
import d1.j0.i;
import d1.j0.l;
import d1.j0.o;
import d1.j0.q;
import d1.j0.t;
import o0.a.a.e.h.a;
import x0.a.d;

public interface b {
    @f("industry/nama-perusahaan")
    d<o0.a.a.e.h.b<Perusahaan>> A(@i("Authorization") String str, @t("nama_perusahaan") String str2);

    @o("industry/update-pengalaman")
    @e
    d<o0.a.a.e.h.e> B(@i("Authorization") String str, @c("id_user_pengalaman") String str2, @c("id_perusahaan") String str3, @c("id_posisi") String str4, @c("id_struktural") String str5, @c("custom_jabatan") String str6, @c("nominal") String str7, @c("deskripsi") String str8, @c("mulai_bekerja") String str9, @c("berhenti_bekerja") String str10, @c("status_kerja") String str11, @c("nama_perusahaan") String str12);

    @o("industry/add-keahlian")
    @e
    d<o0.a.a.e.h.e> C(@i("Authorization") String str, @c("id_keahlian_ref") int i, @c("score_keahlian") int i2);

    @f("event/list")
    d<o0.a.a.e.h.b<ListEvent>> D(@i("Authorization") String str);

    @o("industry/del-keahlian")
    @e
    d<o0.a.a.e.h.e> E(@i("Authorization") String str, @c("id_user_keahlian") int i);

    @f("industry/get-profile-talent")
    d<a<ProfileTalent>> F(@i("Authorization") String str);

    @f("industry/get-kota")
    d<o0.a.a.e.h.b<ProvKot>> G(@i("Authorization") String str, @t("id_provinsi") int i);

    @o("industry/del-pendidikan")
    @e
    d<o0.a.a.e.h.e> H(@i("Authorization") String str, @c("id_user_pendidikan") String str2);

    @o("industry/update-bahasa")
    @e
    d<o0.a.a.e.h.e> I(@i("Authorization") String str, @c("id_user_bahasa") String str2, @c("score_lisan") String str3, @c("score_tulisan") String str4);

    @o("check-version-app")
    @e
    d<o0.a.a.e.h.d> J(@i("Authorization") String str, @c("versi_app") String str2);

    @f("industry/get-keahlian")
    d<o0.a.a.e.h.b<KeahlianUser>> K(@i("Authorization") String str);

    @f("industry/get-home-talent")
    d<a<Home>> L(@i("Authorization") String str);

    @f("industry/get-list-lowongan")
    d<a<Job>> M(@i("Authorization") String str, @t("page") int i, @t("per_page") int i2);

    @f("industry/get-auth")
    d<a<Auth>> N(@i("Authorization") String str);

    @f("event/detail")
    d<a<DetailEvent>> O(@i("Authorization") String str, @t("id_event") String str2);

    @o("industry/delete-lokasi-harapan")
    @e
    d<o0.a.a.e.h.e> P(@i("Authorization") String str, @c("id_user_lokasi_harapan") int i);

    @o("industry/forgot-password")
    @e
    d<o0.a.a.e.h.e> Q(@c("email") String str);

    @o("industry/talent/sesi-terbuka")
    @e
    d<a<TesTerbuka>> R(@i("Authorization") String str, @c("kode_sesi") String str2);

    @o("industry/update-keahlian")
    @e
    d<o0.a.a.e.h.e> S(@i("Authorization") String str, @c("id_user_keahlian") String str2, @c("id_keahlian_ref") String str3, @c("score_keahlian") String str4);

    @f("industry/get-level-struktural")
    d<o0.a.a.e.h.b<LevelStruktural>> T(@i("Authorization") String str);

    @f("industry/nama-posisi")
    d<o0.a.a.e.h.b<Posisi>> U(@i("Authorization") String str, @t("nama_posisi") String str2);

    @o("industry/update-ekspektasi")
    @e
    d<o0.a.a.e.h.e> V(@i("Authorization") String str, @c("id_provinsi") int i, @c("id_kota") int i2);

    @f("industry/get-bookmark-lowongan")
    d<o0.a.a.e.h.b<Lowongan>> W(@i("Authorization") String str);

    @o("industry/update-info-pribadi-talent")
    @e
    d<o0.a.a.e.h.e> X(@i("Authorization") String str, @c("nama_depan") String str2, @c("nama_belakang") String str3, @c("tanggal_lahir") String str4, @c("alamat_lengkap") String str5, @c("email") String str6, @c("no_telepon") String str7, @c("id_provinsi") String str8, @c("id_kota") String str9, @c("id_kecamatan") String str10, @c("jenis_kelamin") String str11);

    @f("industry/talent/list-basic-test")
    d<o0.a.a.e.h.b<BasicTes>> Y(@i("Authorization") String str);

    @f("industry/get-info-lamaran")
    d<a<infoLamaranUser>> Z(@i("Authorization") String str);

    @f("industry/get-detail-lowongan")
    d<a<Loker>> a(@i("Authorization") String str, @t("id_lowongan") int i);

    @f("industry/get-list-lamaran")
    d<o0.a.a.e.h.b<ListLamaran>> a0(@i("Authorization") String str);

    @f("industry/get-all-bahasa")
    d<o0.a.a.e.h.b<Bahasa>> b(@i("Authorization") String str);

    @o("industry/kirim-jawaban-undangan")
    @e
    d<o0.a.a.e.h.e> b0(@i("Authorization") String str, @c("id_undangan") String str2, @c("kode_jawaban") String str3, @c("keterangan") String str4, @c("reschedule") String str5);

    @o("industry/delete-bookmark-lowongan")
    @e
    d<o0.a.a.e.h.e> c(@i("Authorization") String str, @c("id_lowongan") String str2);

    @o("industry/add-bahasa")
    @e
    d<o0.a.a.e.h.e> c0(@i("Authorization") String str, @c("id_bahasa_ref") int i, @c("score_lisan") int i2, @c("score_tulisan") int i3);

    @o("industry/add-pengalaman")
    @e
    d<o0.a.a.e.h.e> d(@i("Authorization") String str, @c("id_perusahaan") String str2, @c("nama_perusahaan") String str3, @c("id_posisi") String str4, @c("id_struktural") String str5, @c("custom_jabatan") String str6, @c("nominal") String str7, @c("deskripsi") String str8, @c("mulai_bekerja") String str9, @c("berhenti_bekerja") String str10, @c("status_kerja") String str11);

    @o("industry/apply-lowongan")
    @e
    d<o0.a.a.e.h.e> d0(@i("Authorization") String str, @c("id_lowongan") int i, @c("keterangan") String str2);

    @f("industry/talent/history-sesi-user")
    d<o0.a.a.e.h.c<HistoryTes>> e(@i("Authorization") String str);

    @f("industry/get-info-pribadi-talent")
    d<a<InformasiPribadi>> e0(@i("Authorization") String str);

    @o("industry/login-talent")
    @e
    d<a<Token>> f(@c("email") String str, @c("password") String str2, @c("token_fcm") String str3);

    @o("industry/upload-cv")
    @l
    d<o0.a.a.e.h.e> f0(@i("Authorization") String str, @q z.c cVar);

    @f("industry/get-undangan-wawancara")
    d<o0.a.a.e.h.b<ListWawancara>> g(@i("Authorization") String str);

    @o("industry/update-pendidikan")
    @e
    d<o0.a.a.e.h.e> g0(@i("Authorization") String str, @c("id_user_pendidikan") String str2, @c("id_program_studi_ref") String str3, @c("nama_institusi") String str4, @c("jenjang_pendidikan") String str5, @c("tahun_kelulusan") String str6, @c("ipk_diperoleh") String str7);

    @o("industry/upload-img-profile")
    @l
    d<o0.a.a.e.h.e> h(@i("Authorization") String str, @q z.c cVar);

    @o("industry/batalkan-lamaran")
    @e
    d<o0.a.a.e.h.e> h0(@i("Authorization") String str, @c("id_lowongan") String str2);

    @o("industry/del-bahasa")
    @e
    d<o0.a.a.e.h.e> i(@i("Authorization") String str, @c("id_user_bahasa") int i);

    @o("industry/search-lowongan")
    @e
    d<a<Job>> i0(@i("Authorization") String str, @c("nama_judul") String str2, @c("gaji_dari") String str3, @c("gaji_sampai") String str4, @c("id_kota") String str5);

    @o("industry/talent/capture-user")
    @l
    d<o0.a.a.e.h.e> j(@i("Authorization") String str, @q("id_sesi") e0 e0Var, @q z.c cVar);

    @o("industry/add-pendidikan")
    @e
    d<o0.a.a.e.h.e> j0(@i("Authorization") String str, @c("id_program_studi_ref") String str2, @c("nama_institusi") String str3, @c("jenjang_pendidikan") String str4, @c("tahun_kelulusan") String str5, @c("ipk_diperoleh") String str6);

    @f("industry/get-detail-undangan")
    d<a<DetailWawancara>> k(@i("Authorization") String str, @t("id_undangan") String str2);

    @f("industry/get-pendidikan")
    d<o0.a.a.e.h.b<Pendidikan>> l(@i("Authorization") String str);

    @f("industry/get-ekspektasi")
    d<a<Ekspektasi>> m(@i("Authorization") String str);

    @f("industry/get-prodi")
    d<o0.a.a.e.h.b<ProgramStudi>> n(@i("Authorization") String str);

    @f("industry/talent/list-undangan")
    d<o0.a.a.e.h.c<UndanganTes>> o(@i("Authorization") String str);

    @f("industry/talent/delete-cv")
    d<o0.a.a.e.h.e> p(@i("Authorization") String str);

    @f("industry/get-kecamatan")
    d<o0.a.a.e.h.b<ProvKot>> q(@i("Authorization") String str, @t("id_kota") int i);

    @f("industry/get-pengalaman")
    d<o0.a.a.e.h.b<Pengalaman>> r(@i("Authorization") String str);

    @f("industry/nama-keahlian")
    d<o0.a.a.e.h.b<Keahlian>> s(@i("Authorization") String str);

    @o("industry/del-pengalaman")
    @e
    d<o0.a.a.e.h.e> t(@i("Authorization") String str, @c("id_user_pengalaman") String str2);

    @o("industry/add-bookmark-lowongan")
    @e
    d<o0.a.a.e.h.e> u(@i("Authorization") String str, @c("id_lowongan") String str2);

    @f("industry/get-provinsi")
    d<o0.a.a.e.h.b<ProvKot>> v(@i("Authorization") String str);

    @f("industry/get-bahasa")
    d<o0.a.a.e.h.b<BahasaUser>> w(@i("Authorization") String str);

    @o("industry/register-talent")
    @e
    d<o0.a.a.e.h.e> x(@c("nama_depan") String str, @c("nama_belakang") String str2, @c("no_telepon") String str3, @c("email") String str4, @c("password") String str5);

    @o("industry/update-ekspektasi")
    @e
    d<o0.a.a.e.h.e> y(@i("Authorization") String str, @c("nominal_gaji") int i);

    @f("event/list-lowongan")
    d<o0.a.a.e.h.b<LowonganEvent>> z(@i("Authorization") String str, @t("id_event") String str2);
}
