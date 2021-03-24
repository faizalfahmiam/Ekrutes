package m0.a.a.d.c;

import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.widget.ImageView;
import android.widget.TextView;
import com.csdev.ekrutes.data.model.Alamat_;
import com.csdev.ekrutes.data.model.Bahasa_;
import com.csdev.ekrutes.data.model.Keahlian_;
import com.csdev.ekrutes.data.model.Loker;
import com.csdev.ekrutes.data.model.Pendidikan_;
import com.csdev.ekrutes.data.model.Tunjangan;
import com.csdev.ekrutes.data.model.gallery;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.karumi.dexter.BuildConfig;
import de.hdodenhof.circleimageview.CircleImageView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import m0.b.a.a.a;
import m0.d.a.g;
import n0.q;
import n0.v.f;
import n0.z.c.i;
import s0.o.p;

public final class b<T> implements p<Loker> {
    public final /* synthetic */ DetaiLowonganActivity a;

    public b(DetaiLowonganActivity detaiLowonganActivity) {
        this.a = detaiLowonganActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(Loker loker) {
        Spanned spanned;
        TextView textView;
        Loker loker2 = loker;
        if (loker2 != null) {
            DetaiLowonganActivity detaiLowonganActivity = this.a;
            int i = DetaiLowonganActivity.z;
            int i2 = Build.VERSION.SDK_INT;
            ((g) ((g) m0.d.a.b.f(detaiLowonganActivity).o(loker2.getHeaderPerusahaan()).o(2131230976)).j(2131230976)).B((ImageView) detaiLowonganActivity.y(2131362191));
            ((g) m0.d.a.b.f(detaiLowonganActivity).p(loker2.getLogoPerusahaan()).j(2131230910)).B((CircleImageView) detaiLowonganActivity.y(2131361945));
            TextView textView2 = (TextView) detaiLowonganActivity.y(2131362558);
            i.b(textView2, "tv_namaperusahaan");
            textView2.setText(loker2.getNamaPerusahaan());
            TextView textView3 = (TextView) detaiLowonganActivity.y(2131362487);
            i.b(textView3, "tv_bidangperusahaan");
            textView3.setText(loker2.getBidang());
            TextView textView4 = (TextView) detaiLowonganActivity.y(2131362568);
            i.b(textView4, "tv_posisi");
            textView4.setText(loker2.getJudul());
            TextView textView5 = (TextView) detaiLowonganActivity.y(2131362539);
            StringBuilder r = a.r(textView5, "tv_kota");
            List<Alamat_> alamat = loker2.getAlamat();
            r.append(String.valueOf(alamat != null ? Integer.valueOf(alamat.size()) : null));
            r.append(" Lokasi Penempatan");
            textView5.setText(r.toString());
            Integer visibiltyGaji = loker2.getVisibiltyGaji();
            if (visibiltyGaji != null && visibiltyGaji.intValue() == 1) {
                TextView textView6 = (TextView) detaiLowonganActivity.y(2131362573);
                i.b(textView6, "tv_salary");
                StringBuilder sb = new StringBuilder();
                sb.append("Rp ");
                String valueOf = String.valueOf(loker2.getGajiDari());
                DecimalFormat decimalFormat = new DecimalFormat("###,###,##0");
                StringBuilder s = a.s("Rp ");
                s.append(decimalFormat.format(Double.parseDouble(valueOf)));
                sb.append(s.toString());
                sb.append(" - ");
                String valueOf2 = String.valueOf(loker2.getGajiSampai());
                DecimalFormat decimalFormat2 = new DecimalFormat("###,###,##0");
                StringBuilder s2 = a.s("Rp ");
                s2.append(decimalFormat2.format(Double.parseDouble(valueOf2)));
                sb.append(s2.toString());
                textView6.setText(sb.toString());
            }
            TextView textView7 = (TextView) detaiLowonganActivity.y(2131362609);
            i.b(textView7, "tv_waktu_publikasi");
            textView7.setText("Dupublikasi " + loker2.getTanggal());
            TextView textView8 = (TextView) detaiLowonganActivity.y(2131362494);
            i.b(textView8, "tv_deskripsi");
            String deskripsi = loker2.getDeskripsi();
            if (deskripsi != null) {
                textView8.setText(i2 >= 24 ? Html.fromHtml(deskripsi, 0) : Html.fromHtml(deskripsi));
                TextView textView9 = (TextView) detaiLowonganActivity.y(2131362494);
                i.b(textView9, "tv_deskripsi");
                String deskripsi2 = loker2.getDeskripsi();
                textView9.setText(i2 >= 24 ? Html.fromHtml(deskripsi2, 0) : Html.fromHtml(deskripsi2));
                ArrayList arrayList = new ArrayList();
                List<Pendidikan_> pendidikan = loker2.getPendidikan();
                if (pendidikan != null) {
                    int size = pendidikan.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        StringBuilder sb2 = new StringBuilder();
                        List<Pendidikan_> pendidikan2 = loker2.getPendidikan();
                        if (pendidikan2 != null) {
                            String kualifikasi = pendidikan2.get(i3).getKualifikasi();
                            if (kualifikasi != null) {
                                sb2.append(kualifikasi);
                                sb2.append(" ");
                                List<Pendidikan_> pendidikan3 = loker2.getPendidikan();
                                if (pendidikan3 != null) {
                                    String namaProgramStudi = pendidikan3.get(i3).getNamaProgramStudi();
                                    if (namaProgramStudi != null) {
                                        sb2.append(namaProgramStudi);
                                        arrayList.add(sb2.toString());
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                } else {
                                    i.e();
                                    throw null;
                                }
                            } else {
                                i.e();
                                throw null;
                            }
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                    TextView textView10 = (TextView) detaiLowonganActivity.y(2131362564);
                    i.b(textView10, "tv_pendidikan");
                    textView10.setText(f.x(arrayList, ",", null, null, 0, null, null, 62));
                    TextView textView11 = (TextView) detaiLowonganActivity.y(2131362566);
                    StringBuilder r2 = a.r(textView11, "tv_pengalaman");
                    r2.append(String.valueOf(loker2.getMinimumPengalaman()));
                    r2.append(" Tahun");
                    textView11.setText(r2.toString());
                    ArrayList arrayList2 = new ArrayList();
                    List<Keahlian_> keahlian = loker2.getKeahlian();
                    if (keahlian != null) {
                        int size2 = keahlian.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            List<Keahlian_> keahlian2 = loker2.getKeahlian();
                            if (keahlian2 != null) {
                                String namaKeahlian = keahlian2.get(i4).getNamaKeahlian();
                                if (namaKeahlian != null) {
                                    arrayList2.add(namaKeahlian);
                                } else {
                                    i.e();
                                    throw null;
                                }
                            } else {
                                i.e();
                                throw null;
                            }
                        }
                        TextView textView12 = (TextView) detaiLowonganActivity.y(2131362534);
                        i.b(textView12, "tv_keahlian");
                        textView12.setText(f.x(arrayList2, ",", null, null, 0, null, null, 62));
                        ArrayList arrayList3 = new ArrayList();
                        List<Bahasa_> bahasa = loker2.getBahasa();
                        if (bahasa != null) {
                            int size3 = bahasa.size();
                            for (int i5 = 0; i5 < size3; i5++) {
                                List<Bahasa_> bahasa2 = loker2.getBahasa();
                                if (bahasa2 != null) {
                                    String namaBahasa = bahasa2.get(i5).getNamaBahasa();
                                    if (namaBahasa != null) {
                                        arrayList3.add(namaBahasa);
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                } else {
                                    i.e();
                                    throw null;
                                }
                            }
                            TextView textView13 = (TextView) detaiLowonganActivity.y(2131362481);
                            i.b(textView13, "tv_bahasa");
                            textView13.setText(f.x(arrayList3, ",", null, null, 0, null, null, 62));
                            TextView textView14 = (TextView) detaiLowonganActivity.y(2131362542);
                            i.b(textView14, "tv_level");
                            textView14.setText(loker2.getSeniority());
                            TextView textView15 = (TextView) detaiLowonganActivity.y(2131362569);
                            i.b(textView15, "tv_posisi_kerja");
                            textView15.setText(BuildConfig.FLAVOR);
                            TextView textView16 = (TextView) detaiLowonganActivity.y(2131362610);
                            i.b(textView16, "tv_waktukerja");
                            textView16.setText(loker2.getWorkhour());
                            TextView textView17 = (TextView) detaiLowonganActivity.y(2131362563);
                            i.b(textView17, "tv_pakaian");
                            textView17.setText(loker2.getDressCode());
                            TextView textView18 = (TextView) detaiLowonganActivity.y(2131362598);
                            i.b(textView18, "tv_tipepekerjaan");
                            textView18.setText(loker2.getTipePekerjaan());
                            ArrayList arrayList4 = new ArrayList();
                            List<Tunjangan> tunjangan = loker2.getTunjangan();
                            if (tunjangan != null) {
                                int size4 = tunjangan.size();
                                for (int i6 = 0; i6 < size4; i6++) {
                                    List<Tunjangan> tunjangan2 = loker2.getTunjangan();
                                    if (tunjangan2 != null) {
                                        String tunjangan3 = tunjangan2.get(i6).getTunjangan();
                                        if (tunjangan3 != null) {
                                            arrayList4.add(tunjangan3);
                                        } else {
                                            i.e();
                                            throw null;
                                        }
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                }
                                TextView textView19 = (TextView) detaiLowonganActivity.y(2131362599);
                                i.b(textView19, "tv_tunjangan");
                                textView19.setText(f.x(arrayList4, ",", null, null, 0, null, null, 62));
                                ArrayList arrayList5 = new ArrayList();
                                List<Alamat_> alamat2 = loker2.getAlamat();
                                if (alamat2 != null) {
                                    int size5 = alamat2.size();
                                    for (int i7 = 0; i7 < size5; i7++) {
                                        List<Alamat_> alamat3 = loker2.getAlamat();
                                        if (alamat3 != null) {
                                            String namaKota = alamat3.get(i7).getNamaKota();
                                            if (namaKota != null) {
                                                arrayList5.add(namaKota);
                                            } else {
                                                i.e();
                                                throw null;
                                            }
                                        } else {
                                            i.e();
                                            throw null;
                                        }
                                    }
                                    TextView textView20 = (TextView) detaiLowonganActivity.y(2131362548);
                                    i.b(textView20, "tv_lokasi_penempatan");
                                    textView20.setText(f.x(arrayList5, ",", null, null, 0, null, null, 62));
                                    if (loker2.getDeskripsiPerusahaan() != null) {
                                        if (i2 >= 24) {
                                            textView = (TextView) detaiLowonganActivity.y(2131362489);
                                            i.b(textView, "tv_company_deskripsi");
                                            String deskripsiPerusahaan = loker2.getDeskripsiPerusahaan();
                                            if (deskripsiPerusahaan != null) {
                                                spanned = Html.fromHtml(deskripsiPerusahaan, 0);
                                            } else {
                                                i.e();
                                                throw null;
                                            }
                                        } else {
                                            textView = (TextView) detaiLowonganActivity.y(2131362489);
                                            i.b(textView, "tv_company_deskripsi");
                                            String deskripsiPerusahaan2 = loker2.getDeskripsiPerusahaan();
                                            if (deskripsiPerusahaan2 != null) {
                                                spanned = Html.fromHtml(deskripsiPerusahaan2);
                                            } else {
                                                i.e();
                                                throw null;
                                            }
                                        }
                                        textView.setText(spanned);
                                    }
                                    TextView textView21 = (TextView) detaiLowonganActivity.y(2131362520);
                                    i.b(textView21, "tv_industri");
                                    textView21.setText(loker2.getBidang());
                                    TextView textView22 = (TextView) detaiLowonganActivity.y(2131362603);
                                    i.b(textView22, "tv_ukuran");
                                    textView22.setText(loker2.getKapasitasPerusahaan());
                                    TextView textView23 = (TextView) detaiLowonganActivity.y(2131362482);
                                    i.b(textView23, "tv_bahasa_digunakan");
                                    textView23.setText(f.x(arrayList3, ",", null, null, 0, null, null, 62));
                                    TextView textView24 = (TextView) detaiLowonganActivity.y(2131362580);
                                    i.b(textView24, "tv_situs");
                                    textView24.setText(loker2.getSitusPerusahaan());
                                    TextView textView25 = (TextView) detaiLowonganActivity.y(2131362594);
                                    i.b(textView25, "tv_telepon");
                                    textView25.setText(loker2.getKontakPerusahaan());
                                    TextView textView26 = (TextView) detaiLowonganActivity.y(2131362497);
                                    i.b(textView26, "tv_email");
                                    textView26.setText(loker2.getEmailPerusahaan());
                                    TextView textView27 = (TextView) detaiLowonganActivity.y(2131362523);
                                    StringBuilder r3 = a.r(textView27, "tv_jm_pelamar");
                                    r3.append(String.valueOf(loker2.getApplied()));
                                    r3.append(" Orang");
                                    textView27.setText(r3.toString());
                                    List<gallery> gallery = loker2.getGallery();
                                    if (gallery != null) {
                                        m mVar = detaiLowonganActivity.x;
                                        if (mVar != null) {
                                            mVar.c.clear();
                                            mVar.c.addAll(gallery);
                                            m mVar2 = detaiLowonganActivity.x;
                                            if (mVar2 != null) {
                                                mVar2.a.b();
                                            } else {
                                                i.g("adapter");
                                                throw null;
                                            }
                                        } else {
                                            i.g("adapter");
                                            throw null;
                                        }
                                    }
                                    Integer isBookmark = loker2.isBookmark();
                                    loker2.getId_apply();
                                    ((TextView) detaiLowonganActivity.y(2131362579)).setOnClickListener(new e(detaiLowonganActivity, isBookmark));
                                    Integer isBookmark2 = loker2.isBookmark();
                                    if (isBookmark2 != null && isBookmark2.intValue() == 1) {
                                        TextView textView28 = (TextView) detaiLowonganActivity.y(2131362579);
                                        i.b(textView28, "tv_simpan");
                                        textView28.setText("DISIMPAN");
                                        ((TextView) detaiLowonganActivity.y(2131362579)).setCompoundDrawablesWithIntrinsicBounds(2131230926, 0, 0, 0);
                                        TextView textView29 = (TextView) detaiLowonganActivity.y(2131362579);
                                        i.b(textView29, "tv_simpan");
                                        textView29.setGravity(16);
                                    }
                                    Integer isApply = loker2.isApply();
                                    if (isApply != null && isApply.intValue() == 1) {
                                        TextView textView30 = (TextView) detaiLowonganActivity.y(2131362541);
                                        i.b(textView30, "tv_lamar_sekarang");
                                        textView30.setText("BATALKAN LAMARAN");
                                        ((TextView) detaiLowonganActivity.y(2131362541)).setOnClickListener(new f(detaiLowonganActivity));
                                    }
                                    Integer isApply2 = loker2.isApply();
                                    if (isApply2 != null && isApply2.intValue() == 2) {
                                        TextView textView31 = (TextView) detaiLowonganActivity.y(2131362541);
                                        i.b(textView31, "tv_lamar_sekarang");
                                        textView31.setText("DIBATALKAN");
                                        TextView textView32 = (TextView) detaiLowonganActivity.y(2131362541);
                                        i.b(textView32, "tv_lamar_sekarang");
                                        textView32.setEnabled(false);
                                        return;
                                    }
                                    return;
                                }
                                i.e();
                                throw null;
                            }
                            i.e();
                            throw null;
                        }
                        i.e();
                        throw null;
                    }
                    i.e();
                    throw null;
                }
                i.e();
                throw null;
            }
            throw new q("null cannot be cast to non-null type kotlin.String");
        }
    }
}
