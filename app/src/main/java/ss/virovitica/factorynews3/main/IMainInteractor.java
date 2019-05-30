package ss.virovitica.factorynews3.main;

import ss.virovitica.factorynews3.dagger.PerActivity;
import ss.virovitica.factorynews3.general.Listener;

@PerActivity
public interface IMainInteractor {
    void getArticles(Listener listener);
    void unsubscribe();
}
