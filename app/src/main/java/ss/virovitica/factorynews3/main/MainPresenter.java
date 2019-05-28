package ss.virovitica.factorynews3.main;

import ss.virovitica.factorynews3.general.Listener;
import ss.virovitica.factorynews3.model.Article;

public class MainPresenter implements IMainPresenter, Listener {
    //members
    private IMainView mView; //TODO
    private IMainInteractor mInteractor; //TODO

    //functions

    //***IMainPresenter***//

    @Override
    public void getArticles() {
        mInteractor.getArticles(this);
    }

    @Override
    public void unsubscribe() {
        mInteractor.unsubscribe();
    }

    //***Listener***//

    @Override
    public void onSuccess() {
        Article[] articles = null; //TODO: pull articles from the database
        mView.setArticles(articles);
    }

    @Override
    public void onError() {
        mView.showErrorDialog();
    }

    @Override
    public void showLoadingDialog() {
        mView.showLoadingDialog();
    }

    @Override
    public void hideLoadingDialog() {
        mView.hideLoadingDialog();
    }
}
