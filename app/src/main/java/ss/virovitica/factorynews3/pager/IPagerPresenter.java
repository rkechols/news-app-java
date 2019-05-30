package ss.virovitica.factorynews3.pager;

import ss.virovitica.factorynews3.dagger.PerActivity;

@PerActivity
public interface IPagerPresenter {
    void getArticles();
    void showLoadingDialog();
    void hideLoadingDialog();
    void finish();
}
