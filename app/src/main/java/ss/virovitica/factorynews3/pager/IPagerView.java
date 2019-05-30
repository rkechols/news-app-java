package ss.virovitica.factorynews3.pager;

import ss.virovitica.factorynews3.dagger.PerActivity;
import ss.virovitica.factorynews3.model.Article;

@PerActivity
public interface IPagerView {
    void setArticles(Article[] articles);
    void showErrorDialog();
    void showLoadingDialog();
    void hideLoadingDialog();
}
