package ss.virovitica.factorynews3.pager;

public interface IPagerPresenter {
    void getArticles();
    void showLoadingDialog();
    void hideLoadingDialog();
    void finish();
}
