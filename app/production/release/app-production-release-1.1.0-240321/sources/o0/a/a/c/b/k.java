package o0.a.a.c.b;

import com.csdev.ekrutes.App;
import com.csdev.ekrutes.data.model.Token;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import java.util.Objects;
import o0.a.a.e.f;
import o0.a.a.e.h.a;
import p0.q;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class k extends j implements l<a<Token>, t> {
    public final /* synthetic */ OnBoardingViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(OnBoardingViewModel onBoardingViewModel) {
        super(1);
        this.g = onBoardingViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(a<Token> aVar) {
        a<Token> aVar2 = aVar;
        if (aVar2 != null) {
            if (aVar2.a) {
                o0.a.a.b.d.a aVar3 = this.g.j;
                T t = aVar2.c;
                String token = t != null ? t.getToken() : null;
                if (token != null) {
                    Objects.requireNonNull(aVar3.b);
                    App.a().edit().putString("Pref.keyToken", token).apply();
                    this.g.f.i(aVar2.b);
                    OnBoardingViewModel onBoardingViewModel = this.g;
                    StringBuilder s = o0.b.a.a.a.s("Bearer ");
                    s.append(aVar2.c.getToken());
                    String sb = s.toString();
                    if (sb != null) {
                        onBoardingViewModel.d.i(o0.a.a.b.c.a.f);
                        f.e(onBoardingViewModel.i(), onBoardingViewModel.j.a.a.e0(sb), new g(onBoardingViewModel), null, new h(onBoardingViewModel), 4);
                    } else {
                        i.f("token");
                        throw null;
                    }
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                this.g.f.i(aVar2.b);
                this.g.d.i(o0.a.a.b.c.a.h);
            }
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
