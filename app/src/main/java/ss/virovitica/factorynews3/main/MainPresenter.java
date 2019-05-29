package ss.virovitica.factorynews3.main;

import ss.virovitica.factorynews3.general.Listener;
import ss.virovitica.factorynews3.model.IArticleDatabase;
import ss.virovitica.factorynews3.utility.Refresher;

public class MainPresenter implements IMainPresenter, Listener {
    //members
    private IMainView mView; //TODO
    private IMainInteractor mInteractor; //TODO
    private IArticleDatabase mDatabase; //TODO
    private Refresher mRefresher; //TODO

    //functions

    //***IMainPresenter***//

    @Override
    public void startRefresh() {
        mRefresher.start();
    }

    @Override
    public void getArticles() {
        mInteractor.getArticles(this);
    }

    @Override
    public void unsubscribe() {
        mInteractor.unsubscribe();
    }

    @Override
    public void showLoadingDialog() {
        mView.showLoadingDialog();
    }

    @Override
    public void hideLoadingDialog() {
        mView.hideLoadingDialog();
    }

    //***Listener***//

    @Override
    public void onSuccess() {
        mView.setArticles(mDatabase.getArticles());
    }

    @Override
    public void onError() {
        mView.showErrorDialog();
    }
}
