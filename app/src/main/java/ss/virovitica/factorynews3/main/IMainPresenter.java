package ss.virovitica.factorynews3.main;

import ss.virovitica.factorynews3.dagger.PerActivity;

@PerActivity
public interface IMainPresenter {
    void startRefresh();
    void getArticles();
    void unsubscribe();
    void showLoadingDialog();
    void hideLoadingDialog();
}
