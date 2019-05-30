package ss.virovitica.factorynews3.pager;

import ss.virovitica.factorynews3.dagger.PerActivity;
import ss.virovitica.factorynews3.general.Listener;

@PerActivity
public interface IPagerInteractor {
    void getArticles(final Listener listener);
}
